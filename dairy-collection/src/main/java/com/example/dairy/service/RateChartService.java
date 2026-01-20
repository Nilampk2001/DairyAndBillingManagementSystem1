package com.example.dairy.service;
import com.example.dairy.model.RateChart;
import com.example.dairy.repo.RateChartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RateChartService {
    private final RateChartRepository repo;

    public RateChartService(RateChartRepository repo) {
        this.repo = repo;
    }

    public void save(RateChart chart) {
        repo.save(chart);
    }

    public List<RateChart> getAll() {
        return repo.findAll();
    }
}
