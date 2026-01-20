package com.example.dairy.repo;
import com.example.dairy.model.MilkRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MilkRecordRepository extends JpaRepository<MilkRecord, Long> {
    List<MilkRecord> findAllByOrderByDateCollectedDesc();
}
