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
        return false;
    }

    @Override
    public boolean registerUser(User user) {
        // Check if username already exists in the database
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username already exists");
        }
        // Check if email already exists in the database
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        // Encode the password before saving the user to the database
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save the new user record in the databas
        userRepository.save(user);
        System.out.println("User registered in database: " + user.getUsername());
        return true; // Return true if registration succeeded
    }
}