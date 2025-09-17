package com.Page.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity  // JPA entity mapped to table
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto id
    private Long id;

    private String name;
    private String department;

    public Employee() { }

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}
