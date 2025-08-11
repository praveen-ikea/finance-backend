package com.praveen.finance.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "app_user")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {

// This class represents a user entity in the application
    // It can be used to store user-related information such as name, phone number, and address
    // Currently, it is empty and can be implemented as needed.

    // Example fields:
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
     private String name;
     private Long phone;
     private String address;
     private String reference;
     private String status;


    // Getters and setters can be added as needed
}
