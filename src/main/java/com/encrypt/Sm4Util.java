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

//
//            String enStr = Sm4Util.encryptECB(key, cipher);
//            System.out.println(enStr);
//
//            String json = Sm4Util.decryptECB(key, enStr);
//            System.out.println(json);
//

            System.out.println(decryptECB(key,"24db049bf36c5e6aa59f08ff3a8844493ce66b669c7f427b54ed9e339a8018636f34f1fbcc7f247bca6ac1e7a\n" +
                    "89b67b159882673fdd2434f82f6a5a840b04a54c58508a52d5d8df70bb0448df9417a511c4865f24a3a2eff07f5989c0a8f39021834c900b1a3fee96\n" +
                    "3a7a76dad9c27fec888d8a459b918b20e5bf3c02537fb7d8b617894952cb695dea98f7e2c62aa5d14d18d68bbd31edd46c6259a46a8795408a7918ab\n" +
                    "bd8e4e928325ce675d35c6332632bddb2dc40c99db735ceae646f330b1fe2168ab2dcc2de7b96ae07f1bfc1c671683a26bc684f4a18d929d541553fb\n" +
                    "870d60000e2003bacafe74f3ce15cafd4d7b408f182f7b73cb87dc5bfa7415225312c76e92d3c1ede9d5900256b7074170cf9e7778ce3f21a0c70a92\n" +
                    "9d048e6ffec36238f12ee8d428f132b853698169f971c53de83ef5018e6125ca5abe4c726a33c399cdaf51f68bba01bb728666b0d9810f124925d4b6\n" +
                    "bde3a133a8221d458f3946a923b7137d7265e54ee25abca1eaa060ede5f6b0b59af5d1b651cfd06b620d5b18c81eebf1042f618026b6434566c79c6d\n" +
                    "0e9408d03fa2e2fe896100ac0459985d9c6f5b950ec1be5798c0dd59aa521614069585c2cc398c45db9ccaf08148e6127e2c9f3dc926af3892b92e3e\n" +
                    "4239963508150bdab0f7256a334a774884fdf7b677d3c4341b3b450075873720dad59407c8f8fae6aa82dedd12230268a08e4d5ab53980054cd60927\n" +
                    "38473fbf19f14ad7ba819ec96909a32e3f88417e6813f3bca54713f38a66e3304e0d673bcd12d16e54a9addd938e2cf5def5779dcb23ffcebb2431cc\n" +
                    "5e593cea3e14f301b2b6578269d3b9a515e159d4647875ed6a2df5128d42719d3367f17ebfe5e8ec6ec544a2868805fc718256d4989ff4337f7354d722cfe60d5018a493bd740219725504f2b76ff019ed624da131526878815da921e6846238bc40cbc2314dc7d9ace78954faa2b5fd749d03a51c45ab2f0de41af423116d27fbaffb8b2569349155e2fd445ac573cc6506adcda35d88f90ad86c95c3aac11e04c1edc388162832fd60c75e29240fc6f23ff8c20b09f25d408f78e7652625f62b54b4a9d63cdd5c8e54f0ebff92ecceb7ef7aa2fe4a14b22762cc27a3aa667546365924c35c532427d7193b714fa7a111e3a2a28d5730de1ea7d4a96d38fd3a81fa114739c1ce7af1aef21f28c14380cae5d34772aea30a72888c01efa2e6ee386172afcc179ca587c3c7bfb052a2fac10f0ae9bf22fd647e0594455059b7fc2e2cfd975a6e8b346c941d95d63bb87bd07a4cb7fbc1a1284eef4cb32336a9f1e9b4a06c08461f57088cfc721f4408331bbdfbddb93fa8d3e11577d9bd873e0bed70f31d48834e9a4f425285466c406556047c7f9accfc35ce7441e3d2bdab04c0add5629ed3f29c1b2e6eae912af5653edfabba096df1c9843075d580dc59f2d6d0cbe791a73b715baa69f4e9767fd0305b4fd58660bb598d8cab827a2c467083ac71a787f96fd"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}