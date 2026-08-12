package com.kh.practice.service;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class SetAESSecretKey {

    private final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int IV_SIZE = 12;
    private static final int TAG_LENGTH = 128;

    private final String secretKey = "8fK2x7vQpLm3Yw9ZaBc1Ng==";
    private final SecretKey key;

    public SetAESSecretKey() {
        byte[] keyBytes =
                Base64.getDecoder().decode(secretKey);
        if (keyBytes.length != 16) {
            throw new IllegalArgumentException(
                    "AES-128 key must be exactly 16 bytes"
            );
        }

        this.key = new SecretKeySpec(keyBytes, "AES");
    }

    public String encrypt(String message) throws Exception {

        // Generate a random IV for every encryption
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);

        Cipher cipher =
                Cipher.getInstance(ALGORITHM);

        GCMParameterSpec spec =
                new GCMParameterSpec(TAG_LENGTH, iv);

        cipher.init(
                Cipher.ENCRYPT_MODE,
                key,
                spec
        );

        byte[] encrypted =
                cipher.doFinal(
                        message.getBytes(StandardCharsets.UTF_8)
                );

        // IV + encrypted data
        byte[] result =
                new byte[iv.length + encrypted.length];

        System.arraycopy(
                iv,
                0,
                result,
                0,
                iv.length
        );

        System.arraycopy(
                encrypted,
                0,
                result,
                iv.length,
                encrypted.length
        );

        return Base64.getEncoder()
                .encodeToString(result);
    }

    public String decrypt(String encryptedMessage)
            throws Exception {

        byte[] data =
                Base64.getDecoder()
                        .decode(encryptedMessage);

        // Extract IV
        byte[] iv = new byte[IV_SIZE];

        System.arraycopy(
                data,
                0,
                iv,
                0,
                IV_SIZE
        );

        // Extract ciphertext + authentication tag
        byte[] encrypted =
                new byte[data.length - IV_SIZE];

        System.arraycopy(
                data,
                IV_SIZE,
                encrypted,
                0,
                encrypted.length
        );

        Cipher cipher =
                Cipher.getInstance(ALGORITHM);

        GCMParameterSpec spec =
                new GCMParameterSpec(TAG_LENGTH, iv);

        cipher.init(
                Cipher.DECRYPT_MODE,
                key,
                spec
        );

        byte[] decrypted =
                cipher.doFinal(encrypted);

        return new String(
                decrypted,
                StandardCharsets.UTF_8
        );
    }
}
