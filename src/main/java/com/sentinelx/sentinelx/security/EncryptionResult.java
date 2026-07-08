package com.sentinelx.sentinelx.security;

public class EncryptionResult {

    private final String iv;
    private final String cipherText;

    public EncryptionResult(String iv, String cipherText) {
        this.iv = iv;
        this.cipherText = cipherText;
    }

    public String getIv() {
        return iv;
    }

    public String getCipherText() {
        return cipherText;
    }
}