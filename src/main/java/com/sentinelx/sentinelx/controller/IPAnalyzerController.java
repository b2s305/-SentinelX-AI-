package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IPAnalyzerController {

    @GetMapping("/ipanalyzer")
    public String page() {
        return "ipanalyzer";
    }

    @PostMapping("/ipanalyzer")
    public String analyze(@RequestParam String ip, Model model) {

        String result;
        String type = "";
        String recommendation = "";
        String color = "success";

        if (!ip.matches("^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$")) {

            result = "❌ Invalid IPv4 Address";
            color = "danger";
        }

        else if(ip.startsWith("127.")){

            result="🔄 Loopback Address";
            type="Localhost";
            recommendation="Used for local testing only.";
            color="warning";

        }

        else if(ip.startsWith("192.168.")
                || ip.startsWith("10.")
                || ip.matches("^172\\.(1[6-9]|2\\d|3[0-1])\\..*")){

            result="🟢 Private IP";
            type="Internal Network";
            recommendation="Not accessible from the public Internet.";

        }

        else{

            result="🌍 Public IP";
            type="Internet Accessible";
            recommendation="Avoid exposing unnecessary services.";

        }

        model.addAttribute("ip", ip);
        model.addAttribute("result", result);
        model.addAttribute("type", type);
        model.addAttribute("recommendation", recommendation);
        model.addAttribute("color", color);

        return "ipanalyzer";
    }
}