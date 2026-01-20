package com.example.dairy.service;

import com.example.dairy.model.Deposit;
import com.example.dairy.repo.DepositRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepositService {

    @Autowired
    private DepositRepository depositRepo;

    // सर्व जमा नोंदी मिळवण्यासाठी
    public List<Deposit> getAllDeposits() {
        return depositRepo.findAll();
    }

    // नवीन पावती क्रमांक मिळवण्यासाठी
    public Long getNextPavatiNo() {
        Long maxNo = depositRepo.findMaxPavatiNo();
        return (maxNo == null) ? 1L : maxNo + 1;
    }

    // जमा नोंद सेव्ह करण्यासाठी
    public Deposit saveDeposit(Deposit deposit) {
        // जर पावती नंबर नसेल तर ऑटोमॅटिक पुढचा नंबर देणे
        if (deposit.getPavatiNo() == null) {
            deposit.setPavatiNo(getNextPavatiNo());
        }
        return depositRepo.save(deposit);
    }

    // आयडी वरून नोंद शोधण्यासाठी
    public Deposit getDepositById(Long id) {
        return depositRepo.findById(id).orElse(null);
    }
}