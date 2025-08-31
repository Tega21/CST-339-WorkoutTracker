package com.workouttracker.service;

import com.workouttracker.model.LoginPrincipal;
import com.workouttracker.model.User;

public interface UserBusinessServiceInterface {
    // Authenticate a user based on their login credentials (username & password)
    boolean authenticateUser(LoginPrincipal loginModel);

    // Register a new user account in the system
    boolean registerUser(User user);
}
