package com.example.Shopper_BE.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginSignup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Integer loginId;
    private String username;
    private String password;
}
