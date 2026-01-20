package com.example.dairy.service;

import com.example.dairy.model.*;
import com.example.dairy.repo.MilkCollectionRepository;
import com.example.dairy.repo.MilkImportRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MilkImportService {

    @Autowired
    private MilkImportRepository importRepo;

    @Autowired
    private MilkCollectionRepository collectionRepo;

    @Transactional
    public void importFromMachine(MilkImport settings) {
        try {
            // १. मशीनमधून आलेला डेटा (Simulation)
            List<MilkCollection> machineEntries = fetchMachineData(); 

            // २. डेटा व्हॅलिडेशन आणि सेव्हिंग
            for (MilkCollection entry : machineEntries) {
                boolean duplicate = collectionRepo.existsByGrahakCodeAndCollectionDateAndDudhPrakar(
                        entry.getGrahakCode(), entry.getCollectionDate(), entry.getDudhPrakar());
                
                if (!duplicate) {
                    entry.setEntrySource("MACHINE"); // सोर्स मार्क केला
                    collectionRepo.save(entry);
                }
            }

            // ३. लॉग साठवा
            settings.setImportTime(LocalDateTime.now());
            settings.setStatus("SUCCESS");
            importRepo.save(settings);

        } catch (Exception e) {
            settings.setStatus("FAILED");
            importRepo.save(settings);
            throw new RuntimeException("इम्पोर्ट अयशस्वी: " + e.getMessage());
        }
    }

    private List<MilkCollection> fetchMachineData() {
        // येथे मशीनचा डेटा रीड करण्याचे लॉजिक येईल.
        List<MilkCollection> list = new ArrayList<>();
        MilkCollection m1 = new MilkCollection();
        m1.setGrahakCode("101");
        m1.setCollectionDate(LocalDate.now());
        m1.setDudhPrakar("Morning");
        m1.setLiter(15.5);
        m1.setFat(4.5);
        m1.setDegree(28.5);
        m1.setAmount(15.5 * 35.0); // उदाहरणार्थ रेट ३५ धरला आहे
        list.add(m1);
        return list;
    }
}