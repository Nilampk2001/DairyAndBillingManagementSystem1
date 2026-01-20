package com.example.dairy.controller;

import com.example.dairy.model.PaymentCycle;
import com.example.dairy.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService service;

    @GetMapping("/generate")
    public String showForm(Model model) {
        model.addAttribute("paymentCycle", new PaymentCycle());
        model.addAttribute("history", service.getAll());
        return "payment_bill_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute PaymentCycle pc) {
        service.save(pc);
        return "redirect:/payment/generate?success";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("paymentCycle", service.getById(id));
        model.addAttribute("history", service.getAll());
        return "payment_bill_form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/payment/generate?deleted";
    }
}