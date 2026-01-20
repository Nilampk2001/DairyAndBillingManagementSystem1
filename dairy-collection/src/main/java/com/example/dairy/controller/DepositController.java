package com.example.dairy.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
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

import com.example.dairy.model.Deposit;
import com.example.dairy.model.Sale;
import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.DepositRepository;
import com.example.dairy.repo.SaleRepository;
import com.example.dairy.repo.UtpadakRepository;

@Controller
@RequestMapping("/deposit")
public class DepositController {

	@Autowired private UtpadakRepository utpadakRepo;
    @Autowired private SaleRepository saleRepo;
    @Autowired private DepositRepository depositRepo;

    // १. नवीन नोंद करण्यासाठी स्वतंत्र मेथड (New Entry)
    @GetMapping("/new")
    public String showNewForm(Model model) {
        Deposit deposit = new Deposit(); 
        
        // पावती नंबर जनरेट करणे
        Long maxPavatiNo = depositRepo.findMaxPavatiNo();
        Long nextPavatiNo = (maxPavatiNo == null) ? 1L : maxPavatiNo + 1;
        deposit.setPavatiNo(nextPavatiNo); 
        
        // आजची तारीख सेट करणे
        deposit.setDate(LocalDate.now());
        
        model.addAttribute("deposit", deposit);
        model.addAttribute("pageTitle", "नवीन खाद्य वितरण जमा");
        return "deposit_form";
    }

    // २. सुधारणा करण्यासाठी स्वतंत्र मेथड (Edit Entry)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        // ID नुसार डेटाबेस मधून डेटा शोधणे
        Deposit deposit = depositRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid deposit Id:" + id));
        
        model.addAttribute("deposit", deposit);
        model.addAttribute("pageTitle", "नोंद सुधारणा");
        return "deposit_form";
    }

    // ३. डेटा जतन करण्यासाठी (Save/Update)
    @PostMapping("/save")
    public String saveDeposit(@ModelAttribute Deposit deposit) {
        depositRepo.save(deposit);
        // सेव्ह झाल्यावर थेट नोंदीच्या लिस्टवर पाठवणे (UX साठी चांगले असते)
        return "redirect:/deposit/records";
    }

    // ४. नोंदी दाखवण्यासाठी (Records List)
    @GetMapping("/records")
    public String showRecordsPage(Model model) {
        LocalDate today = LocalDate.now();
        // सुरुवातीला आजच्या तारखेच्या नोंदी दाखवणे
        model.addAttribute("deposits", depositRepo.findByDateBetween(today, today));
        model.addAttribute("fromDate", today);
        model.addAttribute("toDate", today);
        return "deposit_records";
    }

    // ५. तारखेनुसार फिल्टर करणे
    @PostMapping("/search-records")
    public String searchRecords(@RequestParam("fromDate") LocalDate fromDate, 
                                @RequestParam("toDate") LocalDate toDate, 
                                Model model) {
        List<Deposit> list = depositRepo.findByDateBetween(fromDate, toDate);
        model.addAttribute("deposits", list);
        model.addAttribute("fromDate", fromDate);
        model.addAttribute("toDate", toDate);
        return "deposit_records";
    }

    // ६. नोंद डिलीट करणे
    @GetMapping("/delete/{id}")
    public String deleteDeposit(@PathVariable("id") Long id) {
        depositRepo.deleteById(id);
        return "redirect:/deposit/records";
    }

    // ७. AJAX API: ग्राहक कोडनुसार नाव आणि शिल्लक मिळवणे
    @GetMapping("/api/customer/{code}")
    @ResponseBody
    public Map<String, Object> getCustomerInfo(@PathVariable String code) {
        Map<String, Object> response = new HashMap<>();
        Optional<Utpadak> utpadak = utpadakRepo.findByGrahakCode(code);
        Optional<Sale> lastSale = saleRepo.findFirstByGrahakCodeOrderByIdDesc(code);
        
        if (utpadak.isPresent()) {
            response.put("name", utpadak.get().getNav());
            Double currentBalance = lastSale.isPresent() ? lastSale.get().getBalance() : 0.0;
            response.put("balance", currentBalance);
        }
        return response;
    }

    
    
    


}
