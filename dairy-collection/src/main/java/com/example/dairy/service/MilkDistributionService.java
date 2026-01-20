package com.example.dairy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.MilkDistribution;
import com.example.dairy.repo.MilkDistributionRepository;

@Service
public class MilkDistributionService
{
	@Autowired
    private MilkDistributionRepository repo;
	
	 public List<MilkDistribution> getAll() {
	        List<MilkDistribution> list = repo.findAll();
	        return list;
	    }
}
