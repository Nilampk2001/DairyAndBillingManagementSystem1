package com.example.dairy.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dairy.model.DudhSankalan;
import com.example.dairy.repo.DudhSankalanRepository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DudhSankalanService {

    @Autowired
    private DudhSankalanRepository repository;

    public DudhSankalan saveCollection(DudhSankalan entry) {
        // Backend SNF calculation to match JS for data integrity
        double snf = (entry.getDegree() / 4.0) + (entry.getFat() * 0.21) + 0.36;
        entry.setSnf(Math.round(snf * 10.0) / 10.0);
        
        // Total calculation
        entry.setTotalAmount(entry.getLiters() * entry.getRate());
        
        return repository.save(entry);
    }

    public Map<String, Object> getSummaryStats(LocalDate date) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBuffalo", repository.getTotalBuffaloLiters(date));
        stats.put("totalCow", repository.getTotalCowLiters(date));
        stats.put("avgFatBuffalo", repository.getAvgFatBuffalo(date));
        // Add more stats as needed for your UI columns
        return stats;
    }

	public Object getCollectionsByDate(LocalDate now) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getMembersWhoDidNotSubmit(LocalDate now) {
		// TODO Auto-generated method stub
		return null;
	}
	
    public List<DudhSankalan> getTodayCollections(String date) {
        return repository.findByCollectionDate(date);
    }
    public DudhSankalan getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
