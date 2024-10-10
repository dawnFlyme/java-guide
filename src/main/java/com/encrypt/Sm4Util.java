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

            System.out.println(decryptECB(key,"b25d5305a4e8639749ed430899454dc59a6fab84c977cf3460fd676217784c57bc1f7d87855bb9170d4ce03ffbcdbc9f553a3e16dad4691dac28789f544d8a427f9cad2cc944a10cfcb43dd3651cf2fa83c802ccc90aefeeedd867c58548a78d7527516b9c83a5e7b7cb7919e68d29a5b43a0f5b4089f3ab14409acd514a83f08eba0fd4c8a8e94141c653e647c8abfe9372698168c82befda95f580848534bea1d2b4d4fb03c511aeadfd95f4eae0b15f5e47d28f70da5c64f195848f0034cc17b4d5fadd32c5f5722487fabb87e710c6dc2290affe1944d94f52d5a0f67fc671bb52b6444564809e80cbbfa577322cf5e7161a086696cc525637014221aae3a2d8946838039ec36a71bd396ced52084244e43d2e5cf704b144a948fc1d6deb883bc95786fecfeb3b2113c789bc797e282f282d7ae7df8f679f0974f980376886ad3ebb3a18f4127042f1e3e7d30037c5c283b39161da0dd60a6df939bb341c1a1e85f032d5d5197e8af7151ef83b6a8a4524f43320c2c5e7f2f2a5a49ac69451e7a17741099aa6c55f23adebf2840ff4985a63d7928d70b7ce6e099028706aa7c2e787783d59490de96d94044e12644b1a070ef5e76c838632d5d5be654e43df95be6f1a2b902ed60f5f5ab7f2f0d1e04fdc05bd2e28886d9696b5baf98edbcf245c3c6a163841214b6214560ad46f8b826bedf1e35e728512d61f76608769197713492c13975693bfee782a736021aa153e829d3f256c095bc3b36d13e30e23591cd137ab465b672209fe24718afb347730931f0d0fe1d419e6af5a40d383a6782f56d3308bf43b403f6678ac92471025056906e702afe6622920aecdbc937f145af9792aeff005a50daafddcc00cf4aab723bcdd3d651fc9ebb149fb74408770230ff7fc4d0e203420cd8db566855b5f5696f28cc35cf5d7789d126996724da5054ede7060acb6b54cee44c889a33c4485d7b3cbce88b82bdc17cf66b69f7e107856f0d0ca003ba3097ad186b09f8b826bedf1e35e728512d61f76608769edc3f6ac738b191a7a4ce9d7f51de7abaa153e829d3f256c095bc3b36d13e30e23591cd137ab465b672209fe24718afb377ba0a37f9057767941a860f176645a1461e9523d1edd51ef8ba80a1dff36c1b13d315036de8e10529901bbd8b7f02cd80cc6cb75467d65b0c9e36d72912ea6f5dafb96d47de187dca5c9313fb54a58da630a4ca6c5b4ce5a50279bc86bbe9ce254baa7acedef6205fe50ba8a48172485a98702f551f5cb1509b78c75f5eaf71d334ce33a28ffb42fdabbf5d5239256da4eafa9fcdec388aa5a58ca8f435554fa3a65641e32f8d98423f3d92f3d0f73824b56dfd1c2f2d0d4585e219419d02ad82b4c945c6bc6ebd765ae574595827c398b159e1629004345d98d72a148b02999be4a3f76bb85585196a0f7ad95c4bf3c690bc688e265910d087c5ac8316d0cb553bd0146065d1a96ac42f6ea073af1754242ad172ce82a15d7934c8bce4ec6fd8689f05eb58c70c53e7abfd5af7cab59f69c9887858568c5c439d4cbdd47870af5f1b97a289ad835f3cb3d8182219973d2f927c1faa4fdffb8394bea21e86c10cbf464320be627cfbb1fde1f91713066a1befcc6b8d85980dfeabe85d17d0c39a97463697dcdfeabb19c356bdba74cd881409888dbf62fad61518d8976201b4250dcd5e45d2f655ff631299567aab2fde31add3db1fabcaad9c3414a0a8335cc57264045e8807d02fb7108e8090dada8d754b40c826233fcb0e018740e763744b77c60b3e26ae9733cf8b57b318064a362eb9954b7faaa1d4c79725d8e3b30eb58f4b82c4a860206d69f9d5631a3eb906abdfee310841f6743e99a6556ec394e371049571158b64328119bcb5d2bbc1eaf36aa9987dd623caadc8ee39530e6e6677fd112a7f060056384f19d132214ef9431e72b1ae59905133269b314c376c50f07a7cc66d19b72f958ff35c4042521f8bc1399cedbdb57349c2b80ac5077f5b6ea60d1832536f596d7560d1eb07ef23928a29da843f06f80015fc6ecbce334d09c2a5373754e470e5ea9bd7ecdc5c9b98786125b25179e4614c527f8dd48a8c709ac1bd8230816ef779ef0cf0118329ccf8c0b91ea5e7a36f6f57f9f9e48bd74e391a3893e56487877885437091df87b7560bb5aba8c8cc94e4a93881b3fe1ab7e263ce0aef285ed4626e016efcb70ff5e6b328a68e7f1293adfe30a0e9363645e5378b601dadbe45335ec6fd9727a44cf347b9f41d304ad8898397d5d3ee8e06f60fe386455569133c0d9e809556db85bb04794e2dff472025d9e43e860033d60565e7f1b34cb0d37f048f0ab987121088f1ba1a735eeebc8c63d3fedddb89f08df725918c69e44fdb2d8bba2123ec5315a8230f533446514fd6202b50287ba1351a17ba7c56c39f27120eacb65ecb9d467125de5960c861476e188fb6f47f42ee8325d7a87ca2ae30f7fed62253fb5ec0f870bf232ae74d1b930dc3ce6e1ab7e263ce0aef285ed4626e016efcb84cf71a3b47ed7f557bf7a9b0e5c264fa4976bd71bcf284439fb61f94f4e13d67a44cf347b9f41d304ad8898397d5d3ee8e06f60fe386455569133c0d9e809555de382219f62fe5da9e15dffc9ad610c09a7f380950590b4795fbd985aef7c21f7fea2f1104e91098baad3ff1f6c1d025b4a91c485c6d0d5581f09dcc2013720a519bf54190aef7aa21aeb13a3d05a476a2063ba22f9b992e1928eee9112e482771f17297d3a85a09ae97e7c2550f444ede50b483e04335fc06504bdb4f03b6442d0f08639197d9bc642198fbc2e147a3a8dc05c81481ef79b9bd10e9f49790a2ceb67e3c314956b264134474ed810f7d585df38cdba494a0f739e14b6d2a2f59e6a6c47ef1347628bf8642641e7f0c59b502236973581c4f2fa2cf06d75db74a1d3544a497f817c214e8352182924adc040798995695b33d90033ad1057df4ac0b88f86dfec9cad625d65085f7d75bef69b72dba208e02e6431c4656507e3f3f2cc20a9bfeded30084b787a777be01f44bb138ef2e97b05ada5ef71ec7d7727ccd8094708f063c7fa9ccfe37ce52e78d8c5b085abeb4359fad78e0d429f74fe268c5c799151f5cbb4e0a5d2b050e65262b679f27e0a84954c615425d421a3fbe6ac8784a5998b80df1b6b2f25cfcf3beb66ff07e1fc8ee3c4e90fb90b98f1b9eb23e453cbe834d8f55bdab6c69c3b5ed704e19cb6cea309b63b653c2f28eec7"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }


    }
}