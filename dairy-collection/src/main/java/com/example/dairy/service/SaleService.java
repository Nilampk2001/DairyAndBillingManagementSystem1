package com.example.dairy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.Feed;
import com.example.dairy.model.Sale;
import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.FeedRepository;
import com.example.dairy.repo.SaleRepository;
import com.example.dairy.repo.UtpadakRepository;

@Service
public class SaleService {
    @Autowired private SaleRepository saleRepo;
    @Autowired private FeedRepository feedRepo;
    @Autowired private UtpadakRepository utpadakRepo;

    public Long getNextPavatiNo() {
        Long maxNo = saleRepo.findMaxPavatiNo();
        return (maxNo == null) ? 1L : maxNo + 1;
    }

    public Utpadak getUtpadak(String code) {
        return utpadakRepo.findByGrahakCode(code).orElse(null);
    }

    public Feed getFeed(String code) {
        return feedRepo.findByFeedCode(code).orElse(null);
    }

    public void saveSale(Sale sale) {
        saleRepo.save(sale);
    }
}
