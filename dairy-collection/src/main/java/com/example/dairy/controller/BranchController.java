package com.example.dairy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.dairy.model.Branch;
import com.example.dairy.repo.BranchRepository;
import java.util.List;

@Controller
public class BranchController {

    @Autowired
    private BranchRepository repo;

    // १. नवीन शाखा नोंदणी फॉर्म (URL: /branch)
    @GetMapping("/branch")
    public String showForm(Model model) {
        model.addAttribute("branch", new Branch()); // रिकामे ऑब्जेक्ट पाठवले
        return "branch_registration"; // तुमच्या HTML फाईलचे नाव हेच ठेवा
    }

    // २. शाखा जतन करा (Save/Update)
    @PostMapping("/branch/save")
    public String saveBranch(@ModelAttribute("branch") Branch branch) {
        repo.save(branch); // जर ID असेल तर Update करेल, नसेल तर New Save करेल
        return "redirect:/branch/list";
    }

    // ३. सर्व नोंदी दाखवा (List)
    @GetMapping("/branch/list")
    public String listBranches(Model model) {
        List<Branch> branches = repo.findAll();
        model.addAttribute("branches", branches);
        return "branch_list"; 
    }

    // ४. बदल करा (Edit)
    @GetMapping("/branch/edit/{id}")
    public String editBranch(@PathVariable("id") Long id, Model model) {
        Branch branch = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid branch id: " + id));
        model.addAttribute("branch", branch); 
        return "branch_registration"; // एडिटसाठी देखील तोच फॉर्म उघडेल
    }

    // ५. डिलीट करा
    @GetMapping("/branch/delete/{id}")
    public String deleteBranch(@PathVariable("id") Long id) {
        repo.deleteById(id);
        return "redirect:/branch/list";
    }

    @GetMapping("/")
    public String homePage() {
        return "index";
    }
}