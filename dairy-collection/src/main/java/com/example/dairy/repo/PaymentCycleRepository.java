package com.example.dairy.repo;

import com.example.dairy.model.PaymentCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentCycleRepository extends JpaRepository<PaymentCycle, Long> {
}
