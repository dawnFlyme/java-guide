package com.encrypt;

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

        String beePrivateKey="MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBANuuKSyM33HeUOnXsId6dkgPhYTvUXAp0y5bGf32F9njECOEcqsqL2MezeV18Y1wLAAeDBMtjg7Du98r4hMgs1itjyGykHbSqloUGeF1J8OVKBPTH6dDk3tiFL79TUaSHfSFPi3Em8NLD71Lnh30lTuy5ykUuS4t8QxMBB24YEsPAgMBAAECgYEAssrlke+5sDhrjFbSwwDlobKYTeBlXK99xD27Qtn3AYvvR6j1lt+Hn9mjY/0BMsc32ISb+UPbWaLuli1mG4FC1QhvA25lzavgrCgdqn9SR755olMbC1v+1L/1vTwwyGs/G/3xv6WQM+Mk9bY1xCYxTdiBfzIWwB8eW1bw+CAGmokCQQD14baI5rcwlPMH9go1c7Z6YX+qMuM5wwoKH3NuQIwGB5KLosy7Pshl2MJ03EOruHfE5PABM7tPOpCfr/SxT8n7AkEA5LhsqvXQuv8Azg39l48eaaiGek7cPfIEMwr/XMefamIESK9BdZBKDAFGNFhR2/vXhHE3px2O1RoZX5VbMR+q/QJANfsby+p7BVtuD61giGOjCDMniAIsCJ5dMeO9v9LD6v72mVlggStDa7iu2GETKjwRb1SjrF/jG33MCoLiwZq2yQJBAIUOvTkf1BRVMTSucu7utbSl88XHht0KpGLFbRWelCEhcHiQbDZmgI1HWH4vO0AM3K4R51xzF5rlmgk/LFQBpkkCQBLwSXxLO8qD/gZLiLCWn7KaLInK057fuQo1xA4IHf9WuyP4+x8arp7tQ6PZEWTc97REUynpn+/lXUi8hLJD9Ug=";


        String data = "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,sign=iLmhemv4P5WlL00j6D1Sru2xVBq1VRNVSRo7TvdCoq+ZmrFLcGOC6SjaxUdrH637RS2nY3yBFwVoFEzRGYjR8CS2iG04WLjedABnQZE1oLht7tZGeh3zVoup0gIFnCFtu0zoyBKV4itQOHmEqtHyR/2iV/uePgDgM7D/C7LAlXQ=";
        System.out.println(decipher(data,beePrivateKey));
    }
}
