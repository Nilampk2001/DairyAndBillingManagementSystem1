package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "deposits")
public class Deposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pavatiNo;      // पावती क्रमांक
    private LocalDate date;      // दिनांक
    private String grahakCode;   // ग्राहकाचा कोड नं
    private String grahakName;   // ग्राहकाचे नाव
    private Double amount;       // रक्कम (जी जमा केली)
    private Double balance;      // त्यावेळची शिल्लक रक्कम
   

    private String details; // "तपशील" साठी

    // Getter Method (हा नसेल किंवा नावामध्ये चूक असेल तर एरर येते)
    public String getDetails() {
        return details;
    }

    // Setter Method
    public void setDetails(String details) {
        this.details = details;
    }
    
    // Default Constructor
    public Deposit() {}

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
}