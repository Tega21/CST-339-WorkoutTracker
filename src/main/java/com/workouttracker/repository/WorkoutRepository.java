package com.workouttracker.repository;

import com.workouttracker.model.Workout;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutRepository extends CrudRepository<Workout, Long> {

    // Custom query method: retrieves all workouts that belong to a specific user
    List<Workout> findByUserId(Long userId);
}