package com.example.Shopper_BE.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Shopper_BE.Model.LoginSignup;
import com.example.Shopper_BE.Service.LoginSignupService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/login-signup")
public class LoginSignupController {

    @Autowired
    private LoginSignupService loginservice;

    @GetMapping("/login/{loginId}")
    public LoginSignup getUsernameAndPassword(@PathVariable int loginId) {
        return loginservice.getUsernameAndPassword(loginId);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody LoginSignup login) {

        LoginSignup savedUser = loginservice.saveUser(login);

        return ResponseEntity.ok(
                Map.of("message", "Signup success ✅", "data", savedUser));
    }

    @DeleteMapping("/delete/{loginId}")
    public ResponseEntity<?> deleteUser(@PathVariable int loginId) {

        boolean deleted = loginservice.deleteUser(loginId);

        if (deleted) {
            return ResponseEntity.ok(
                    Map.of("message", "User deleted successfully ✅"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of("message", "User not found ❌"));
        }
    }

    @PutMapping("/update/{loginId}")
    public ResponseEntity<?> updateUser(
            @PathVariable int loginId,
            @RequestBody LoginSignup login) {

        LoginSignup updatedUser = loginservice.updateUser(loginId, login);

        if (updatedUser != null) {
            return ResponseEntity.ok(
                    Map.of("message", "User updated successfully ✅",
                            "data", updatedUser));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of("message", "User not found ❌"));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginSignup login) {

        LoginSignup user = loginservice.login(login);

        if (user != null) {
            return ResponseEntity.ok(
                    Map.of("message", "Login success ✅"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of("message", "Invalid username or password ❌"));
        }
    }
}
