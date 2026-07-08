package com.sentinelx.sentinelx.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sentinelx.sentinelx.entity.User;
import com.sentinelx.sentinelx.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @GetMapping("/register")
    public String register(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String saveUser(@ModelAttribute User user) {

        service.saveUser(user);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {

        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {

        User user = service.getUserByEmail(email);

        if (user == null) {

            model.addAttribute("error", "User not found");

            return "login";
        }

        if (!encoder.matches(password, user.getPassword())) {

            model.addAttribute("error", "Invalid Password");

            return "login";
        }

        return "redirect:/dashboard";
    }

}