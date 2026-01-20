package com.example.dairy.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dairy.model.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {}
