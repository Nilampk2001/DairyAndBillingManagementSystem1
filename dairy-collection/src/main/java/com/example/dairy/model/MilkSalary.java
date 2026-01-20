package com.example.dairy.model;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;


@Entity
@Table(name = "milk_salary_reports") // टेबलचे नाव
public class MilkSalary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // माहितीचा प्रकार
    @Column(name = "info_type")
    private String infoType;

    private String department;
    
    @Column(name = "individual_name")
    private String individualName;

    @Column(name = "person_id")
    private Integer personId;

    // दुधाचा प्रकार
    @Column(name = "milk_type")
    private String milkType;

    // दिनांक
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fromDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate toDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate distributionDate;

    // शाखा / बँक माहिती
    @Column(name = "branch_type")
    private String branchType;

    @Column(name = "branch_code")
    private String branchCode;

    // Default Constructor
    public MilkSalary() {}

    // Getters and Setters (Lombok नसल्यामुळे मॅन्युअली)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getInfoType() { return infoType; }
    public void setInfoType(String infoType) { this.infoType = infoType; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getIndividualName() { return individualName; }
    public void setIndividualName(String individualName) { this.individualName = individualName; }

    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }

    public String getMilkType() { return milkType; }
    public void setMilkType(String milkType) { this.milkType = milkType; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public LocalDate getDistributionDate() { return distributionDate; }
    public void setDistributionDate(LocalDate distributionDate) { this.distributionDate = distributionDate; }

    public String getBranchType() { return branchType; }
    public void setBranchType(String branchType) { this.branchType = branchType; }

    public String getBranchCode() { return branchCode; }
    public void setBranchCode(String branchCode) { this.branchCode = branchCode; }
}
