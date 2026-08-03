package com.university.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // Tells Hibernate to map this class to a SQL Database Table
@Table(name = "students") // Maps the class to the "students" table
public class Student {

    @Id // Denotes this field as the Primary Key
    private int id;
    
    private String name;
    private String email;
    private double cgpa;

    // Default constructor (required by Hibernate!)
    public Student() {
    }

    public Student(int id, String name, String email, double cgpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}
