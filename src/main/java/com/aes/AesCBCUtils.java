package com.aes;

import org.apache.commons.codec.binary.Base64;
import org.bouncycastle.util.encoders.UrlBase64Encoder;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


public class AesCBCUtils {

    /**
     * 参数分别代表 算法名称/加密模式/数据填充方式
     */

    private static final String ALGORITHM_CBC = "AES/CBC/PKCS5Padding";


    /**
     * @param content    加密内容
     * @param encryptKey 加密Key
     * @param strIv      加密IV
     * @return 加密后字符串
     * @throws Exception 错误
     */
    public static String encryptCbc(String content, String encryptKey, String strIv) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(encryptKey.getBytes(StandardCharsets.UTF_8), "AES");
        Cipher cipher = Cipher.getInstance(ALGORITHM_CBC);
        IvParameterSpec iv = new IvParameterSpec(strIv.getBytes(StandardCharsets.UTF_8));
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, iv);
        byte[] encrypted = cipher.doFinal(content.getBytes());
        return Base64.encodeBase64String(encrypted);
    }

    /**
     * @param content    解密内容
     * @param encryptKey 加密Key
     * @param strIv      加密IV
     * @return 解密后字符串
     * @throws Exception 错误
     */
    public static String decryptCbc(String content, String encryptKey, String strIv) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(encryptKey.getBytes(StandardCharsets.UTF_8), "AES");
        Cipher cipher = Cipher.getInstance(ALGORITHM_CBC);
        IvParameterSpec iv = new IvParameterSpec(strIv.getBytes(StandardCharsets.UTF_8));
        cipher.init(Cipher.DECRYPT_MODE, keySpec, iv);
        byte[] encryptBytes = Base64.decodeBase64(content);
        byte[] original = cipher.doFinal(encryptBytes);
        return new String(original, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        String aesKey =  "UePjBg1PQJ944nSsk3NOY1s882VDe63V";
        String  iv =  "111111111132edsw";

        try {
            System.out.println(encryptCbc("张aaa",aesKey,iv));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
