package com.example.Shopper_BE.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Shopper_BE.Model.Calculate;

public interface CalculateRepository extends JpaRepository<Calculate, Integer> {
    
}
