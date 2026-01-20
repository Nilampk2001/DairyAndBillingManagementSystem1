package com.example.dairy.service;


import com.example.dairy.model.Supplier;
import com.example.dairy.repo.SupplierRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class SupplierServiceImpl implements SupplierService {


private final SupplierRepository repo;


public SupplierServiceImpl(SupplierRepository repo) {
this.repo = repo;
}


public void save(Supplier supplier) {
repo.save(supplier);
}


public List<Supplier> getAll() {
return repo.findAll();
}
public Supplier getById(Long id) {
    return repo.findById(id).orElseThrow();
}

public void deleteById(Long id) {
    repo.deleteById(id);
}

}