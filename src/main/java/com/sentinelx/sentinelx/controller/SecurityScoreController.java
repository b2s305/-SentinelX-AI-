package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SecurityScoreController {

    @GetMapping("/securityscore")
    public String page() {
        return "securityscore";
    }

    @PostMapping("/securityscore")
    public String calculate(
            @RequestParam int password,
            @RequestParam int twofa,
            @RequestParam int antivirus,
            @RequestParam int updates,
            Model model) {

        int score = password + twofa + antivirus + updates;

        String level;
        String color;
        String advice;

        if(score >= 90){
            level = "Excellent";
            color = "success";
            advice = "Your cybersecurity posture is excellent.";
        }
        else if(score >= 70){
            level = "Good";
            color = "primary";
            advice = "Your security is good, but there is room for improvement.";
        }
        else if(score >= 50){
            level = "Average";
            color = "warning";
            advice = "Improve your security settings to reduce risk.";
        }
        else{
            level = "Poor";
            color = "danger";
            advice = "Your system is at high risk. Improve your security immediately.";
        }

        model.addAttribute("score", score);
        model.addAttribute("level", level);
        model.addAttribute("color", color);
        model.addAttribute("advice", advice);

        return "securityscore";
    }
}