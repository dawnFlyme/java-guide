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
             //dd6b9aae073244cf9aa777e379706c96e3f6b0b966e435cc2fcdf1d645452116ea95c94c5409cebe0c6974969398e6c4a50300736263b59a0fb3926efbc73fa97703df86f2626b595f882991fa8b8b3c9b6bd725bbd593ae588a75c25285e1b43ece7441f515fce093d5ad6a75187db1425235b1bde6acc44a4d407201210b73c4602b9e4a7670555d021a371d22bfb585f1d51b610d769c7860b60b7d92dff34955ab0897cb61325fee37df016dd9ae83b936e66afae837fbedf1a2b723289159036729d2a89c4af27a40a8b807325613377fa968d23cd9eccec06257a2e6df0f3b2e3ee599f799621045840683ac619d0128797ddec3af09eb577b72f71dc2eaf21ab662f576e29cc78036bd1745c4c9f89fd5ae229d1e8b03c19b91b3f70e4d9b0e0c5b559ebd13d53281c3c19ac14a1d8906bb2372fa60f512c9f3677f1a46c2f75629bc8b081702b7fc6eb2fc01
            System.out.println(decryptECB(key,"b25d5305a4e8639749ed430899454dc5343ef725687b25fad5260f4a35591bbd533ff0811865d3e6d770a490590ef55b20c051ec6159ba783f41a666b2a41bf5f3542ea4e116ac9ee644fe71c3ffd967f90cf941daa85580628b21afd579b199c4e2da52640cccdb7bbc2c70523a3903fc67639fad459884ad8729bf43180f7eaf102c952046a97115b49a7bc7488fec7358685a992d91b80d85aabbb213ab127ae75dddf54fbb8cf21ce6b9dcc17cbae46841696ed01ca2c95d3805c45be8b21ff1442e5966c3d9f81582e18076024cfe1d76da38a5d03d26fd51589fea4a47b04bfb9caa261214915686441fbd7cdac90b1176751bf085db363f7f31fe4d30e567fab6e736b362dcb9bdee9ca3f1ce674419ed58b6dd6fac96b59a87ef9cc54482bf0e6267c2728182e9347dc3a17dfb1e1a5870c525c85943159ed0333def"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}