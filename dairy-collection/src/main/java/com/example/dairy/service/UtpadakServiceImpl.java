package com.example.dairy.service;

import com.example.dairy.model.Utpadak;
import com.example.dairy.repo.UtpadakRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtpadakServiceImpl implements UtpadakService {

    private final UtpadakRepository repo;

    public UtpadakServiceImpl(UtpadakRepository repo) {
        this.repo = repo;
    }

    @Override
    public void save(Utpadak utpadak) {
        repo.save(utpadak);
    }

    @Override
    public List<Utpadak> getAll() {
        return repo.findAll();
    }

    @Override
    public Utpadak getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

	@Override
	 public List<Utpadak> getAllUtpadak() {
	        return repo.findAll();
	    }
	
	public Utpadak getUtpadakByGrahakCode(String code) {
	    // तुमच्या रिपॉझिटरीचा वापर करून कोडनुसार डेटा शोधा
	    // उदाहरणार्थ: return repo.findByGrahakCode(code);
	    return repo.findAll().stream()
	               .filter(u -> u.getGrahakCode().equals(code))
	               .findFirst()
	               .orElse(null);
	}
}
