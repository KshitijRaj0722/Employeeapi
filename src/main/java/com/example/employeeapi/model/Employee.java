package com.example.employeeapi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employees")
public class Employee {
    @Id
    private String employeeId;
    private String name;
    private String email;
    private String location;

    // Getters and setters here
}

