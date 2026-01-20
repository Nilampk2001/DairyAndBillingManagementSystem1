package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales_main")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long pavatiNo; // पावती क्रमांक
    private LocalDate date;
    private String grahakCode;
    private String grahakName;
    
    private Double netAmount;     // निवडक रक्कम
    private Double extraCharges;  // भाडे व इतर खर्च
    private Double totalAmount;   // एकूण रक्कम
    private Double cashReceived;  // रोख जमा
    private Double balance;       // शिल्लक बाकी
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getPavatiNo() {
		return pavatiNo;
	}
	public void setPavatiNo(Long pavatiNo) {
		this.pavatiNo = pavatiNo;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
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
	public Double getNetAmount() {
		return netAmount;
	}
	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}
	public Double getExtraCharges() {
		return extraCharges;
	}
	public void setExtraCharges(Double extraCharges) {
		this.extraCharges = extraCharges;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getCashReceived() {
		return cashReceived;
	}
	public void setCashReceived(Double cashReceived) {
		this.cashReceived = cashReceived;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
    
    // Getters and Setters
    
    
}