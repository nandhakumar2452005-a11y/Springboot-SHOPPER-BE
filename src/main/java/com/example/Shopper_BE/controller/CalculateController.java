package com.example.Shopper_BE.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Shopper_BE.Model.Calculate;
import com.example.Shopper_BE.Repository.LoginSignupRepository;
import com.example.Shopper_BE.Service.CalculateService;
@CrossOrigin(origins = "http://localhost:3000") // Allow requests from React app
@RestController
@RequestMapping("/payment")
public class CalculateController {

  @Autowired
  private CalculateService calculateService;
  @Autowired
  private LoginSignupRepository loginSignupRepository;

  @PostMapping("/save/{loginId}")
  public ResponseEntity<String> savePayment(@PathVariable int loginId, @RequestBody Calculate cal) {

    return calculateService.savePayment(loginId, cal);

  }
}
