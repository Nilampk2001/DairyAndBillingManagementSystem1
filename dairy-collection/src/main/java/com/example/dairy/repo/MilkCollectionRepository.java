package com.example.dairy.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dairy.model.MilkCollection;

public interface MilkCollectionRepository extends JpaRepository<MilkCollection, Long> {
	
	
	 // producerCode ऐवजी GrahakCode लिहा आणि Integer ऐवजी String वापरा
    List<MilkCollection> findByGrahakCodeAndCollectionDateBetween(String grahakCode, LocalDate startDate, LocalDate endDate);
    // फक्त तारखेनुसार सर्व उत्पादकांचा डेटा शोधण्यासाठी
    List<MilkCollection> findByCollectionDateBetween(LocalDate startDate, LocalDate endDate);
    // यामध्ये ही मेथड ॲड करा जेणेकरून एकाच दिवसाचा डेटा पुन्हा पुन्हा येणार नाही
    boolean existsByGrahakCodeAndCollectionDateAndDudhPrakar(String code, LocalDate date, String shift);
}
