package com.sentinelx.sentinelx.security;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

public class CryptoService {

    private static final int IV_LENGTH = 12;
    private static final int TAG_LENGTH = 128;

    public static EncryptionResult encrypt(String plainText) {

        try {

            byte[] iv = new byte[IV_LENGTH];
            SecureRandom random = new SecureRandom();
            random.nextBytes(iv);

            SecretKey key = KeyManager.getKey();

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

            GCMParameterSpec spec =
                    new GCMParameterSpec(TAG_LENGTH, iv);

            cipher.init(Cipher.ENCRYPT_MODE, key, spec);

            byte[] cipherBytes =
                    cipher.doFinal(
                            plainText.getBytes(StandardCharsets.UTF_8));

            return new EncryptionResult(

                    Base64.getEncoder().encodeToString(iv),

                    Base64.getEncoder().encodeToString(cipherBytes)

            );

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    public static String decrypt(String ivText,
                                 String cipherText) {

        try {

            SecretKey key = KeyManager.getKey();

            Cipher cipher =
                    Cipher.getInstance("AES/GCM/NoPadding");

            byte[] iv =
                    Base64.getDecoder().decode(ivText);

            GCMParameterSpec spec =
                    new GCMParameterSpec(TAG_LENGTH, iv);

            cipher.init(Cipher.DECRYPT_MODE, key, spec);

            byte[] decrypted =
                    cipher.doFinal(

                            Base64.getDecoder()
                                    .decode(cipherText));

            return new String(decrypted,
                    StandardCharsets.UTF_8);

        }

        catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

}