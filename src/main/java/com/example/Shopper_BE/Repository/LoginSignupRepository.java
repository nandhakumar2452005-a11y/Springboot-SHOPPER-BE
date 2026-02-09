package com.example.Shopper_BE.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Shopper_BE.Model.LoginSignup;

@Repository
public interface LoginSignupRepository
        extends JpaRepository<LoginSignup, Integer> {

    LoginSignup findByUsernameAndPassword(String username, String password);
}
