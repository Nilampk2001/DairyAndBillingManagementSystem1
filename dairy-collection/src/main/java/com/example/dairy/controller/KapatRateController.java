package com.example.dairy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.dairy.model.KapatRateSetting;
import com.example.dairy.repo.KapatRateSettingRepository;
import com.example.dairy.repo.UtpadakRepository;
import com.example.dairy.service.KapatRateSettingService;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kapat-rate")
public class KapatRateController {

    @Autowired private KapatRateSettingService kapatService;
	@Autowired private UtpadakRepository utpadakRepo;
	    @Autowired private KapatRateSettingRepository kapatRepo;

	// १. नवीन फॉर्म उघडण्यासाठी
    @GetMapping("/new")
    public String showNewForm(Model model) {
        KapatRateSetting setting = new KapatRateSetting();
        setting.setDinank(LocalDate.now());
        
        model.addAttribute("setting", setting);
        model.addAttribute("utpadaks", utpadakRepo.findAll());
        return "kapat_rate_form";
    }

    // २. नोंदी दाखवण्यासाठी (List Page)
    @GetMapping("/records")
    public String showRecords(Model model) {
        model.addAttribute("records", kapatRepo.findAll());
        return "kapat_rate_list"; // नवीन HTML फाईल
    }

    // ३. सुधारणा करण्यासाठी (Edit)
    @GetMapping("/edit/{id}")
    public String editRate(@PathVariable Long id, Model model) {
        KapatRateSetting setting = kapatRepo.findById(id).orElseThrow();
        
        model.addAttribute("setting", setting);
        model.addAttribute("utpadaks", utpadakRepo.findAll());
        return "kapat_rate_form";
    }

    // ४. काढून टाकण्यासाठी (Delete)
    @GetMapping("/delete/{id}")
    public String deleteRate(@PathVariable Long id) {
        kapatRepo.deleteById(id);
        return "redirect:/kapat-rate/records";
    }

    // ५. जतन करण्यासाठी (Save/Update)
    @PostMapping("/save")
    public String save(@ModelAttribute KapatRateSetting setting) {
        kapatService.saveAndApplyRate(setting);
        return "redirect:/kapat-rate/records";
    }
    @GetMapping("/")
    public String index() {
        return "index"; // तुमच्या मुख्य डॅशबोर्डच्या HTML फाईलचे नाव
    }
}

