package com.example.dairy.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "milk_records")
public class MilkRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateCollected;
    private String shift;
    private Double liters;
    private Double fat;
    private Double snf;
    private Double ratePerLiter;
    private Double amount;

    @ManyToOne
    @JoinColumn(name = "farmer_id")
    private Farmer farmer;

    public MilkRecord() {}

    @PrePersist
    @PreUpdate
    public void calculateAmount() {
        if (liters != null && ratePerLiter != null) {
            this.amount = this.liters * this.ratePerLiter;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDateCollected() { return dateCollected; }
    public void setDateCollected(LocalDate dateCollected) { this.dateCollected = dateCollected; }
    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }
    public Double getLiters() { return liters; }
    public void setLiters(Double liters) { this.liters = liters; }
    public Double getFat() { return fat; }
    public void setFat(Double fat) { this.fat = fat; }
    public Double getSnf() { return snf; }
    public void setSnf(Double snf) { this.snf = snf; }
    public Double getRatePerLiter() { return ratePerLiter; }
    public void setRatePerLiter(Double ratePerLiter) { this.ratePerLiter = ratePerLiter; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public Farmer getFarmer() { return farmer; }
    public void setFarmer(Farmer farmer) { this.farmer = farmer; }
}
