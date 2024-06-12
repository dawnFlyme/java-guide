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

        String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA4tNrZpz8PyT5i3IsQOUr\n" +
                "JP3nzjrVAOiDZ5E8kQlSWRcnbhCGCp6aBMaHLHYxKAn5txOZ0umVrIlZNBi2I97D\n" +
                "jaKg6spfQ57yBzJOyKZuLXDyZIxYVyU8Txr3HRAU6LQ3fENRqLgqzFXCvZ5+Nm/w\n" +
                "gYLPlM+cfGeYbW9cfXktmTaxgigQk+i5F7Fx8Bgw5HaLcf1unHwTy//aSamrsXdW\n" +
                "c0oMctSBmF0yxgEwlJbNozRCKHEznuer2tOO1UmFYEgz7rhbiuOQOvMurPbaUpO9\n" +
                "bPL+Xa1UVyxB+LHSzpiKSjq0RS3SWUhSqXBaCcqWrQCdoi5yrbZyIL1VtryHLIgw\n" +
                "4wIDAQAB";

        String privateKey = "MIIEogIBAAKCAQEA4tNrZpz8PyT5i3IsQOUrJP3nzjrVAOiDZ5E8kQlSWRcnbhCG\n" +
                "Cp6aBMaHLHYxKAn5txOZ0umVrIlZNBi2I97DjaKg6spfQ57yBzJOyKZuLXDyZIxY\n" +
                "VyU8Txr3HRAU6LQ3fENRqLgqzFXCvZ5+Nm/wgYLPlM+cfGeYbW9cfXktmTaxgigQ\n" +
                "k+i5F7Fx8Bgw5HaLcf1unHwTy//aSamrsXdWc0oMctSBmF0yxgEwlJbNozRCKHEz\n" +
                "nuer2tOO1UmFYEgz7rhbiuOQOvMurPbaUpO9bPL+Xa1UVyxB+LHSzpiKSjq0RS3S\n" +
                "WUhSqXBaCcqWrQCdoi5yrbZyIL1VtryHLIgw4wIDAQABAoIBAFRapNv18Nc41HcY\n" +
                "AD4oG9n3dSAcf/+E+O1otVoI2e+Y7UiA66CCaCvzeuy9jb1irFP5/aBSzx9puttl\n" +
                "f0MqwpXnT6nRlgkLUN39RxBW2K2cjgB3sxjBl8KheBn+U5BRCTt0u6cfyobQNAqZ\n" +
                "qT1sdshrUfB5HyyiyCyWmBJvoNYTrivVF3ukIgZUPnV5RnA9zCHQp4fdMHvfF68P\n" +
                "/I/VBSkHsT+DUo746XNljgtmJFmXUMMllwVoatipqJNNeHH9zfkW3pq5P0z8FuMh\n" +
                "mGH5XiWfij+sAswfiXsFWC0gIKMjoDvbeg/HXUqo4wXJYI8eEYpHdVpOCbx0JRCM\n" +
                "CmUhITUCgYEA6L3a2PaSLEenMG5xg0yH6wLNZK7sWebl1tml7Fmc1AcnO0arNZMg\n" +
                "iAx+e39/Rv1ip5gGRSHavmwLlyfUHFuf6FUriKPeS0OZ/kX2yuG2pgM2yNASNvQ8\n" +
                "PkLdlcjekPyC1qqQRJlCB0G8+rqznrIZWKP3GhNMuZtv9E7whcSGra8CgYEA+X45\n" +
                "TI0ZJjanDnTa7exAvYCBUUzOXxh2r7zXe9lDRzJ08S95dxpxs1mjdqzs4kIPBn1M\n" +
                "IL5Ao7TzXbSBj3I34A3byx5Fc572Hrz3rEqAcAQ/PlOji1ZRtTCPiYf9S07W36xh\n" +
                "UPEb36CAo0a0IDLW1bwcjiCA7EMBKR6jT0tTUQ0CgYBJ+/gymgcTXl+uTJ128IAQ\n" +
                "W96wz85AMd8EMkHFZSMuX2vAMxG/wRpJRTd7yKbMCUYwImpz1XQ0riHtFfMeZJ3r\n" +
                "fA+Pqw/B+yZbpx/xlFi8Yy8qHMJ9h5wS6qyHrcfabPqmhKfBtro/lk0dovXwT4sx\n" +
                "G0Y0msf8BIZNMj7RNwzc7wKBgC/tzbglCwXKTgF69WvrjOxauX0S0jp2iqZsEsFa\n" +
                "FZCh4tFKm30D+X/I4pwz0DYPFq/adjt8ERLh+jawLIuQF6fVQbodkJ4LlaCGENZq\n" +
                "YY4jYrroemyUIpI6R/jVxRUoiiLiDLft+brWLKAxPv1Ihvj8cEflep7oqFpr5lef\n" +
                "UtwpAoGAak+84t0gOeME75FW8y3VdwZzAeeKiBDQ0FPi+5KvHZiMpMQecIZTHnUP\n" +
                "Xa5nTglkHyHbu88H4SJYVsZqWAb1cFpfN0ZHt22wCRw7wibxdP5DhlHr8VWjTaCL\n" +
                "xC4bwJHYUX4UXy8tGI6DOKuDNbV+FfNgGAluXc3utJeVG/TE+DM=";

//        String content = "UGemuhDguquk7rktS4u2p7HYUwq2FKaP4+HXve/5ukqbHUU2HkE1s+kUGBQeqr6Joxh60kDcxW+AKdZFXHUeCV+CTWbrSg8Vy30Oo/u7vq38lomiqlJsogz2zdDLO08ZOLqT9TBQ0EwXOk275WFhDVj73qL4w6VdJiHCzLt0XaaFdrZtHfTi3qPmjhX4zy8xkBzKXHYk+sttAzAnygCeQ1SFa19Lx2KnWIRDJ1BQXGETDQKYhMRO6vu2anHCYCJgQgV7X4z2UnSF5SyRw5W3AC+sNE4gXq7IshPRfFPHUk6gXka/e0JgstzXxdMH0N9XPgJqJCwcy9/3QYI8nLp9nhU9VU5P9ItD8lG9j4/PdEVg6rRknJRUZcTI8Pv9tK7Jcxj5/cjLun+MlrWQJZoigBLlUkMYeASQtU1ekadydvosA0KLgZ8/VUhPC31+qN6lo7w3BIv+xRGLr+nrkJeoOugYidNXrB9V13KSuINQUHeGlTYp9L340xfamJyn1IcL3QBe47Vu/RUeQqIplLIWJYf9eAtcf3rCUtwdKQqxrHjmRxgrTVKRc8PE3Xj9RecmtzRvVGP1sUC5EMNDsYZb8eehvjubFOybzDJ2T0PQ2h1KtYrGit9qhAB1uoFi1AuCZgI7oNjpPm52d0zsHAoKs3rUiAHIYsLbBLHixpOfocLLfTn1Lo7WuqjZLadx5O+wXCq/oe/77nH6s9gejM2DAon+WSEJghh6i3QnHMciKcZ4EyeUKNmn7VcBsqId1OCFEnxIVvaWdEijkRSgLIG/7p5gFeyALvQ1k3WIzDQizKm3Dvwp18bZSRZvBXUi0thwRaa1wb4ahHyQXVIvrGQgO/ADxk6AzVpCFYC3NAjivL1Yu2dTEexGLnT0WjuyiMSDdugRy3X+m3jA7E3Rb3wNdfUmZeNk9vSGlWDIYVWtULazA+W3NMnp+HkKQOKda3AeiY9JYSvCqn5Ho8Zluj02zEJEK26c6aplCDKu1wS+oEOeWGsjdTaSIOo35FaW/TAO1EwvbsjRe9VLjZbuRBsxJwyByK6dtaxUPLtmSx3ZUPDD96B6RCNhOQLevbFgg52HF8oVXjCcENsTefgTqoTlhg/4t0Z0BWdtBU8CSrEU+MX74AA6BfZSwwmtk7gVCu0iqveFdpDf5CzX26tY3st+isPPCfd/KJxMSFSIH1siH1N696uwoWDt2y4IIunaY/fth2Qn+wmS7FFy5N1oavQqnh/wgebKIAJuAn/cwOv62Lmmk/OO57Z12NIZ5foQm30fjOjpu+vwq8moZLHDD70w+FB63MoUMu7VMBZHlLftBRUUbzipWkBAjCXpAhY5k2BW47QFSWXVXX9jSg0yau1jTA==";

        String plainText = "{\"uuid\":\"f0d9c476-75ab-4b34-9c45-86963607a948\"}";

        final String content = encipher(plainText, publicKey);

        System.out.println(content);
        System.out.println(decipher(content,privateKey));




    }

}
