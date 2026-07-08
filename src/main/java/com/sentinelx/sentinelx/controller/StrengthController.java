package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StrengthController {

    @GetMapping("/passwordstrength")
    public String page() {
        return "strength";   // Loads strength.html
    }

    @PostMapping("/passwordstrength")
    public String check(@RequestParam String password, Model model) {

        int score = 0;

        if(password.length() >= 8)
            score++;

        if(password.matches(".*[A-Z].*"))
            score++;

        if(password.matches(".*[a-z].*"))
            score++;

        if(password.matches(".*\\d.*"))
            score++;

        if(password.matches(".*[!@#$%^&*()].*"))
            score++;

        String result;

        if(score <= 2)
            result = "🔴 Weak";
        else if(score <= 4)
            result = "🟡 Medium";
        else
            result = "🟢 Strong";

        model.addAttribute("password", password);
        model.addAttribute("result", result);
        model.addAttribute("score", score * 20);

        return "strength";
    }
}