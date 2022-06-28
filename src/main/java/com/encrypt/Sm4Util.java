package com.encrypt;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import org.intellij.lang.annotations.Language;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Arrays;


public class Sm4Util {
    private static final String SM4 = "SM4";
    private static final String ALGORITHM_NAME_ECB_PADDING = "SM4/ECB/PKCs7Padding";
    private static final String PROVIDER_STR = "BC";

    private Sm4Util(){}

    public static String generateKey() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(SM4, PROVIDER_STR);
            keyGenerator.init(128, new SecureRandom());
            return ByteUtils.toHexString(keyGenerator.generateKey().getEncoded()).toUpperCase();
        } catch (NoSuchAlgorithmException | NoSuchProviderException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    public static String encryptECB(String hexKey, String paramStr) {
        byte[] keyData = ByteUtils.fromHexString(hexKey);
        byte[] srcData = paramStr.getBytes(StandardCharsets.UTF_8);
        byte[] cipherArray = encryptECBPadding(keyData, srcData);
        return ByteUtils.toHexString(cipherArray);

    }

    private static byte[] encryptECBPadding(byte[] key, byte[] src) {
        Cipher cipher = generateECBCipher(ALGORITHM_NAME_ECB_PADDING, 1, key);
        try {
            return cipher.doFinal(src);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }

    }

    public static String decryptECB(String hexKey, String cipherStr) {
        byte[] keyData = ByteUtils.fromHexString(hexKey);
        byte[] cipherData = ByteUtils.fromHexString(cipherStr);
        byte[] srcData = decryptECBPadding(keyData, cipherData);
        return new String(srcData, StandardCharsets.UTF_8);
    }

    private static byte[] decryptECBPadding(byte[] key, byte[] src) {
        Cipher cipher = generateECBCipher(ALGORITHM_NAME_ECB_PADDING, 2, key);
        byte[] bytes;
        try {
            bytes = cipher.doFinal(src);
            return bytes;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }

    }

    private static Cipher generateECBCipher(String algorithmName, int mode, byte[] key) {
        Cipher cipher;
        SecretKeySpec keySpec = new SecretKeySpec(key, SM4);
        try {
            cipher = Cipher.getInstance(algorithmName, PROVIDER_STR);
            cipher.init(mode, keySpec);
            return cipher;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    public static void main(String[] args) {

        String key = "E259FBF83B2BF95CC5F0015DA2CB75BB";

        @Language("JSON") String cipher = "{\n" +
                "  \"birthday\": \"1970/01/03\",\n" +
                "  \"insureProvince\": \"44\",\n" +
                "  \"phoneMd5\": \"c9dded79ff331f5c11dbb556cf3c3ee8\",\n" +
                "  \"idAes\": \"zFzmyijileJXAlFuEGjBOb/v5V/DjIU+c5QGh/C8KDg\",\n" +
                "  \"nameAes\": \"sysjI9GfJWzcz7opnZoUAw\",\n" +
                "  \"effectiveTime\": \"2022/06/16\",\n" +
                "  \"authorAgreementUrl\": \"https://hq-prd-e-zine.oss-cn-szfinance-internal.aliyuncs.com/agent/prd/front-2812914c-d119-4afc-8d5e-879347d501af.jpeg\",\n" +
                "  \"occupationGrade\": \"2\",\n" +
                "  \"sex\": \"0\",\n" +
                "  \"channel\": \"1\",\n" +
                "  \"socialIdentity\": \"0\",\n" +
                "  \"nameMd5\": \"a89c0972366f99faa414ebd648501cdf\",\n" +
                "  \"securityYearsLimit\": \"9\",\n" +
                "  \"phoneAes\": \"037xUjEEz/A/KKlgD7D/Ng\",\n" +
                "  \"payYearsLimit\": \"3\",\n" +
                "  \"idMd5\": \"f9df4ab67fb4af8c1464d8415e247858\",\n" +
                "  \"channelName\": \"新A端(公司直销(合伙人))\",\n" +
                "  \"insureCity\": \"4401\",\n" +
                "  \"timestamp\": \"1655263377570\",\n" +
                "  \"authorContent\": \"阿是大师大师的\",\n" +
                "  \"digest\": \"609AC682A4C0DF75B1901E113CFA7E3" +
                "1" +
                "\"\n" +
                "}";

        try {

            String enStr = Sm4Util.encryptECB(key, cipher);
            System.out.println(enStr);

            String json = Sm4Util.decryptECB(key, enStr);
            System.out.println(json);


            System.out.println(decryptECB(key,"b66ccfaf35fb2c10958d5e617e70682d28f9c30a2168d9fc72f707a14996becadd508400c00a7fa65a73063dba804a037d9c6dfc4b08e35ef4585ae207f8e282f265b8235114469145511c436eea5197f42ad2624ca6a291b932dd6317137757e6484affd62b4c51799d01c9130d7582155d01c5c93e6d9296da334272dbb29cfcf2a3118838288321cb9ace7b14ef0a4ec6711d9fe1c22cc83364a23adeefcf"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}