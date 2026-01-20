package com.example.dairy.repo;

import com.example.dairy.model.Utpadak;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtpadakRepository extends JpaRepository<Utpadak, Long> {
    // आवश्यक custom queries नंतर add कर
	Optional<Utpadak> findById(Long id);

    Optional<Utpadak> findByGrahakCode(String grahakCode);

	List<Utpadak> findByDudhPrakar(String string);

}
