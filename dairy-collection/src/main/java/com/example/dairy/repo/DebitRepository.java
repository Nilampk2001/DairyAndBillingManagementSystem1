package com.example.dairy.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.dairy.model.Debit;

@Repository
public interface DebitRepository extends JpaRepository<Debit, Long> {
    @Query("SELECT MAX(d.pavatiNo) FROM Debit d")
    Long findMaxPavatiNo();

    List<Debit> findByDateBetween(LocalDate fromDate, LocalDate toDate);
    
    // ठराविक काळात ग्राहकाने केलेली एकूण उचल/खाद्य खरेदीची बेरीज
    @Query("SELECT SUM(d.amount) FROM Debit d WHERE d.grahakCode = :code AND d.date BETWEEN :start AND :end")
    Double getTotalDebitAmount(String code, LocalDate start, LocalDate end);
    
    @Query("SELECT COALESCE(SUM(d.amount), 0.0) FROM Debit d WHERE d.grahakCode = :code AND d.date < :startDate")
    Double getMagilBaki(@Param("code") String code, @Param("startDate") LocalDate startDate);

    @Query("SELECT COALESCE(SUM(d.amount), 0.0) FROM Debit d WHERE d.grahakCode = :code AND d.details = :detail AND d.date BETWEEN :start AND :end")
    Double getTotalByDetail(@Param("code") String code, @Param("detail") String detail, @Param("start") LocalDate start, @Param("end") LocalDate end);
    
}
