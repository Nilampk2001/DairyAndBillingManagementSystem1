package com.example.dairy.repo;

import com.example.dairy.model.MilkSalary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilkSalaryRepository extends JpaRepository<MilkSalary, Long> {
}
