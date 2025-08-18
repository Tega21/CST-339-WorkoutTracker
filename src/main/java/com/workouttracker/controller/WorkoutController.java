package com.workouttracker.controller;

import com.workouttracker.model.Workout;
import com.workouttracker.security.CustomUserDetails;
import com.workouttracker.service.WorkoutBusinessServiceInterface;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutBusinessServiceInterface workoutService;

    @GetMapping
    public String listWorkouts(Model model,
                               @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        Long userId = currentUser.getUserId();  // <-- use getUserId()
        var concrete = (com.workouttracker.service.WorkoutService) workoutService;
        model.addAttribute("workouts", concrete.getUserWorkouts(userId));
        return "pages/workout-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model,
                                 @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        model.addAttribute("workout", new Workout());
        return "pages/workout-creation";
    }

    @PostMapping("/create")
    public String createWorkout(@Valid @ModelAttribute("workout") Workout workout,
                                BindingResult result,
                                Model model,
                                @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        if (result.hasErrors()) return "pages/workout-creation";

        workout.setUserId(currentUser.getUserId());  // <-- use getUserId()
        workoutService.createWorkout(workout);
        return "redirect:/workouts";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id,
                               Model model,
                               @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        Long userId = currentUser.getUserId();
        Workout w = workoutService.findByIdForUser(id, userId);
        if (w == null) return "redirect:/workouts";
        model.addAttribute("workout", w);
        return "pages/workout-edit";
    }

    @PostMapping("/{id}/edit")
    public String updateWorkout(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("workout") Workout workout,
                                BindingResult result,
                                Model model,
                                @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        Long userId = currentUser.getUserId();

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

    @PostMapping("/{id}/delete")
    public String deleteWorkout(@PathVariable("id") Long id,
                                HttpSession session,
                                @AuthenticationPrincipal CustomUserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";
        // keeps your current service signature
        workoutService.deleteWorkout(id, session);
        return "redirect:/workouts";
    }
}
