package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmailBreachController {

    @GetMapping("/emailbreach")
    public String page() {
        return "emailbreach";
    }

    @PostMapping("/emailbreach")
    public String check(@RequestParam String email,
                        Model model) {

        String result;
        String color;
        String recommendation;

        email = email.toLowerCase();

        if(email.contains("admin")
                || email.contains("test")
                || email.contains("demo")) {

            result = "⚠ High Risk";
            color = "danger";
            recommendation = "This email appears in a simulated breach database. Change your password immediately and enable Two-Factor Authentication.";

        }
        else if(email.endsWith("@gmail.com")) {

            result = "🟡 Medium Risk";
            color = "warning";
            recommendation = "No breach detected, but use a unique password and enable Two-Factor Authentication.";

        }
        else {

            result = "🟢 Safe";
            color = "success";
            recommendation = "No known breach detected in the simulation. Continue using strong security practices.";

        }

        model.addAttribute("email", email);
        model.addAttribute("result", result);
        model.addAttribute("color", color);
        model.addAttribute("recommendation", recommendation);

        return "emailbreach";
    }
}