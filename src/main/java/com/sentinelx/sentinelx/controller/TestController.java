package com.sentinelx.sentinelx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sentinelx.sentinelx.security.CryptoService;
import com.sentinelx.sentinelx.security.EncryptionResult;

@RestController
public class TestController {

    @GetMapping("/crypto-test")
    public String test() {

        EncryptionResult result =
                CryptoService.encrypt("Hello SentinelX");

        String decrypted =
                CryptoService.decrypt(
                        result.getIv(),
                        result.getCipherText());

        return "<h2>Crypto Test</h2>"
                + "<br><b>IV:</b> " + result.getIv()
                + "<br><br><b>Encrypted:</b> "
                + result.getCipherText()
                + "<br><br><b>Decrypted:</b> "
                + decrypted;
    }
}