package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "utpadak")   // 👈 actual utpadak table
public class Supplier1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "grahakCode")
    private String grahakCode;

    @Column(name = "nav")
    private String nav;

    @Column(name = "patta")
    private String patta;

    @Column(name = "utpadakNo")
    private String utpadakNo;
    
    @Column(name = "dinank")
    private LocalDate dinank;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getGrahakCode() {
		return grahakCode;
	}

	public void setGrahakCode(String grahakCode) {
		this.grahakCode = grahakCode;
	}

	public String getNav() {
		return nav;
	}

	public void setNav(String nav) {
		this.nav = nav;
	}

	public String getPatta() {
		return patta;
	}

	public void setPatta(String patta) {
		this.patta = patta;
	}

	public String getUtpadakNo() {
		return utpadakNo;
	}

	public void setUtpadakNo(String utpadakNo) {
		this.utpadakNo = utpadakNo;
	}

	public LocalDate getDinank() {
		return dinank;
	}

	public void setDinank(LocalDate dinank) {
		this.dinank = dinank;
	}


	
}
