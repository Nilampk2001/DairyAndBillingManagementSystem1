package com.example.dairy.repo;


import com.example.dairy.model.BillType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillTypeRepository extends JpaRepository<BillType, Long> {
}
