package com.example.dairy.service;

import java.util.List;
import com.example.dairy.model.Department;

public interface DepartmentService {
    Department save(Department department);
    List<Department> findAll();
    Department findById(Long id);
    void deleteById(Long id);
}
