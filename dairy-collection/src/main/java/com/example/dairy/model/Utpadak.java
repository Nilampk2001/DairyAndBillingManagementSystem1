package com.example.dairy.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "utpadak")
public class Utpadak {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    

    private LocalDate dinank;

    private String vibhag;
    private String grahakCode;
    private String dudhPrakar;

    // व्यक्तिगत माहिती
    private String nav;
    private String englishNav;
    private String patta;
    private String jilha;
    private String taluka;
    private String gav;
    private String utpadakNo;
    private String fixDar;

    // बँक
    private String bankName;
    private String ifsc;
    private String accountNo;
    private String branch;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDate getDinank() {
	    return dinank;
	}

	public void setDinank(LocalDate dinank) {
	    this.dinank = dinank;
	}

	public String getVibhag() {
		return vibhag;
	}
	public void setVibhag(String vibhag) {
		this.vibhag = vibhag;
	}
	public String getGrahakCode() {
		return grahakCode;
	}
	public void setGrahakCode(String grahakCode) {
		this.grahakCode = grahakCode;
	}
	public String getDudhPrakar() {
		return dudhPrakar;
	}
	public void setDudhPrakar(String dudhPrakar) {
		this.dudhPrakar = dudhPrakar;
	}
	public String getNav() {
		return nav;
	}
	public void setNav(String nav) {
		this.nav = nav;
	}
	public String getEnglishNav() {
		return englishNav;
	}
	public void setEnglishNav(String englishNav) {
		this.englishNav = englishNav;
	}
	public String getPatta() {
		return patta;
	}
	public void setPatta(String patta) {
		this.patta = patta;
	}
	public String getJilha() {
		return jilha;
	}
	public void setJilha(String jilha) {
		this.jilha = jilha;
	}
	public String getTaluka() {
		return taluka;
	}
	public void setTaluka(String taluka) {
		this.taluka = taluka;
	}
	public String getGav() {
		return gav;
	}
	public void setGav(String gav) {
		this.gav = gav;
	}
	public String getUtpadakNo() {
		return utpadakNo;
	}
	public void setUtpadakNo(String utpadakNo) {
		this.utpadakNo = utpadakNo;
	}
	public String getFixDar() {
		return fixDar;
	}
	public void setFixDar(String fixDar) {
		this.fixDar = fixDar;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public Object setKapatRate(Double kapatRate) {
		// TODO Auto-generated method stub
		return null;
	}
    
    

    // getters & setters (IDE ने generate करा)
    // ... (omitted for brevity)
    // include all getters/setters for fields above
}
