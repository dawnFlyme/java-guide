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

            System.out.println(decryptECB(key,"b25d5305a4e8639749ed430899454dc53e20c7c69e1c8127db2d12a1aa8aa7ffcb58fdb7b130af503bdb2a3cd3e1c72ef1023cf601dabb4b8aeade126d9046f05748475cd8ae38ff4af5f672d6e1116cebfee0d65b6dd530fcbaf625398c8d582cf28981492af9959f99b033724a6cb6c47ea092af536f99f05c01af824ff817850d5f9a0afc6d45fbaa454c2056ac96d78112749434e32a3369e9c95bd49bf893b9843a0b4bffbdd5e5f04fccbe77b2cbd161ec2382b836b7b9f86b40fbbed15d5aa3940ba08b71eed5bd51f082b1b91f71b1a797e41b0fbbef4ddd89ec3cb83aa3338c024b2899cf3bf938faa89fc477ef8e0901dedf61d8692df304735613fde453caf0a3e67079c3bc6c974d1ae13f1be845ef845c603e44a382ad495cb319e4159aa6778982c63e543cfb6ecdf3d4eb38d181a7dba279c069fac3bd2ca0f2b9cd181e910a57c224402886837fa76f58572cd9f73000475819e163ab8552fa8e53876e330d44f0efd592ffc0c336732697cdb89a79d16a2edf6ce398732e1760d329ecaf83c2e6ab6f0cd001c3f30081665a3e06581b43677254cc1652566c152b65fb2712b27cde857af47ed488b3960fbfa693011f094fefcc4c1fc0ccb7c3e30faf685060dd9ad07b35099f4e99a59701e5f3051633122dde996ff832a913c8d0dca963edcf76e21161b1337ef95b9ec28df48f856edd3f9e719c67088e8519446cc48f2b74b46ee9a8331d3721f8bc1399cedbdb57349c2b80ac5077f5b6ea60d1832536f596d7560d1eb07eee2009117e02a983c4ce35600fc802f350629bc330bbf58127fa467ac6a7d5e4ede50b483e04335fc06504bdb4f03b64405464164726600fb8b1e8dd9f1af92fe87236638845d577f96d26ea8aef007e2ceb67e3c314956b264134474ed810f7d585df38cdba494a0f739e14b6d2a2f5096f65a0bb2c223739e08bf102ba330abc8ce17f4a3e1076bfc0d066fd63ea24a0ac397a3566f2617509ea1c5d09b80653f95255a9ae744a47a50866f2a0834506c2c03b118609994e35bf57287ef8a2e88c7ad77a30078f8450176a51f09caa7efbfaf1e679aef1e0aee013a229019070dacdfca30a13c0b7e5811560de7f4f4ad0b59e11120cfca05420250b36f0ff6c4e3e008c4d0d9c55fbfc630601e48862bb277e201cc1edd5b775489a72526acecc3a28666828b09696aba8ecd7739be6677fd112a7f060056384f19d132214ef9431e72b1ae59905133269b314c3769763f6d33dd149e864624a598b7b2209a12529a07ee0b47eba9bc104fb01824162e2564ed4382eb751825604e934965224bfa58adc37c84cbccb4c95fbd1dd08a323da9dce6ab07695f40f7c9d0a5b7adad407b5a087995ba42fe6c8da5183261b96e022bdc639bea0f2a4407faba7d389eda1575b614f00e26bec906917f94dfad4e61446fec8628dff38e0a752ea0a91d1577113ca2abd5f9d56c32b8f9ab30903e9424f5524d1c7cf20c029879152a2d1fb4baafa6a73e3678365e69ed6c1c6a4b3e6902525194279e9df9e1ec8085aa289af4d8780f50da3b126cdf85368da2d144cda96b601cb788f8b4cd49a4eb6aa70ae1ce7a59090ea40ee02b53625a412b9e93243787494fc3909c49bdd6a002f7948600ec85079477078f004931078e151df38cafd91d8716f2cc36bcea17bab656f6349e68d6a51c31890dd2455c3edd9bf3fbb8c412e1f32d716ef0299a99483ab2c0297d9c09b445fb4e7e1c4f58b19bbd3f91883eff3dc5490b8e22798a5423acc3cd18b41f2e2c2980435d49c7edad64092e886433a903da6bd870fb6ba04fc32d7efdd82b9a34b058e6f82027f261b711b667de82f00efc97c32df8548992288af408bdc29dec10741ef522dfb0a99dc4917e4781f0bbf5595ab535b949578982c0f270d646050e4d0e866"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}