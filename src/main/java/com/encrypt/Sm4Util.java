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

        //prod
//        String key = "DC29886F96FFA3DF2786F18166958EF5";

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


            System.out.println(decryptECB(key,"625efd0889c54a8a7257e0a6b83fe5b25b0f5672951bfce3da24d4d5deb1086db0692816e13cc158e6bd17afc584ecb48c648e223f2ab1ac00f096c7c60763956a3bc4d9a2181cc3d29e5bad4ba89ae80ba9e6535ec1acfd5be5bbe800d23a7c777901faacc6cf4176cda4e0b7c2a03d106dc63f09f0b7223fedd8c30f5701653c0510b99b34e4997ef64b9fa6056d465bb10d50d1e6cacd041fb82640b390440f6f5cce5012510b01978dad9193dee822ad09159c5cb3d681c92bacf0ff54b7d1ed4a10c1665885ee3b7c67a59b35e8e1e41cd32b60eda8eae130470cb990ff8b41179bc8bc5ef4074ed5acc7e7d29541e32b3d8d6e40b89b429796ccfecb22063dde9d4982e8d7a064b96208dd52ce308a8106f6accaac5af2ee11559fe879008c10cb448e7dfc8bb43053e759a1bb068bb95ef7cdbddbcac2ba1f2fd2bcbe3b388b947f23d9df1de20118f09b8d3fa1933765e838bf3b9904fb00b21b6b6197622eb219f80ac261861ef2837782cb71eaef552e302b396ef903538ac55b9ed0b17db69600b9d39646dd4cba7057cb8c0e7af23e1b5dce0be7942f443ccd5e42959dd5aeec24e0c92fd29668ffef8bdb7114988b89abb88472400839d89d4ca3407831f5e84195dc1550a935a59e65f38497ddf09ea79aa774fa6963cf742040900eabc8de9e1bd2144355f1a963db534c71a6aaa93ae15c26ec65cddd8c82e6d7e7a8660207a9132901e08d34c80c694437e2d633a135da8369f1aeb9bcf962c686f3c2226991a1ffafdf096c0a02ffd3efc2c374e4dbb031665b02c318af8567b5c51ca6eb19646777c7cb1438f0cfc45945631fb49e6adc485eb27eba15e35dc06b72f1dbbbd01cc2c74e836e96a118629443b4919c45fa7c4af311749f59c686d2206acfe095a5fe6a546446c0cd0f2f7e18b422ff2d7ed8a2d66abd6480ff93e20531f2fc8773a0154492afd0f9dd94f9f4ccff622d85c993fd875db5ab60b3820d7ffe1c988ab14b0578e0ac11b94c40dfeb3aacb9b4673be66a0a56b91ecf81e6b3652ede93861f9563843238d67e0e6ea88c83679bc6b90532acb8bbb4bf624cfac26cb213de02a0fb2e2bcc97f80257778c9c2824d4485ea6f6f5e254baa7acedef6205fe50ba8a481724eaf4a63d291830844bf3ba482c08b4834a4d4a31c28c0697a3676e759d154c14d06f33b05934efab74d5adb6e0efee37fa3a65641e32f8d98423f3d92f3d0f7301c3206040b1c2411d64d50a40c059a19c6bcc8ee3b60482dcde17fd8a0dd955baa8f219004bcf32a0e6f4375ff81a076de751f82f24bf439e2224c09db8836210cbf464320be627cfbb1fde1f9171305321d87479b5a6295e0f94fb7a704cee3561b3e218bb3615f37d48af9a26e4f13bc655cc9f9f7add7404cdc4c6f66069"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}