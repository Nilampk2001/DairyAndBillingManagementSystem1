package com.example.dairy.repo;

import com.example.dairy.model.RateChart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RateChartRepository extends JpaRepository<RateChart, Long> {
}
