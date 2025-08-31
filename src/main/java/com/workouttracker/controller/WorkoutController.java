package com.workouttracker.controller;

import com.workouttracker.model.Workout;
import com.workouttracker.repository.UserRepository; // adjust if your package/name differs
import com.workouttracker.service.WorkoutBusinessServiceInterface;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutBusinessServiceInterface workoutService;

    @Autowired
    private UserRepository userRepository; // must have a findByUsername(String) that returns your User entity

    // /** Helper: resolve current user's DB id from principal username */

    /**
     *
     * @param principal
     * @return
     */
    private Long currentUserId(Principal principal) {
        if (principal == null) return null;
        var user = userRepository.findByUsername(principal.getName());
        return (user != null) ? user.getId() : null;  // adjust getter if your field is different
    }

    @GetMapping
    public String listWorkouts(Model model, Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        // keep your existing concrete service call
        var concrete = (com.workouttracker.service.WorkoutService) workoutService;
        model.addAttribute("workouts", concrete.getUserWorkouts(userId));
        return "pages/workout-list";
    }
    //Showing form for creating a new workout.
    @GetMapping("/create")
    public String showCreateForm(Model model, Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        model.addAttribute("workout", new Workout());
        return "pages/workout-creation";
    }
    //Method that creates workout from information entered by user.
    @PostMapping("/create")
    public String createWorkout(@Valid @ModelAttribute("workout") Workout workout,
                                BindingResult result,
                                Model model,
                                Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        if (result.hasErrors()) return "pages/workout-creation";

        workout.setUserId(userId);
        workoutService.createWorkout(workout);
        return "redirect:/workouts";
    }
    //Show form for editing an existing workout
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        Workout w = workoutService.findByIdForUser(id, userId);
        if (w == null) return "redirect:/workouts";
        model.addAttribute("workout", w);
        return "pages/workout-edit";
    }
    //Method for editing an existing workout
    @PostMapping("/{id}/edit")
    public String updateWorkout(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("workout") Workout workout,
                                BindingResult result,
                                Model model,
                                Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        if (result.hasErrors()) {
            workout.setId(id);
            model.addAttribute("workout", workout);
            return "pages/workout-edit";
        }
        workout.setId(id);
        workout.setUserId(userId);
        workoutService.updateWorkout(workout, userId);
        return "redirect:/workouts";
    }
    //Method for deleting workout
    @PostMapping("/{id}/delete")
    public String deleteWorkout(@PathVariable("id") Long id, Principal principal) {
        Long userId = currentUserId(principal);
        if (userId == null) return "redirect:/login";

        // if your service's delete requires only id, call that; otherwise keep your existing signature
        // Updated to a simpler variant assuming per-user check happens inside service:
        workoutService.deleteWorkout(id, null); // pass null if your current impl ignores session; otherwise overload service
        return "redirect:/workouts";
    }
}
