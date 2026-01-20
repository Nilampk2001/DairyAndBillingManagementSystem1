package com.example.dairy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.dairy.model.Customer;
import com.example.dairy.repo.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }
    
    @Autowired
    private CustomerRepository customerRepository;

    // सर्व customers fetch करण्यासाठी method
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> findByDepartmentId(Long departmentId) {
        return repo.findByDepartment_Id(departmentId);
    }
}
