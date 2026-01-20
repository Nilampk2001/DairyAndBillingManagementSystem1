package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_debits")
public class Debit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pavatiNo;
    private LocalDate date;
    private String grahakCode;
    private String grahakName;
    private Double amount;       // नावे टाकलेली रक्कम
    private Double balance;      // त्यावेळची शिल्लक
    private String details;      // तपशील

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPavatiNo() { return pavatiNo; }
    public void setPavatiNo(Long pavatiNo) { this.pavatiNo = pavatiNo; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getGrahakCode() { return grahakCode; }
    public void setGrahakCode(String grahakCode) { this.grahakCode = grahakCode; }
    public String getGrahakName() { return grahakName; }
    public void setGrahakName(String grahakName) { this.grahakName = grahakName; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
