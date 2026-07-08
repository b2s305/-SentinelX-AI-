package com.sentinelx.sentinelx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ScannerController {

    @GetMapping("/scanner")
    public String scannerPage() {
        return "scanner";
    }

    @PostMapping("/scanner")
    public String scanUrl(@RequestParam("url") String url, Model model) {

        String result;

        if (url.contains("@")
                || url.contains("bit.ly")
                || url.contains("tinyurl")
                || url.length() > 70) {

            result = "🔴 High Risk URL";

        } else if (url.startsWith("https://")) {

            result = "🟢 Safe URL";

        } else {

            result = "🟡 Suspicious URL";
        }

        model.addAttribute("url", url);
        model.addAttribute("result", result);

        return "scanner";
    }
}