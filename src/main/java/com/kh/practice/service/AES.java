package com.kh.practice.service;

import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class AES {

    private static final int KEY_SIZE = 128;
    private static final int IV_SIZE = 12;
    private static final int TAG_LENGTH = 128;

    private final SecretKey key;
    public AES() throws Exception {
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(KEY_SIZE);

        this.key = generator.generateKey();
    }

    public String encrypt(String message) throws Exception {
        if (key == null) {
            throw new IllegalStateException("AES key is null");
        }

        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        GCMParameterSpec spec =
                new GCMParameterSpec(TAG_LENGTH, iv);

        System.out.println("Key algorithm: " + key.getAlgorithm());
        System.out.println("Key format: " + key.getFormat());
        System.out.println("IV length: " + iv.length);

        cipher.init(
                Cipher.ENCRYPT_MODE,
                key,
                spec
        );

        byte[] encrypted =
                cipher.doFinal(
                        message.getBytes(StandardCharsets.UTF_8)
                );

        byte[] result = new byte[iv.length + encrypted.length];

        System.arraycopy(iv, 0, result, 0, iv.length);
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

    public String decrypt(String encryptedMessage) throws Exception {

        if (key == null) {
            throw new IllegalStateException("AES key is null");
        }

        byte[] data =
                Base64.getDecoder().decode(encryptedMessage);

        byte[] iv = new byte[IV_SIZE];

        System.arraycopy(
                data,
                0,
                iv,
                0,
                IV_SIZE
        );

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
                Cipher.getInstance("AES/GCM/NoPadding");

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
