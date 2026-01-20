package com.example.dairy.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Transient;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "kapat_rate_settings")
public class KapatRateSetting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dinank;
    private String kapatCode;
    private String grahakCode;
    private String grahakName;
    private Double kapatRate;
    private Double sansthaBonus;
    
    private String filterType; // सर्व / निवडक
    private String groupType;  // मुख्य इ.

    // हे दोन फील्ड्स डेटाबेसमध्ये सेव्ह न करता फक्त कमांडसाठी वापरले तरी चालतात
    @Transient 
    private boolean applyToAllCow;
    @Transient 
    private boolean applyToAllBuffalo;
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
	public String getKapatCode() {
		return kapatCode;
	}
	public void setKapatCode(String kapatCode) {
		this.kapatCode = kapatCode;
	}
	public String getGrahakCode() {
		return grahakCode;
	}
	public void setGrahakCode(String grahakCode) {
		this.grahakCode = grahakCode;
	}
	public String getGrahakName() {
		return grahakName;
	}
	public void setGrahakName(String grahakName) {
		this.grahakName = grahakName;
	}
	public Double getKapatRate() {
		return kapatRate;
	}
	public void setKapatRate(Double kapatRate) {
		this.kapatRate = kapatRate;
	}
	public Double getSansthaBonus() {
		return sansthaBonus;
	}
	public void setSansthaBonus(Double sansthaBonus) {
		this.sansthaBonus = sansthaBonus;
	}
	public String getFilterType() {
		return filterType;
	}
	public void setFilterType(String filterType) {
		this.filterType = filterType;
	}
	public String getGroupType() {
		return groupType;
	}
	public void setGroupType(String groupType) {
		this.groupType = groupType;
	}
	public boolean isApplyToAllCow() {
		return applyToAllCow;
	}
	public void setApplyToAllCow(boolean applyToAllCow) {
		this.applyToAllCow = applyToAllCow;
	}
	public boolean isApplyToAllBuffalo() {
		return applyToAllBuffalo;
	}
	public void setApplyToAllBuffalo(boolean applyToAllBuffalo) {
		this.applyToAllBuffalo = applyToAllBuffalo;
	}

    // Getters and Setters
    
}
