package com.workouttracker.service;

import com.workouttracker.model.Workout;

import jakarta.servlet.http.HttpSession;

import java.util.List;

/**
 * Defines the business service operations for managing workout records
 */
public interface WorkoutBusinessServiceInterface {

    /**
     * Creates a new workout record in the system.     *
     * @param workout the workout object containing all required details     *
     * @return true if workout was created successfully
     *         false if otherwise
     */
    boolean createWorkout(Workout workout);

    /**
     * Updates an existing workout for a specific user
     * @param workout the workout object containing updated details.
     * @param userId unique identifier of user
     */
    void updateWorkout(Workout workout, Long userId);

    /**
     * Deletes workout identified by its ID
     * @param id unique identifier of the worjout to delete
     * @param session active HttpSession
     * @return true if workout was deleted
     *         false if otherwise
     */
    boolean deleteWorkout(Long id, HttpSession session);

    /**
     * Retrieves all workout records in system.
     * @return List of all Workout objects.
     */
    List<Workout> getAllWorkouts();

    /**
     * Finds specific workout by its ID for given user.
     * @param id unique identifier of workout to retrieve
     * @param userId unique identifierof the user to make sure
     *               only workouts belonging to that specific
     *               user are returned
     * @return Worjout object if found and owned by the user,
     *         or null if no matching record exists
     */
	Workout findByIdForUser(Long id, Long userId);

}
