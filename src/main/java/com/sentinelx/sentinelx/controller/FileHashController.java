package com.sentinelx.sentinelx.controller;

import java.security.MessageDigest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class FileHashController {

    @GetMapping("/filehash")
    public String page() {
        return "filehash";
    }

    @PostMapping("/filehash")
    public String hashFile(@RequestParam("file") MultipartFile file,
                           Model model) {

        try {

            byte[] bytes = file.getBytes();

            model.addAttribute("filename", file.getOriginalFilename());
            model.addAttribute("md5", generate(bytes, "MD5"));
            model.addAttribute("sha256", generate(bytes, "SHA-256"));

        } catch (Exception e) {

            model.addAttribute("error", "Unable to process file.");

        }

        return "filehash";
    }

    private String generate(byte[] data, String algorithm) throws Exception {

        MessageDigest md = MessageDigest.getInstance(algorithm);

        byte[] hash = md.digest(data);

        StringBuilder sb = new StringBuilder();

        for (byte b : hash) {

            sb.append(String.format("%02x", b));

        }

        return sb.toString();
    }
}