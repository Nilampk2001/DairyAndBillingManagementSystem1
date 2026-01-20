package com.example.dairy.controller;

import com.example.dairy.model.MilkCollection;
import com.example.dairy.model.MilkImport;
import com.example.dairy.repo.MilkCollectionRepository;
import com.example.dairy.service.MilkImportService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/machine-import")
public class MilkImportController {

    @Autowired
    private MilkImportService service;
    @Autowired  // <--- हे विसरू नका
    private MilkCollectionRepository collectionRepo; // <--- हे डिक्लेरेशन महत्त्वाचे आहे

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("importSettings", new MilkImport());
        return "import_page";
    }

    @PostMapping("/run")
    public String runImport(@ModelAttribute("importSettings") MilkImport settings, Model model) {
        try {
            service.importFromMachine(settings);
            model.addAttribute("success", "मशीनमधून डेटा यशस्वीरित्या जमा झाला आहे!");
        } catch (Exception e) {
            model.addAttribute("error", "एरर: " + e.getMessage());
        }
        return "import_page";
    }
    @PostMapping("/api/import-data")
    @ResponseBody
    public String receiveMachineData(@RequestBody List<MilkCollection> entries) {
        // हा डेटा थेट लूप लावून सेव्ह करा
        for (MilkCollection entry : entries) {
            entry.setEntrySource("MACHINE");
            collectionRepo.save(entry);
        }
        return "Data Saved Successfully";
    }
    @PostMapping("/api/save-entry")
    @ResponseBody
    public String saveApiEntry(@RequestBody MilkCollection entry) {
        // व्हॅलिडेशन करून डेटा सेव्ह करा
        if(!collectionRepo.existsByGrahakCodeAndCollectionDateAndDudhPrakar(
            entry.getGrahakCode(), entry.getCollectionDate(), entry.getDudhPrakar())) {
            entry.setEntrySource("MACHINE");
            collectionRepo.save(entry);
            return "Saved";
        }
        return "Duplicate";
    }
}