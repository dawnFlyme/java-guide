/*
 * Copyright (c) 2016. 上海趣医网络科技有限公司 版权所有
 * Shanghai QuYi Network Technology Co., Ltd. All Rights Reserved.
 *
 * This is NOT a freeware,use is subject to license terms.
 *
 */

package com.util;

import cn.hutool.core.io.FileUtil;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * @task: BXSALE-986
 * @discrption: Cipher support text message encryption and decryption
 * @author: Aere
 * @date: 2016/11/7 15:12
 * @version: 1.0.0
 * @extra: ##########         How to generate RSA key pair         ##########
 * 1. Generate original private key of 2^n bit length
 * openssl genrsa -out private.pem 2048
 * 2. Export public key of X509 Encoded format
 * openssl rsa -in private.pem -out public_key.pem -pubout
 * 3. Export private key of pkcs8 Encoded format
 * openssl pkcs8 -topk8 -in private.pem -out pkcs8_private_key.pem -nocrypt
 * <p>
 * ##########                 How to use it                ##########
 * Check the demo in main function
 */
public abstract class QyCipherUtil {
    public static final String AES = "AES";
    public static final String DES = "DES";
    public static final String RSA = "RSA";
    private static final int RSA_LIMIT = 200;

    protected Key key;
    protected String charset;

    private QyCipherUtil() {
    }

    public static QyCipherUtil build(String type, String password, String charset) {
        if (AES.equalsIgnoreCase(type)) {
            return CipherAES.buildAES(password, charset);
        } else if (DES.equalsIgnoreCase(type)) {
            return CipherDES.buildDES(password, charset);
        } else if (RSA.equalsIgnoreCase(type)) {
            return CipherRSA.buildRSA(password, charset);
        }
        return CipherAES.buildAES(password, charset);
    }

    public abstract String encryptString(String str);

    public abstract String decryptString(String str);

    private static class CipherAES extends QyCipherUtil {

        private static QyCipherUtil buildAES(String password, String charset) {
            CipherAES cipherAES = new CipherAES();
            try {
                KeyGenerator kGen = KeyGenerator.getInstance(AES);
                SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
                secureRandom.setSeed(password.getBytes());
                kGen.init(128, secureRandom);
                SecretKey secretKey = kGen.generateKey();
                byte[] enCodeFormat = secretKey.getEncoded();
                cipherAES.key = new SecretKeySpec(enCodeFormat, AES);
                cipherAES.charset = charset;
            } catch (Exception e) {
                e.printStackTrace();
            }
            return cipherAES;
        }

        @Override
        public String encryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(AES);
                cipher.init(Cipher.ENCRYPT_MODE, key);
                byte[] byteContent = str.getBytes(charset);
                byte[] bytes = cipher.doFinal(byteContent);
                return new String(Base64.getUrlEncoder().encode(bytes), charset).trim();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        @Override
        public String decryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(AES);
                cipher.init(Cipher.DECRYPT_MODE, key);
                byte[] data = str.getBytes(charset);
                byte[] result = cipher.doFinal(Base64.getUrlDecoder().decode(data));
                return new String(result, charset).trim();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    private static class CipherDES extends QyCipherUtil {

        private SecureRandom sr;

        private static QyCipherUtil buildDES(String password, String charset) {
            CipherDES cipherDES = new CipherDES();
            try {
                DESKeySpec dks = new DESKeySpec(password.getBytes(charset));
                SecretKeyFactory keyFactory = SecretKeyFactory.getInstance(DES);
                cipherDES.sr = new SecureRandom();
                cipherDES.key = keyFactory.generateSecret(dks);
                cipherDES.charset = charset;
            } catch (Exception e) {
                e.printStackTrace();
            }
            return cipherDES;
        }

        @Override
        public String encryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(DES);
                cipher.init(Cipher.ENCRYPT_MODE, key, sr);
                byte[] bytes = cipher.doFinal(str.getBytes(charset));
                return new String(Base64.getUrlEncoder().encode(bytes), charset).trim();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        @Override
        public String decryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(DES);
                cipher.init(Cipher.DECRYPT_MODE, key, sr);
                byte[] result =
                        cipher.doFinal(Base64.getUrlDecoder().decode(str.getBytes(charset)));
                return new String(result, charset).trim();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    private static class CipherRSA extends QyCipherUtil {

        KeyFactory keyFactory;

        private static QyCipherUtil buildRSA(String password, String charset) {
            CipherRSA cipherRSA = new CipherRSA();
            try {
                byte[] bytes = Base64.getDecoder().decode(password.getBytes(charset));
                cipherRSA.keyFactory = KeyFactory.getInstance(RSA);
                Key key = cipherRSA.loadPublicKey(bytes);
                if (key == null) {
                    key = cipherRSA.loadPrivateKey(bytes);
                    if (key == null) {
                        return null;
                    }
                }
                cipherRSA.key = key;
                cipherRSA.charset = charset;
            } catch (Exception e) {
                e.printStackTrace();
            }
            return cipherRSA;
        }

        private Key loadPublicKey(byte[] bytes) {
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(bytes);
            try {
                return keyFactory.generatePublic(keySpec);
            } catch (InvalidKeySpecException e) {
                e.printStackTrace();
                return null;
            }
        }

        private Key loadPrivateKey(byte[] bytes) {
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(bytes);
            try {
                return keyFactory.generatePrivate(keySpec);
            } catch (InvalidKeySpecException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        public String encryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(RSA);
                cipher.init(Cipher.ENCRYPT_MODE, key);
                if (str.length() > RSA_LIMIT) {
                    KeyGenerator keyGen = KeyGenerator.getInstance(QyCipherUtil.AES);
                    keyGen.init(256);
                    byte[] aesKey = keyGen.generateKey().getEncoded();
                    byte[] bytes = cipher.doFinal(aesKey);
                    String key = new String(Base64.getUrlEncoder().encode(bytes), charset);
                    QyCipherUtil cipherAES = CipherAES.buildAES(
                            new String(Base64.getUrlEncoder().encode(aesKey), charset), charset);
                    String data = cipherAES.encryptString(str);
                    return key + "." + data;
                } else {
                    byte[] bytes = cipher.doFinal(str.getBytes(charset));
                    return new String(Base64.getUrlEncoder().encode(bytes), charset).trim();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        @Override
        public String decryptString(String str) {
            try {
                Cipher cipher = Cipher.getInstance(RSA);
                cipher.init(Cipher.DECRYPT_MODE, key);
                int index;
                if ((index = str.indexOf('.')) != -1) {
                    byte[] aesKey = cipher.doFinal(Base64.getUrlDecoder()
                            .decode(str.substring(0, index).getBytes(charset)));
                    String aesKeyStr = new String(Base64.getUrlEncoder().encode(aesKey), charset);
                    QyCipherUtil cipherAES = CipherAES.buildAES(aesKeyStr, charset);
                    return cipherAES.decryptString(str.substring(index + 1));
                } else {
                    byte[] result =
                            cipher.doFinal(Base64.getUrlDecoder().decode(str.getBytes(charset)));
                    return new String(result, charset).trim();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    public static void main(String[] args) {


        QyCipherUtil qyCipherUtil = QyCipherUtil.build(QyCipherUtil.AES, "rh6n8jaUURIQ1BjQnLbdnaZtr54SCQ7R", StandardCharsets.UTF_8.name());
        String decryptString = qyCipherUtil.decryptString(FileUtil.readUtf8String("E:\\ALearn\\java-guide\\src\\main\\java\\com\\util\\1.txt"));
        System.out.println(decryptString);
        final QuyiKuaiPeiResult quyiKuaiPeiResult = JacksonUtil.parseObject(decryptString, QuyiKuaiPeiResult.class);
        System.out.println(quyiKuaiPeiResult.getPackageX().getHead());
    }

}
