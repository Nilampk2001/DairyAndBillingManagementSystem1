package com.example.dairy.service;

import com.example.dairy.model.KapatRateSetting;
import com.example.dairy.model.MilkCollection;
import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.DebitRepository;
import com.example.dairy.repo.KapatRateSettingRepository;
import com.example.dairy.repo.MilkCollectionRepository;
import com.example.dairy.repo.UtpadakRepository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MilkSalaryService {
    @Autowired private MilkCollectionRepository collectionRepo;
    @Autowired private UtpadakRepository utpadakRepo;
    @Autowired private DebitRepository debitRepo;
    @Autowired private KapatRateSettingRepository kapatRepo;

    public Map<String, Object> getSalaryReport(String code, LocalDate start, LocalDate end) {
        Map<String, Object> response = new HashMap<>();
        
        // १. उत्पादकाची माहिती
        Utpadak utpadak = utpadakRepo.findByGrahakCode(code).orElse(null);
        
        // २. दुध संकलन नोंदी (Logs)
        List<MilkCollection> logs = collectionRepo.findByGrahakCodeAndCollectionDateBetween(code, start, end);
        
        // ३. एकूण लिटर आणि दुधाची रक्कम (Gross Amount)
        double totalLiter = logs.stream().mapToDouble(MilkCollection::getLiter).sum();
        double totalAmt = logs.stream().mapToDouble(MilkCollection::getAmount).sum();
        
        // ४. मागील बाकी (डेटाबेस मधून ऑटोमॅटिक)
        Double mBaki = debitRepo.getMagilBaki(code, start);
        double magilBaki = (mBaki != null) ? mBaki : 0.0;

        // ५. चालू काळातील 'उचल' (Debit Table मधून - जिथे details='Uchal' आहे)
        Double uAmt = debitRepo.getTotalByDetail(code, "Uchal", start, end);
        double currentUchal = (uAmt != null) ? uAmt : 0.0;

        // ६. चालू काळातील 'खाद्य' (Debit Table मधून - जिथे details='Khady' आहे)
        Double kAmt = debitRepo.getTotalByDetail(code, "Khady", start, end);
        double currentKhady = (kAmt != null) ? kAmt : 0.0;

        // ७. संस्था कपात (KapatRateSetting मधून - लिटरवर आधारित)
        Optional<KapatRateSetting> kSetting = kapatRepo.findTopByGrahakCodeOrderByDinankDesc(code);
        double kRate = kSetting.map(KapatRateSetting::getKapatRate).orElse(0.0);
        double totalKapatAkarli = totalLiter * kRate; // इमेज १ मधील 'कपात आकारली'

        // ८. निव्वळ पगार (Net Pay)
        // सूत्र: एकूण रक्कम - (चालू उचल + चालू खाद्य + कपात आकारली)
        double totalDeductions = currentUchal + currentKhady + totalKapatAkarli;
        double netPay = totalAmt - totalDeductions;

        // --- डेटा रिस्पॉन्समध्ये टाकणे (HTML कडे पाठवण्यासाठी) ---
        response.put("utpadak", utpadak);
        response.put("logs", logs);
        response.put("totalLiter", totalLiter);
        response.put("totalAmt", totalAmt);
        
        response.put("magilBaki", magilBaki);       // मागील बाकी
        response.put("uchal", currentUchal);        // फक्त उचल
        response.put("khady", currentKhady);        // फक्त खाद्य
        response.put("kRate", kRate);               // कपात दर
        response.put("kapatAkarli", totalKapatAkarli); // कपात आकारलेली रक्कम
        response.put("totalDeductions", totalDeductions); // एकूण कपात
        response.put("netPay", netPay);             // फायनल हातात येणारा पगार (Pay Rs.)
        
        return response;
    }
}