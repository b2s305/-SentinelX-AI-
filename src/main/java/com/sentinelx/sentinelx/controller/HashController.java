package com.sentinelx.sentinelx.controller;

import java.security.MessageDigest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HashController {

    @GetMapping("/hash")
    public String page() {
        return "hash";
    }

    @PostMapping("/hash")
    public String generate(@RequestParam String text, Model model) {

        model.addAttribute("text", text);

        model.addAttribute("md5", hash(text,"MD5"));
        model.addAttribute("sha1", hash(text,"SHA-1"));
        model.addAttribute("sha256", hash(text,"SHA-256"));
        model.addAttribute("sha512", hash(text,"SHA-512"));

        return "hash";
    }

    private String hash(String input,String algorithm){

        try{

            MessageDigest md=MessageDigest.getInstance(algorithm);

            byte[] bytes=md.digest(input.getBytes());

            StringBuilder sb=new StringBuilder();

            for(byte b:bytes){

                sb.append(String.format("%02x",b));

            }

            return sb.toString();

        }
        catch(Exception e){

            return "Error";

        }

    }

}