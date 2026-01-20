package com.example.dairy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "feed_registration")
public class Feed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entryDate; // दिनांक
    private String feedCode;  // खाद्याचा कोड नं
    private String itemName;  // वस्तूचे नाव
    private Double rate;      // दर

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEntryDate() { return entryDate; }
    public void setEntryDate(String entryDate) { this.entryDate = entryDate; }
    public String getFeedCode() { return feedCode; }
    public void setFeedCode(String feedCode) { this.feedCode = feedCode; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public Double getRate() { return rate; }
    public void setRate(Double rate) { this.rate = rate; }
}
