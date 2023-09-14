package com.baseLearning;

import com.encrypt.AesUtils;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class Day2 {


    public static void main(String[] args) {
        try {
            // 生成256位密钥
            SecretKey secretKey = generateAESKey();


            String plaintext = "Hello, AES-256!";
            System.out.println("明文: " + plaintext);

            // 加密
            String ciphertext = encryptAES(plaintext, secretKey);
            System.out.println("密文: " + ciphertext);

            // 解密
            String decryptedText = decryptAES(ciphertext, secretKey);
            System.out.println("解密后的明文: " + decryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 生成256位AES密钥
    public static SecretKey generateAESKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256, new SecureRandom());
        return keyGenerator.generateKey();
    }

    // 使用AES算法加密字符串
    public static String encryptAES(String plaintext, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // 使用AES算法解密字符串
    public static String decryptAES(String ciphertext, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] encryptedBytes = Base64.getDecoder().decode(ciphertext);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }
}

