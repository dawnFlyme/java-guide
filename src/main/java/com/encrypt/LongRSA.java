package com.encrypt;

import org.apache.commons.codec.binary.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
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

    public static void main(String[] args) {
        // 易联众公钥
      String ylz_pubKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCD97yv/nB3KGtNJpcVq6YJIgGC3hq22B//LsIS4zhUCQ531MYWMD/z980RE6RNDGJroPbeCshcPG5guxWrKvIYK35GAm4N1gta80QXSEbvIQbU+K1TbatY19TpzBRBUKy0+JkyaG8wIg7tSXq0MeBgbvKsNXaSF94IJ/AadQKUQQIDAQAB";
        // bee公钥
         String bee_pubKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCDMJrDsPIUdhWSiWaa67/j+1lEifwbZOG5jj/21giPlWG4QHm4YIC2KxpbcaaTUotpzjcvM350XIylO74LQ6Bfsb/RobJl5DuB2qqt/Z3I5pPZtk86Cbou5m5CYqRH+KBJem9IhGb2gOCZvZm+KwbFQOcrprtV2RA27fi9rJ+tJQIDAQAB";
        // bee私钥
      String bee_priKey = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAIMwmsOw8hR2FZKJZprrv+P7WUSJ/Btk4bmOP/bWCI+VYbhAebhggLYrGltxppNSi2nONy8zfnRcjKU7vgtDoF+xv9GhsmXkO4Haqq39ncjmk9m2TzoJui7mbkJipEf4oEl6b0iEZvaA4Jm9mb4rBsVA5yumu1XZEDbt+L2sn60lAgMBAAECgYBijRC2ESbJ2Cs8eZtqpc7xJNBafI22xoILMqE6fG7R7hYKo+TMbTJDpv2V1DqeUVQJl7A89SH5p8zAE7EgJR1DqNhmvOOAq8O2DQhRYwNiRheML+sMQ4Yy2iEP0EpewrfBLgdoTeOoh62lGLuY0CCDhiF2ykJJhewRVGsESP87wQJBAO8CGIylwpDfpGWq0/aXTJbVLk6QmvQsAQZMXFTilcluROEogCvn/vDy9VHfTCOVF9WLsaEkW1Cs1/5GceGipw8CQQCMhDxCAZXZ80adhnlgME6A3RuvAfLJ6mmcI61jkF1WblDxwSJBTgNmi/wUCLoEe87/LJGsGtPi4OD43gNOgYiLAkBx0gOy5zWTHI4DxKiQpFja88bLr127rkEGqNLHseg3NwYiW9E+F4t3X5yoUrjFsTjaf14mKVQ7RTTPaOjO1VDNAkAAyf1MoZWl06fh2o9z6tGGB7fQE8K5P4e4SLsAhB8CDTyHHv6CP13lhYO02ReyTr+qzyVCQiROcdTRkO2T00ZhAkEAt2oNAUvmu4DnWcNaXZnYdTXAPMnLVJ0wpdCQw6e3ZRvYBHG1PBPcmffi4SNfpMdfMCkqlZZQrvyC3vpHGyme+w==";


    }

}
