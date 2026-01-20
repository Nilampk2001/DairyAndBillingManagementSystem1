package com.example.dairy.repo;

import com.example.dairy.model.MilkImport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilkImportRepository extends JpaRepository<MilkImport, Long> {
}
