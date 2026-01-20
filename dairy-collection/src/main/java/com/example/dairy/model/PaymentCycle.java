package com.example.dairy.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "payment_cycles")
public class PaymentCycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String department;
    
    public PaymentCycle() {}
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}