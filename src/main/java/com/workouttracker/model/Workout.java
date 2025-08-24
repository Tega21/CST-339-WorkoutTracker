package com.workouttracker.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.util.Date;

/**
 * Represents a workout log entry.
 * Used for both web forms and REST API JSON serialization.
 *
 * CST-339 Dinesh Gudibandi
 * @author Brandon Ortega, Aaron Starley
 * @version 2.0
 * @since Milestone 7
 */
@Table("workouts")
public class Workout {

    @Id
    @JsonProperty("id")
    private Long id;

    @JsonProperty("userId")
    private Long userId;

    @NotNull(message = "Exercise name is required")
    @Size(min = 2, max = 50, message = "Exercise name must be between 2 and 50 characters")
    @JsonProperty("exerciseName")
    private String exerciseName;

    @NotNull(message = "Muscle group is required")
    @JsonProperty("muscleGroup")
    private String muscleGroup;

    @NotNull(message = "Sets is required")
    @Min(value = 1, message = "Sets must be at least 1")
    @Max(value = 50, message = "Sets cannot exceed 50")
    @JsonProperty("sets")
    private Integer sets;

    @NotNull(message = "Reps is required")
    @Min(value = 1, message = "Reps must be at least 1")
    @Max(value = 100, message = "Reps cannot exceed 100")
    @JsonProperty("reps")
    private Integer reps;

    @Min(value = 0, message = "Weight cannot be negative")
    @JsonProperty("weight")
    private Double weight;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @JsonProperty("workoutDate")
    private Date workoutDate;

    @Size(max = 500, message = "Notes cannot exceed 500 characters")
    @JsonProperty("notes")
    private String notes;

    /**
     * Default constructor
     * Initializes workout date to current date
     */
    public Workout() {
        this.workoutDate = new Date();
    }

    /**
     * Gets the workout ID
     * @return the workout ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the workout ID
     * @param id the ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the user ID who owns this workout
     * @return the user ID
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets the user ID who owns this workout
     * @param userId the user ID to set
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Gets the exercise name
     * @return the exercise name
     */
    public String getExerciseName() {
        return exerciseName;
    }

    /**
     * Sets the exercise name
     * @param exerciseName the exercise name to set
     */
    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    /**
     * Gets the muscle group
     * @return the muscle group
     */
    public String getMuscleGroup() {
        return muscleGroup;
    }

    /**
     * Sets the muscle group
     * @param muscleGroup the muscle group to set
     */
    public void setMuscleGroup(String muscleGroup) {
        this.muscleGroup = muscleGroup;
    }

    /**
     * Gets the number of sets
     * @return the number of sets
     */
    public Integer getSets() {
        return sets;
    }

    /**
     * Sets the number of sets
     * @param sets the number of sets to set
     */
    public void setSets(Integer sets) {
        this.sets = sets;
    }

    /**
     * Gets the number of reps
     * @return the number of reps
     */
    public Integer getReps() {
        return reps;
    }

    /**
     * Sets the number of reps
     * @param reps the number of reps to set
     */
    public void setReps(Integer reps) {
        this.reps = reps;
    }

    /**
     * Gets the weight used
     * @return the weight in pounds
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * Sets the weight used
     * @param weight the weight in pounds to set
     */
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    /**
     * Gets the workout date
     * @return the workout date
     */
    public Date getWorkoutDate() {
        return workoutDate;
    }

    /**
     * Sets the workout date
     * @param workoutDate the date to set
     */
    public void setWorkoutDate(Date workoutDate) {
        this.workoutDate = workoutDate;
    }

    /**
     * Gets the notes for this workout
     * @return the notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the notes for this workout
     * @param notes the notes to set
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Returns string representation of the workout
     * @return string representation
     */
    @Override
    public String toString() {
        return "Workout{" +
                "id=" + id +
                ", userId=" + userId +
                ", exerciseName='" + exerciseName + '\'' +
                ", muscleGroup='" + muscleGroup + '\'' +
                ", sets=" + sets +
                ", reps=" + reps +
                ", weight=" + weight +
                ", workoutDate=" + workoutDate +
                ", notes='" + notes + '\'' +
                '}';
    }
}