package com.example.Shopper_BE.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Shopper_BE.Model.LoginSignup;
import com.example.Shopper_BE.Repository.LoginSignupRepository;

@Service
public class LoginSignupService {
    @Autowired
    private LoginSignupRepository loginrep;

    public LoginSignup  getUsernameAndPassword(int loginId){
        LoginSignup savedLogin = loginrep.findById(loginId).orElse(null);
        return savedLogin;
    }
    
    public LoginSignup saveUser(LoginSignup login) {
        return loginrep.save(login);
}
 
public LoginSignup login(LoginSignup login) {
    return loginrep.findByUsernameAndPassword(
            login.getUsername(),
            login.getPassword());
}
 public boolean deleteUser(int loginId) {

        if (loginrep.existsById(loginId)) {
            loginrep.deleteById(loginId);
            return true;
        } else {
            return false;
        }
    }
     public LoginSignup updateUser(int loginId, LoginSignup login) {

        return loginrep.findById(loginId).map(existingUser -> {

            existingUser.setUsername(login.getUsername());
            existingUser.setPassword(login.getPassword());

            return loginrep.save(existingUser);

        }).orElse(null);
    }
}

