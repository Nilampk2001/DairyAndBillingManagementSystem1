package com.example.dairy.repo;


import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.dairy.model.Deposit;

@Repository
public interface DepositRepository extends JpaRepository<Deposit, Long> {
    
    // नवीन पावती क्रमांक जनरेट करण्यासाठी (शेवटच्या पावतीमध्ये १ मिळवून)
    @Query("SELECT MAX(d.pavatiNo) FROM Deposit d")
    Long findMaxPavatiNo();
    List<Deposit> findByDateBetween(LocalDate fromDate, LocalDate toDate);

}
