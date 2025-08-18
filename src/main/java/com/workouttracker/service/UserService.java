package com.workouttracker.service;

import com.workouttracker.model.LoginPrincipal;
import com.workouttracker.model.User;
import com.workouttracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserBusinessServiceInterface {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public boolean authenticateUser(LoginPrincipal loginModel) {
        // Spring Security handles this now
        return false;
    }

    @Override
    public boolean registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        // ENCODE THE PASSWORD BEFORE SAVING!
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
        System.out.println("User registered in database: " + user.getUsername());
        return true;
    }
}