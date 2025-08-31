package com.workouttracker.controller;

import com.workouttracker.model.LoginPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {
    /**
     * Displays the login page.
     *
     * @return the login page template
     */
    @GetMapping("/login")
    public String showLogin(Model model,
                            @RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout) {

        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password");
        }

        if (logout != null) {
            model.addAttribute("successMessage", "You have been logged out successfully");
        }

        // Spring Security handles the form processing, but we still need the form object
        model.addAttribute("loginPrincipal", new LoginPrincipal());
        return "pages/login";
    }
}