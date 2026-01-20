package com.example.dairy.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String branchCode;
    private String branchName;
    private String address;
    private String mobile;
    private String cstNo;
    private String gstNo;
    private String district;
    private String taluka;
    private String pincode;
    private String village;

    // ✅ Constructors
    public Branch() {}

    public Branch(LocalDate date, String branchCode, String branchName, String address,
                  String mobile, String cstNo, String gstNo, String district,
                  String taluka, String pincode, String village) {
        this.date = date;
        this.branchCode = branchCode;
        this.branchName = branchName;
        this.address = address;
        this.mobile = mobile;
        this.cstNo = cstNo;
        this.gstNo = gstNo;
        this.district = district;
        this.taluka = taluka;
        this.pincode = pincode;
        this.village = village;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getBranchCode() { return branchCode; }
    public void setBranchCode(String branchCode) { this.branchCode = branchCode; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getCstNo() { return cstNo; }
    public void setCstNo(String cstNo) { this.cstNo = cstNo; }

    public String getGstNo() { return gstNo; }
    public void setGstNo(String gstNo) { this.gstNo = gstNo; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getTaluka() { return taluka; }
    public void setTaluka(String taluka) { this.taluka = taluka; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }

	public void setId(Long id2) {
		// TODO Auto-generated method stub
		
	}
}
