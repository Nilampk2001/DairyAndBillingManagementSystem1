package com.example.dairy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.KapatRateSetting;
import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.KapatRateSettingRepository;
import com.example.dairy.repo.UtpadakRepository;

import jakarta.transaction.Transactional;

@Service
public class KapatRateSettingService {

    @Autowired private KapatRateSettingRepository kapatRepo;
    @Autowired private UtpadakRepository utpadakRepo;

    @Transactional
    public void saveAndApplyRate(KapatRateSetting setting) {
        // १. आधी सेटिंग सेव्ह करा
        kapatRepo.save(setting);

        // २. जर 'सर्व गाय सदस्य' चेक असेल तर सर्वांचे रेट अपडेट करा
        if (setting.isApplyToAllCow()) {
            List<Utpadak> cows = utpadakRepo.findByDudhPrakar("गाय");
            cows.forEach(u -> u.setKapatRate(setting.getKapatRate()));
            utpadakRepo.saveAll(cows);
        }

        // ३. जर 'सर्व म्हैस सदस्य' चेक असेल तर
        if (setting.isApplyToAllBuffalo()) {
            List<Utpadak> buffalos = utpadakRepo.findByDudhPrakar("म्हैस");
            buffalos.forEach(u -> u.setKapatRate(setting.getKapatRate()));
            utpadakRepo.saveAll(buffalos);
        }
    }
}