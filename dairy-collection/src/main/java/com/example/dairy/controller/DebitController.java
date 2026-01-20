package com.example.dairy.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.dairy.model.Debit;
import com.example.dairy.model.Sale;
import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.DebitRepository;
import com.example.dairy.repo.SaleRepository;
import com.example.dairy.repo.UtpadakRepository;

@Controller
@RequestMapping("/debit")
public class DebitController {

    @Autowired private DebitRepository debitRepo;
    @Autowired private UtpadakRepository utpadakRepo;
    @Autowired private SaleRepository saleRepo;

    // १. नवीन फॉर्म उघडण्यासाठी
    @GetMapping("/new")
    public String showNewForm(Model model) {
        Debit debit = new Debit();
        Long maxNo = debitRepo.findMaxPavatiNo();
        debit.setPavatiNo((maxNo == null) ? 1L : maxNo + 1);
        debit.setDate(LocalDate.now());
        model.addAttribute("debit", debit);
        return "debit_form";
    }

    // २. सुधारणा करण्यासाठी (Edit)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Debit debit = debitRepo.findById(id).orElseThrow();
        model.addAttribute("debit", debit);
        return "debit_form";
    }

    // ३. जतन करणे
    @PostMapping("/save")
    public String saveDebit(@ModelAttribute Debit debit) {
        debitRepo.save(debit);
        return "redirect:/debit/records";
    }

    // ४. नोंदी दाखवणे
    @GetMapping("/records")
    public String showRecords(Model model) {
        LocalDate today = LocalDate.now();
        model.addAttribute("debits", debitRepo.findByDateBetween(today, today));
        return "debit_records";
    }

    // ५. डिलीट करणे
    @GetMapping("/delete/{id}")
    public String deleteDebit(@PathVariable Long id) {
        debitRepo.deleteById(id);
        return "redirect:/debit/records";
    }

    // ६. तारखेनुसार शोधणे
    @PostMapping("/search")
    public String search(@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate, Model model) {
        model.addAttribute("debits", debitRepo.findByDateBetween(fromDate, toDate));
        return "debit_records";
    }

    // ७. AJAX API (नाव आणि शिल्लक साठी)
    @GetMapping("/api/customer/{code}")
    @ResponseBody
    public Map<String, Object> getCustomerInfo(@PathVariable String code) {
        Map<String, Object> res = new HashMap<>();
        Optional<Utpadak> u = utpadakRepo.findByGrahakCode(code);
        Optional<Sale> s = saleRepo.findFirstByGrahakCodeOrderByIdDesc(code);
        if (u.isPresent()) {
            res.put("name", u.get().getNav());
            res.put("balance", s.isPresent() ? s.get().getBalance() : 0.0);
        }
        return res;
    }
}
