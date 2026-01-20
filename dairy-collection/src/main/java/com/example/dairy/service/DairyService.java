package com.example.dairy.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.dairy.model.Customer;
import com.example.dairy.model.Bill;
import com.example.dairy.repo.CustomerRepository;
import com.example.dairy.repo.BillRepository;

@Service
public class DairyService {
    @Autowired
    private CustomerRepository customerRepo;
    @Autowired
    private BillRepository billRepo;

    public List<Customer> getAllCustomers() { return customerRepo.findAll(); }

    public void saveBill(Bill bill) { billRepo.save(bill); }
}
