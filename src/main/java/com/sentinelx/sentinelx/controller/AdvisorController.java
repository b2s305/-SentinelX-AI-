package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdvisorController {

    @GetMapping("/advisor")
    public String page() {
        return "advisor";
    }

    @PostMapping("/advisor")
    public String answer(@RequestParam String question,
                         Model model) {

        String q = question.toLowerCase();
        String answer;

        if(q.contains("password")){

            answer="Use at least 12 characters with uppercase, lowercase, numbers and symbols.";

        }else if(q.contains("phishing")){

            answer="Never click unknown links. Always verify the sender before sharing information.";

        }else if(q.contains("wifi")){

            answer="Avoid public Wi-Fi for banking. Use a trusted VPN whenever possible.";

        }else if(q.contains("virus")){

            answer="Keep your antivirus updated and avoid downloading files from unknown websites.";

        }else if(q.contains("url")){

            answer="Check HTTPS, verify the domain name, and avoid shortened or suspicious links.";

        }else if(q.contains("otp")){

            answer="Never share your OTP with anyone, even if they claim to be from your bank.";

        }else{

            answer="Stay updated, use strong passwords, enable two-factor authentication, and keep your software updated.";

        }

        model.addAttribute("question", question);
        model.addAttribute("answer", answer);

        return "advisor";
    }
}