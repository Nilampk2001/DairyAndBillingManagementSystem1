package com.example.dairy.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.dairy.model.DudhSankalan;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DudhSankalanRepository extends JpaRepository<DudhSankalan, Long> {

    // Find all entries for a specific date
    List<DudhSankalan> findByCollectionDate(String date);


    // Sum liters for Buffalo on a specific date
    @Query("SELECT SUM(m.liters) FROM DudhSankalan m WHERE m.collectionDate = ?1 AND m.milkType = 'Buffalo'")
    Double getTotalBuffaloLiters(LocalDate date);

    // Sum liters for Cow on a specific date
    @Query("SELECT SUM(m.liters) FROM DudhSankalan m WHERE m.collectionDate = ?1 AND m.milkType = 'Cow'")
    Double getTotalCowLiters(LocalDate date);

    // Average Fat for Buffalo
    @Query("SELECT AVG(m.fat) FROM DudhSankalan m WHERE m.collectionDate = ?1 AND m.milkType = 'Buffalo'")
    Double getAvgFatBuffalo(LocalDate date);
    
    
    // Used to find IDs of people who DID submit today
    @Query("SELECT m.customerCode FROM DudhSankalan m WHERE m.collectionDate = :date")
    List<String> findCustomerCodesByDate(@Param("date") LocalDate date);
}

