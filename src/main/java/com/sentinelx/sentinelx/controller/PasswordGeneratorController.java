package com.sentinelx.sentinelx.controller;

import java.security.SecureRandom;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PasswordGeneratorController {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBER = "0123456789";
    private static final String SYMBOL = "!@#$%^&*()_+-={}[]<>?";

    @GetMapping("/generator")
    public String generatorPage() {
        return "generator";
    }

    @PostMapping("/generator")
    public String generatePassword(
            @RequestParam(defaultValue = "12") int length,
            Model model) {

        String chars = UPPER + LOWER + NUMBER + SYMBOL;

        SecureRandom random = new SecureRandom();

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }

        model.addAttribute("password", password.toString());

        return "generator";
    }
}