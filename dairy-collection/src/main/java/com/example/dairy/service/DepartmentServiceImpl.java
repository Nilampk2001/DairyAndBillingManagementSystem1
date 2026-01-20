package com.example.dairy.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.dairy.model.Department;
import com.example.dairy.repo.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentServiceImpl(DepartmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Department save(Department department) {
        return repo.save(department);
    }

    @Override
    public List<Department> findAll() {
        return repo.findAll();
    }

    @Override
    public Department findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
            new RuntimeException("Department not found with id " + id));
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
