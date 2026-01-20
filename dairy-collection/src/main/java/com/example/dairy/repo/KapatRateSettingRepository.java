package com.example.dairy.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dairy.model.KapatRateSetting;

public interface KapatRateSettingRepository extends JpaRepository<KapatRateSetting, Long> {
	
	
	
	// ग्राहकासाठी शेवटचा सेट केलेला कपात दर मिळवणे
    Optional<KapatRateSetting> findTopByGrahakCodeOrderByDinankDesc(String grahakCode);
}
