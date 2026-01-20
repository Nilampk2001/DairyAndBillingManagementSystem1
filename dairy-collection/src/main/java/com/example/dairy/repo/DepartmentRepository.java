package com.example.dairy.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dairy.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> { }
