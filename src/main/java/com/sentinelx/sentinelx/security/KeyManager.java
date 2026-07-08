package com.sentinelx.sentinelx.security;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class KeyManager {

    private static final String SECRET = "12345678901234567890123456789012";

    public static SecretKey getKey() {
        return new SecretKeySpec(
                SECRET.getBytes(StandardCharsets.UTF_8),
                "AES"
        );
    }
}