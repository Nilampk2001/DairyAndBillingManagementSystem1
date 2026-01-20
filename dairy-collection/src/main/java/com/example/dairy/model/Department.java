package com.example.dairy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;       // विभागाचा कोड
    private String name;       // विभागाचं नाव
    private String branchName; // शाखेचं नाव
    private String address;    // पत्ता
    private String rateType;   // दर प्रकार (Regular / Special)
    private String billType;   // बिल प्रकार (Milk / Curd / Both)
    
    
public Department() {}
    
    public Department(String code, String name, String branchName, String address, String rateType, String billType) {
        this.code = code;
        this.name = name;
        this.branchName = branchName;
        this.address = address;
        this.rateType = rateType;
        this.billType = billType;
    }

    // ✅ Getters आणि Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getBranchName() {
        return branchName;
    }
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getRateType() {
        return rateType;
    }
    public void setRateType(String rateType) {
        this.rateType = rateType;
    }

    public String getBillType() {
        return billType;
    }
    public void setBillType(String billType) {
        this.billType = billType;
    }
}
