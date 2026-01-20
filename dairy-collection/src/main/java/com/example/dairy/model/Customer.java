package com.example.dairy.model;

import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double amount; // default 0

    @ManyToOne
    @JoinColumn(name = "department_id")  // foreign key in customer table
    private Department department;

    // Constructors
    public Customer() {}
    public Customer(String name) { this.name = name; }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}
