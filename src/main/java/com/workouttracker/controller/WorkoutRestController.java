package com.workouttracker.controller;

import com.workouttracker.model.Workout;
import com.workouttracker.service.WorkoutBusinessServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST API Controller for Workout operations
 * Provides endpoints to retrieve workout data in JSON format
 * All endpoints are secured with Spring Security Basic Authentication
 *
 * CST-339 Dinesh Gudibandi
 * @author Brandon Ortega, Aaron Starley
 * @version 1.0
 * @since Milestone 7
 */
@RestController
@RequestMapping("/api/v1/workouts")
public class WorkoutRestController {

    @Autowired
    private WorkoutBusinessServiceInterface workoutService;

    /**
     * REST API 1: Retrieves all workouts
     * Returns all workouts in the system (or for authenticated user if security is implemented)
     *
     * @return ResponseEntity containing list of all workouts in JSON format
     * @apiNote GET /api/v1/workouts
     * @apiSuccess {200} Returns list of workouts
     * @apiError {401} Unauthorized - Invalid or missing authentication
     * @apiError {500} Internal Server Error
     */
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllWorkouts() {
        try {
            // Get all workouts from the service
            List<Workout> workouts = workoutService.getAllWorkouts();

            if (workouts.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(workouts);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Error retrieving workouts", e.getMessage()));
        }
    }

    /**
     * REST API 2: Retrieves a specific workout by ID
     *
     * @param id The unique identifier of the workout
     * @return ResponseEntity containing the requested workout in JSON format
     * @apiNote GET /api/v1/workouts/{id}
     * @apiSuccess {200} Returns the requested workout
     * @apiError {401} Unauthorized - Invalid or missing authentication
     * @apiError {404} Not Found - Workout with specified ID not found
     * @apiError {500} Internal Server Error
     */
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getWorkoutById(@PathVariable("id") Long id) {
        try {
            // Since your interface doesn't have getWorkoutById, we'll get all and filter
            List<Workout> workouts = workoutService.getAllWorkouts();

            Optional<Workout> workout = workouts.stream()
                    .filter(w -> w.getId().equals(id))
                    .findFirst();

            if (!workout.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("Workout not found", "No workout found with ID: " + id));
            }

            return ResponseEntity.ok(workout.get());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Error retrieving workout", e.getMessage()));
        }
    }

    /**
     * Error response class for API error messages
     */
    static class ErrorResponse {
        private String error;
        private String message;
        private long timestamp;

        public ErrorResponse(String error, String message) {
            this.error = error;
            this.message = message;
            this.timestamp = System.currentTimeMillis();
        }

        // Getters
        public String getError() { return error; }
        public String getMessage() { return message; }
        public long getTimestamp() { return timestamp; }
    }
}