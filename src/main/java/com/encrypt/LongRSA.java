package com.encrypt;

import cn.hutool.crypto.SecureUtil;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

//import com.sun.org.apache.xml.internal.security.exceptions.Base64DecodingException;
//import com.sun.org.apache.xml.internal.security.utils.Base64;


import org.apache.commons.codec.binary.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

//import com.sun.org.apache.xml.internal.security.exceptions.Base64DecodingException;
//import com.sun.org.apache.xml.internal.security.utils.Base64;

public class LongRSA {
    /**
     * 使用公私钥加密（分段加密）
     *
     * @param content         待加密内容
     * @param publicKeyBase64 公钥 base64 编码
     * @return 经过 base64 编码后的字符串
     */
    public static String encipher(String content, String publicKeyBase64) {
        try {
            PublicKey publicKey = getPublicKey(publicKeyBase64);
            return encipher(content, publicKey);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 分段加密
     *
     * @param ciphertext 密文
     * @param key        加密秘钥
     * @return
     */
    private static String encipher(String ciphertext, Key key) {
        try {
            // 用公钥加密
            byte[] srcBytes = ciphertext.getBytes("UTF-8");

            // Cipher负责完成加密或解密工作，基于RSA
            Cipher cipher = Cipher.getInstance("RSA");
            // 根据公钥，对Cipher对象进行初始化
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] resultBytes = null;

            resultBytes = cipherDoFinal(cipher, srcBytes, 117); // 分段加密
            String base64Str = Base64.encodeBase64String(resultBytes);
            return base64Str;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 分段大小
     *
     * @param cipher
     * @param srcBytes
     * @param segmentSize
     * @return
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     * @throws IOException
     */
    private static byte[] cipherDoFinal(Cipher cipher, byte[] srcBytes, int segmentSize)
            throws IllegalBlockSizeException, BadPaddingException, IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int inputLen = srcBytes.length;
        int offSet = 0;
        byte[] cache;
        int i = 0;
        // 对数据分段解密
        while (inputLen - offSet > 0) {
            if (inputLen - offSet > segmentSize) {
                cache = cipher.doFinal(srcBytes, offSet, segmentSize);
            } else {
                cache = cipher.doFinal(srcBytes, offSet, inputLen - offSet);
            }
            out.write(cache, 0, cache.length);
            i++;
            offSet = i * segmentSize;
        }
        byte[] data = out.toByteArray();
        out.close();
        return data;
    }

    /**
     * 获取公钥对象
     *
     * @param publicKeyBase64
     * @return
     * @throws InvalidKeySpecException
     * @throws NoSuchAlgorithmException
     */
    private static PublicKey getPublicKey(String publicKeyBase64)
            throws InvalidKeySpecException, NoSuchAlgorithmException {

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        X509EncodedKeySpec publicpkcs8KeySpec =
                new X509EncodedKeySpec(Base64.decodeBase64(publicKeyBase64));
        PublicKey publicKey = keyFactory.generatePublic(publicpkcs8KeySpec);
        return publicKey;
    }

    /**
     * 使用私钥解密（分段解密）
     *
     * @param contentBase64    待加密内容,base64 编码
     * @param privateKeyBase64 私钥 base64 编码
     * @return
     */
    public static String decipher(String contentBase64, String privateKeyBase64) {
        try {
            PrivateKey privateKey = getPrivateKey(privateKeyBase64);
            return decipher(contentBase64, privateKey);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 获取私钥对象
     *
     * @param privateKeyBase64
     * @return
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeySpecException
     */
    private static PrivateKey getPrivateKey(String privateKeyBase64)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privatekcs8KeySpec =
                new PKCS8EncodedKeySpec(Base64.decodeBase64(privateKeyBase64));
        PrivateKey privateKey = keyFactory.generatePrivate(privatekcs8KeySpec);
        return privateKey;
    }

    /**
     * 分段解密
     *
     * @param contentBase64 密文
     * @param key           解密秘钥
     * @return
     */
    private static String decipher(String contentBase64, Key key) {
        try {
            // 用私钥解密
            byte[] srcBytes = Base64.decodeBase64(contentBase64);
            // Cipher负责完成加密或解密工作，基于RSA
            Cipher deCipher = Cipher.getInstance("RSA");
            // 根据公钥，对Cipher对象进行初始化
            deCipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decBytes = null;// deCipher.doFinal(srcBytes);
            decBytes = cipherDoFinal(deCipher, srcBytes, 128); // 分段加密

            String decrytStr = new String(decBytes, "utf8");
            return decrytStr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 使用私钥对字符进行签名
     *
     * @param plain  内容体
     * @param prikey 私钥
     * @return String
     * @throws Exception
     */
    public static String sign(String plain, String prikey) throws Exception {
        if (plain == null || "".equals(plain) || prikey == null || "".equals(prikey)) {
            return null;
        }
        PrivateKey privatekey = getPrivateKey(prikey);
        Signature signature = Signature.getInstance("SHA1WithRSA");
        signature.initSign(privatekey);
        signature.update(plain.getBytes(StandardCharsets.UTF_8));
        byte[] signed = signature.sign();

        return new String(Base64.encodeBase64(signed), StandardCharsets.UTF_8);
    }


    /**
     * 将内容体、签名信息、及对方公钥进行验签
     *
     * @param plain  内容体
     * @param sign   签名信息
     * @param pubKey 对方公钥
     * @return boolean
     * @throws Exception
     */
    public static boolean verify(String plain, String sign, String pubKey) throws Exception {
        if (plain == null || "".equals(plain) || sign == null || "".equals(sign) || pubKey == null || "".equals(pubKey)) {
            return false;
        }

        PublicKey publicKey = getPublicKey(pubKey);
        Signature signature = Signature.getInstance("SHA1WithRSA");
        signature.initVerify(publicKey);
        signature.update(plain.getBytes(StandardCharsets.UTF_8));

        return signature.verify(Base64.decodeBase64(sign.getBytes()));
    }



    //HmacSHA1签名方法
    public static String hmacSHA1Sign(String encryptText, String secretKey) throws Exception {
        byte[] keyBytes = Base64.decodeBase64(secretKey);
        SecretKey signingKey = new SecretKeySpec(keyBytes,"HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(signingKey);
        byte[] text = encryptText.getBytes(StandardCharsets.UTF_8);
        byte[] digest = mac.doFinal(text);
        return DatatypeConverter.printBase64Binary(digest);
    }


    public static void main(String[] args) {
        try {
            String plain = "{\"appId\":\"10000000000000000000000000000001\",\"apiName\":\"api_name\",\"apiNo\":\"api_no\",\"serialNo\":\"serial_no\",\"timestamp\":\"2017-09-01 10:10:10\",\"version\":\"1.0\"}";

            KeyPair rsa = SecureUtil.generateKeyPair("RSA");


            String beePublicKey = Base64.encodeBase64String(rsa.getPublic().getEncoded());
            String beePrivateKey = Base64.encodeBase64String(rsa.getPrivate().getEncoded());


            beePublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDEmS/r2mtz7kIyHP47Ym7bMFx2lEMs66vVaemlhhSramEu2aqY+9i/2bnOzjF80f95Rhk2z74r2clfY3kLA1HRiCPe9CpFDTvfzIL9M1KRuJJQLj8h6YmpBNQu/fsAPejb1CMA7yq0rwu6hzIiMzqO/2c7kJhcVdvc8Ve9i1Mr9QIDAQAB";
            beePrivateKey = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBAMSZL+vaa3PuQjIc/jtibtswXHaUQyzrq9Vp6aWGFKtqYS7Zqpj72L/Zuc7OMXzR/3lGGTbPvivZyV9jeQsDUdGII970KkUNO9/Mgv0zUpG4klAuPyHpiakE1C79+wA96NvUIwDvKrSvC7qHMiIzOo7/ZzuQmFxV29zxV72LUyv1AgMBAAECgYEAwQmhMjaPV4/U05wATZMDQpmj0JMXup3VZYHPd0XGOeIEdponlnuDgi1o8pUnpmYUMaIQ0+77zdbUkaL8kUG7LQeYZeTllb7VRJCgvEpY/cbiYQ+x5vO8d0ljncpqbf+ZgmUUnq8vA7zKfYwyE+8kTyNEz9Zml5TZkU6dAsLT0ukCQQDkwswykaISuB5Ew1jA3jq6yyMB+y2QQEFU5xDDeNYa9MtGN/kuUnpCCPNwHCNyoqXQR0S+Lr0TLhIE/k7/KNEjAkEA3AH+ycsiR90V+xi6PlmrToUVBlEu/VHsH5+wVVpPFBGZY0BZQJxyjTnLo3jAI0rsO6wlJdGY+iCGTD1bGj38BwJBAIX+5IUqcPjuCCzXEAHJKjWID3V1n3bDbIFC57rX6PHZOchjuP29KgfMHmwoz0qyotWhKU8NKYs2jS+HltY3HmkCQHJDIwXA11QFceYQKKI7Reoo2guG3GW6R20BLb6WgZ2FqmlOwUv6NNA+JRIIo5lwzxIKzNxAaDf37mfoMcmGSb8CQFcPXjh6glNNavuQP/hgKV+foNXooKQquQsEo5P634jm+gXfbeBDZdgjmFdCMRFW1UtNYGsXJLSDUSPtEkcc/rg=";

            String encipher = LongRSA.encipher(plain, beePublicKey);
            System.out.println(encipher);

            System.out.println(LongRSA.decipher(encipher, beePrivateKey));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
