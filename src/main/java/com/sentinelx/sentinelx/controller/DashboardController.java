package com.sentinelx.sentinelx.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sentinelx.sentinelx.service.DashboardService;

@Controller
public class DashboardController {

    @Autowired
    DashboardService dashboardService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
    	

        model.addAttribute("total",
                dashboardService.totalPasswords());

        model.addAttribute("weak",
                dashboardService.weakPasswords());

        model.addAttribute("strong",
                dashboardService.strongPasswords());

        model.addAttribute("risk",
                dashboardService.highRiskPasswords());

        model.addAttribute("vaults",
                dashboardService.recentPasswords());
        model.addAttribute(
                        "strengths",
                        dashboardService.passwordStrength());
        

        return "dashboard";
    }
      
    
}
    