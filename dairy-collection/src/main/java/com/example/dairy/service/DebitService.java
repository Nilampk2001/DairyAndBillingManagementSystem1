package com.example.dairy.service;

import com.example.dairy.model.Debit;
import com.example.dairy.repo.DebitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class DebitService {
    @Autowired private DebitRepository debitRepo;

    public Long getNextPavatiNo() {
        Long max = debitRepo.findMaxPavatiNo();
        return (max == null) ? 1L : max + 1;
    }

    public List<Debit> getRecordsBetween(LocalDate from, LocalDate to) {
        return debitRepo.findByDateBetween(from, to);
    }

    public Debit save(Debit debit) {
        return debitRepo.save(debit);
    }

    public Debit findById(Long id) {
        return debitRepo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        debitRepo.deleteById(id);
    }
}