package com.example.dairy.service;

import com.example.dairy.model.Customer;
import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();   // declare kara
    List<Customer> findByDepartmentId(Long deptId); // already असेल
}
