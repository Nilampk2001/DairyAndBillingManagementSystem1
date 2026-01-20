package com.example.dairy.repo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.dairy.model.Sale;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    // शेवटचा पावती क्रमांक मिळवण्यासाठी
    @Query("SELECT MAX(s.pavatiNo) FROM Sale s")
    Long findMaxPavatiNo();
    
    List<Sale> findByDateBetween(LocalDate startDate, LocalDate endDate);
    Optional<Sale> findFirstByGrahakCodeOrderByIdDesc(String grahakCode);

}
