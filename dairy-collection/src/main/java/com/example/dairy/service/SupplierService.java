package com.example.dairy.service;


import com.example.dairy.model.Supplier;
import java.util.List;


public interface SupplierService {
void save(Supplier supplier);
List<Supplier> getAll();
Supplier getById(Long id);
void deleteById(Long id);

}