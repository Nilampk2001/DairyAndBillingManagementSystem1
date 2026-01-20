package com.example.dairy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.MilkCollection;
import com.example.dairy.repo.MilkCollectionRepository;

@Service
public class MilkCollectionService {
    @Autowired
    private MilkCollectionRepository repository;

    public void saveAll(List<MilkCollection> entries) {
        repository.saveAll(entries);
    }
}
