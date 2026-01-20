package com.example.dairy.controller;

import com.example.dairy.model.MilkSalary;
import com.example.dairy.service.MilkSalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@Controller
public class MilkSalaryController {

    @Autowired private MilkSalaryService salaryService;

    // 🟢 १. फॉर्म उघडण्यासाठी (पेमेंट बिल लिंकसाठी)
    @GetMapping("/milk-salary-report")
    public String showForm(Model model) {
        MilkSalary milkSalary = new MilkSalary();
        
        // फॉर्म उघडताना आजची तारीख डीफॉल्ट म्हणून सेट करणे
        milkSalary.setFromDate(LocalDate.now());
        milkSalary.setToDate(LocalDate.now());
        milkSalary.setDistributionDate(LocalDate.now());
        
        model.addAttribute("milkSalary", milkSalary);
        return "milk_salary_report"; // तुमच्या HTML फॉर्मचे नाव (उदा. milk_salary_report.html)
    }

   

    // 🟢 ३. रिपोर्ट जनरेट करणे (जेव्हा 'दाखवा' बटण दाबले जाईल)
    @PostMapping("/generate-salary")
    public String generateReport(@ModelAttribute("milkSalary") MilkSalary request, Model model) {
        
        // तुमच्या SalaryService कडून संपूर्ण रिपोर्टचा डेटा मिळवणे
        // यात उचलीचा (Debit) आणि कपातीचा (Kapat) सर्व हिशोब असेल
        Map<String, Object> data = salaryService.getSalaryReport(
                String.valueOf(request.getPersonId()), 
                request.getFromDate(), 
                request.getToDate());
        
        // सर्व डेटा मॉडेलमध्ये ॲड करणे
        model.addAllAttributes(data);
        model.addAttribute("req", request); // विनंती केलेला डेटा
        model.addAttribute("fromDate", request.getFromDate());
        model.addAttribute("toDate", request.getToDate());

        return "milk_salary_report_view"; // आउटपुट / प्रिंट रिपोर्ट पेजचे नाव
    }
}