package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PasswordLeakController {

    @GetMapping("/passwordleak")
    public String page() {
        return "passwordleak";
    }

    @PostMapping("/passwordleak")
    public String check(@RequestParam String password,
                        Model model) {

        String result;
        String color;

        if(password.equalsIgnoreCase("password")
                || password.equalsIgnoreCase("123456")
                || password.equalsIgnoreCase("admin")
                || password.equalsIgnoreCase("qwerty")
                || password.equalsIgnoreCase("password123")) {

            result="⚠ Password found in common password database.";
            color="danger";
        }

        else if(password.length()<8){

            result="Weak Password";
            color="warning";
        }

        else{

            result="No leak detected. Password looks safe.";
            color="success";
        }

        model.addAttribute("password",password);
        model.addAttribute("result",result);
        model.addAttribute("color",color);

        return "passwordleak";
    }

}