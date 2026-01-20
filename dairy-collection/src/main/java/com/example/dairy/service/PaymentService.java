package com.example.dairy.service;

import com.example.dairy.model.PaymentCycle;
import com.example.dairy.repo.PaymentCycleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {
    @Autowired
    private PaymentCycleRepository repo;

    public void save(PaymentCycle pc) { repo.save(pc); }
    public List<PaymentCycle> getAll() { return repo.findAll(); }
    public PaymentCycle getById(Long id) { return repo.findById(id).orElse(new PaymentCycle()); }
    public void delete(Long id) { repo.deleteById(id); }
}
