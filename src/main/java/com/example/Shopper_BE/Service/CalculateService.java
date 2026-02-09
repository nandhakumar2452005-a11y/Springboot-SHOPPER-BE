package com.example.Shopper_BE.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Shopper_BE.Model.Calculate;
import com.example.Shopper_BE.Model.LoginSignup;
import com.example.Shopper_BE.Repository.CalculateRepository;
import com.example.Shopper_BE.Repository.LoginSignupRepository;


@Service
public class CalculateService {

    @Autowired
    private CalculateRepository calculateRepository;

    @Autowired
    private LoginSignupRepository loginSignupRepository;

   public ResponseEntity<String> savePayment(int loginId, Calculate cal) {
        LoginSignup login = loginSignupRepository.findById(loginId).orElse(null);
        if (login == null) {
            return ResponseEntity.badRequest().body("Invalid login ID");
        }

        cal.setLogin(login);
        cal.setDateTime(LocalDateTime.now()); // Set current date and time
        calculateRepository.save(cal);

        return ResponseEntity.ok("Payment saved successfully");
    }
}
