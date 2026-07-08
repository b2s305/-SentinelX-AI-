package com.sentinelx.sentinelx.controller;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CryptoController {

    private final String SECRET = "1234567890123456";

    @GetMapping("/crypto")
    public String cryptoPage() {
        return "crypto";
    }

    @PostMapping("/crypto")
    public String crypto(@RequestParam String text,
                         @RequestParam String action,
                         Model model) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(SECRET.getBytes(), "AES");

            Cipher cipher = Cipher.getInstance("AES");

            if(action.equals("encrypt")){

                cipher.init(Cipher.ENCRYPT_MODE,key);

                String encrypted =
                        Base64.getEncoder().encodeToString(
                                cipher.doFinal(text.getBytes()));

                model.addAttribute("result", encrypted);

            }else{

                cipher.init(Cipher.DECRYPT_MODE,key);

                String decrypted =
                        new String(cipher.doFinal(
                                Base64.getDecoder().decode(text)));

                model.addAttribute("result", decrypted);

            }

        }catch(Exception e){

            model.addAttribute("result","Invalid Data");

        }

        model.addAttribute("text",text);

        return "crypto";
    }

}