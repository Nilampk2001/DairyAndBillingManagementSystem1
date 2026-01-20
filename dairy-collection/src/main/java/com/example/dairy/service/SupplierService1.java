package com.example.dairy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.Supplier1;
import com.example.dairy.repo.SupplierRepository1;

@Service
public class SupplierService1 {

    @Autowired
    private SupplierRepository1 repo;

//    public List<Supplier1> getAll() {
//        return repo.findAll();
//    }

//    
    
    public List<Supplier1> getAll() {
        List<Supplier1> list = repo.findAll();
        return list;
    }

}
