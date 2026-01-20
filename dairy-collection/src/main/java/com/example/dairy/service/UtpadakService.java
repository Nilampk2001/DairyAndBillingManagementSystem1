package com.example.dairy.service;

import com.example.dairy.model.Utpadak;

import java.util.List;

public interface UtpadakService {

    void save(Utpadak utpadak);

    List<Utpadak> getAll();

    Utpadak getById(Long id);

    void delete(Long id);

	  List<Utpadak> getAllUtpadak();

	Utpadak getUtpadakByGrahakCode(String code);
	       
}
