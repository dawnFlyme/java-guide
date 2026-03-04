package com.encrypt;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/**
 * AES 加解密工具类（保留原加密逻辑：ECB模式 + SHA1PRNG密钥生成 + commons-codec Base64）
 * 优化点：规范命名、空值校验、统一异常处理、完善注释、日志记录、禁止实例化
 *
 * @author xxx
 * @date 2025-12-30
 */
public class YinshuAesUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(YinshuAesUtils.class);

    // 常量抽取（便于维护，与原逻辑一致）
    private static final String AES_ALGORITHM = "AES";
    private static final String SECURE_RANDOM_ALGORITHM = "SHA1PRNG";
    private static final String CHARSET_UTF8 = "utf-8";
    private static final int AES_KEY_SIZE = 128;

    // 私有化构造器，禁止实例化
    private YinshuAesUtils() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    /**
     * AES加密（完全保留原逻辑）
     * @param encodeRules 加密密钥（原逻辑：作为SHA1PRNG的种子生成密钥）
     * @param content     待加密内容（UTF-8编码）
     * @return 加密后的Base64字符串，返回null表示加密失败（与原逻辑一致）
     */
    public static String aesEncode(String encodeRules, String content) {
        // 空值校验（新增，避免NPE）
        if (encodeRules == null || encodeRules.isEmpty()) {
            LOGGER.error("AES加密失败：加密密钥不能为空");
            return null;
        }
        if (content == null) {
            LOGGER.error("AES加密失败：待加密内容不能为空");
            return null;
        }

        try {
            // 1. 构造密钥生成器（原逻辑）
            KeyGenerator keygen = KeyGenerator.getInstance(AES_ALGORITHM);
            SecureRandom secureRandom = SecureRandom.getInstance(SECURE_RANDOM_ALGORITHM);
            secureRandom.setSeed(encodeRules.getBytes());
            keygen.init(AES_KEY_SIZE, secureRandom);

            // 2. 生成AES密钥（原逻辑）
            SecretKey originalKey = keygen.generateKey();
            byte[] raw = originalKey.getEncoded();
            SecretKey key = new SecretKeySpec(raw, AES_ALGORITHM);

            // 3. 初始化加密器（原逻辑，默认ECB/PKCS5Padding）
            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key);

            // 4. 加密并转Base64（原逻辑）
            byte[] byteEncode = content.getBytes(CHARSET_UTF8);
            byte[] byteAES = cipher.doFinal(byteEncode);
            return Base64.encodeBase64String(byteAES);

        } catch (NoSuchAlgorithmException e) {
            LOGGER.error("AES加密失败：算法不存在", e);
        } catch (InvalidKeyException e) {
            LOGGER.error("AES加密失败：密钥无效", e);
        } catch (UnsupportedEncodingException e) {
            LOGGER.error("AES加密失败：UTF-8编码不支持", e);
        } catch (Exception e) { // 捕获NoSuchPadding/IllegalBlockSize/BadPadding异常
            LOGGER.error("AES加密失败：未知异常", e);
        }
        return null;
    }

    /**
     * AES解密（完全保留原逻辑）
     * @param encodeRules 解密密钥（需与加密密钥一致）
     * @param content     加密后的Base64字符串
     * @return 解密后的原始内容，返回null表示解密失败（与原逻辑一致）
     */
    public static String aesDecode(String encodeRules, String content) {
        // 空值校验（新增，避免NPE）
        if (encodeRules == null || encodeRules.isEmpty()) {
            LOGGER.error("AES解密失败：解密密钥不能为空");
            return null;
        }
        if (content == null || content.isEmpty()) {
            LOGGER.error("AES解密失败：待解密内容不能为空");
            return null;
        }

        try {
            // 1. 构造密钥生成器（与加密逻辑完全一致）
            KeyGenerator keygen = KeyGenerator.getInstance(AES_ALGORITHM);
            SecureRandom secureRandom = SecureRandom.getInstance(SECURE_RANDOM_ALGORITHM);
            secureRandom.setSeed(encodeRules.getBytes());
            keygen.init(AES_KEY_SIZE, secureRandom);

            // 2. 生成AES密钥（与加密逻辑完全一致）
            SecretKey originalKey = keygen.generateKey();
            byte[] raw = originalKey.getEncoded();
            SecretKey key = new SecretKeySpec(raw, AES_ALGORITHM);

            // 3. 初始化解密器（原逻辑，默认ECB/PKCS5Padding）
            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, key);

            // 4. 解密（原逻辑）
            byte[] byteContent = Base64.decodeBase64(content);
            byte[] byteDecode = cipher.doFinal(byteContent);
            return new String(byteDecode, CHARSET_UTF8);

        } catch (NoSuchAlgorithmException e) {
            LOGGER.error("AES解密失败：算法不存在", e);
        } catch (InvalidKeyException e) {
            LOGGER.error("AES解密失败：密钥无效", e);
        } catch (UnsupportedEncodingException e) {
            LOGGER.error("AES解密失败：UTF-8编码不支持", e);
        } catch (Exception e) { // 捕获NoSuchPadding/IllegalBlockSize/BadPadding/IOException异常
            LOGGER.error("AES解密失败：未知异常", e);
        }
        return null;
    }


    /**
     * 测试方法（与原main方法逻辑一致，验证加密结果兼容性）
     */
    public static void main(String[] args) {
        String aesKey = "Ep8UAe7AgEpul8Cn";
        String content = "123456";

        // 加密（结果与原代码完全一致）
        String encodeResult = aesEncode(aesKey, content);
        System.out.println("加密结果：" + encodeResult);

        // 解密（验证正确性）
        String decodeResult = aesDecode(aesKey, "poZc5uguwDaB1ayVQl9d0buXrH+uItL00KqOv0gaNKIt1Rj/McAXdJyZ53F83KYr");
        System.out.println("解密结果：" + decodeResult);

        // MD5测试
        System.out.println("加密结果：" + YinshuAesUtilsDemo.AESEncode(aesKey, content));
    }
}