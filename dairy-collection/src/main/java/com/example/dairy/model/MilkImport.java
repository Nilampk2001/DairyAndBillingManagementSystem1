package com.example.dairy.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "milk_import_logs")
public class MilkImport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String machineType;
    private String portName;
    private String importScope;
    private String startDate;
    private String endDate;
    private LocalDateTime importTime;
    private String status;

    public MilkImport() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMachineType() { return machineType; }
    public void setMachineType(String machineType) { this.machineType = machineType; }
    public String getPortName() { return portName; }
    public void setPortName(String portName) { this.portName = portName; }
    public String getImportScope() { return importScope; }
    public void setImportScope(String importScope) { this.importScope = importScope; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public LocalDateTime getImportTime() { return importTime; }
    public void setImportTime(LocalDateTime importTime) { this.importTime = importTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}