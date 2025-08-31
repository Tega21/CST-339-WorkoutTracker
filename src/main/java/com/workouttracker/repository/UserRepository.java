package com.workouttracker.repository;

import com.workouttracker.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    // Custom query method that finds a user by their username
    User findByUsername(String username);

    // Custom query that finds a user by their email address
    User findByEmail(String email);
}