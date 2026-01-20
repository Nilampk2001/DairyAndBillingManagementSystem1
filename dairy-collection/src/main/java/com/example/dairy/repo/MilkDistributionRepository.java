package com.example.dairy.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dairy.model.MilkDistribution;


public interface MilkDistributionRepository extends JpaRepository<MilkDistribution, Long>{

}
