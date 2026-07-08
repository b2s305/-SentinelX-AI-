package com.sentinelx.sentinelx.controller;

import com.sentinelx.sentinelx.entity.Vault;
import com.sentinelx.sentinelx.service.VaultService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VaultController {

    @Autowired
    private VaultService service;

    @GetMapping("/vault")
    public String vault(Model model) {

        model.addAttribute("vault", new Vault());
        model.addAttribute("list", service.getAll());

        return "vault";
    }

    @PostMapping("/vault/save")
    public String save(@ModelAttribute Vault vault) {

        service.save(vault);

        return "redirect:/vault";
    }

    @GetMapping("/vault/view/{id}")
    public String viewPassword(@PathVariable Long id, Model model) {

        Vault vault = service.getById(id);

        String decryptedPassword = service.decryptPassword(vault);

        model.addAttribute("vault", vault);
        model.addAttribute("password", decryptedPassword);

        return "view-password";
    }

    @GetMapping("/vault/delete/{id}")
    public String delete(@PathVariable Long id){

        service.delete(id);

        return "redirect:/vault";
    }
    @GetMapping("/vault/edit/{id}")
    public String edit(@PathVariable Long id, Model model){

        Vault vault = service.getById(id);

        model.addAttribute("vault", vault);

        return "edit-vault";
    }

    @PostMapping("/vault/update")
    public String update(@ModelAttribute Vault vault){

        service.update(vault);

        return "redirect:/vault";
    
   
    }

}