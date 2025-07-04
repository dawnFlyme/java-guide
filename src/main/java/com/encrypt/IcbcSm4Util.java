package com.encrypt;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import org.bouncycastle.util.encoders.Hex;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.AlgorithmParameters;
import java.security.Key;
import java.security.Security;
import java.time.LocalDate;
import java.util.Arrays;


public class IcbcSm4Util {
    private static final String ENCODING = "UTF-8";
    private static final String ALGORITHM_NAME = "SM4";
    private static final String ALGORITHM_NAME_CBC_PADDING = "SM4/CBC/PKCS5Padding";

    public static String encryptSM4(String hexKey, String paramStr) throws Exception {
        BouncyCastleSingleton.getInstance();
        byte[] iv = defaultIv();
        byte[] keyData = hexStringToBytes(hexKey);
        byte[] srcData = paramStr.getBytes(ENCODING);
        byte[] cipherArray = encryptCbcPadding(keyData, iv, srcData);
        return ByteUtils.toHexString(cipherArray);
    }

    public static String encryptSM4(String hexKey, String ivStr, String paramStr) throws Exception {
        BouncyCastleSingleton.getInstance();
        byte[] iv = Hex.decode(ivStr);
        byte[] keyData = Hex.decode(hexKey);
        byte[] srcData = paramStr.getBytes(ENCODING);
        byte[] cipherArray = encryptCbcPadding(keyData, iv, srcData);
        return Hex.toHexString(cipherArray);
    }

    private static byte[] encryptCbcPadding(byte[] key, byte[] iv, byte[] data) throws Exception {
        Cipher cipher = generateCbcCipher(1, key, iv);
        return cipher.doFinal(data);
    }

    private static Cipher generateCbcCipher(int mode, byte[] key, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_NAME_CBC_PADDING, "BC");
        Key sm4Key = new SecretKeySpec(key, ALGORITHM_NAME);
        cipher.init(mode, sm4Key, generateSM4CBCIV(iv));
        return cipher;
    }

    private static AlgorithmParameters generateSM4CBCIV(byte[] iv) throws Exception {
        AlgorithmParameters params = AlgorithmParameters.getInstance(ALGORITHM_NAME);
        params.init(new IvParameterSpec(iv));
        return params;
    }

    public static String decryptSM4(String hexKey, String text) throws Exception {
        BouncyCastleSingleton.getInstance();
        byte[] iv = defaultIv();
        byte[] keyData = hexStringToBytes(hexKey);
        byte[] resultData = ByteUtils.fromHexString(text);
        byte[] srcData = decryptCbcPadding(keyData, iv, resultData);
        return new String(srcData, ENCODING);
    }

    public static String decryptSM4(String hexKey, String ivStr, String text) throws Exception {
        BouncyCastleSingleton.getInstance();
        byte[] iv = Hex.decode(ivStr);
        byte[] keyData = Hex.decode(hexKey);
        byte[] resultData = Hex.decode(text);
        byte[] srcData = decryptCbcPadding(keyData, iv, resultData);
        return new String(srcData, ENCODING);
    }

    private static byte[] defaultIv() {
        byte[] iv = new byte[16];
        Arrays.fill(iv, (byte) 0);
        return iv;
    }

    private static byte[] decryptCbcPadding(byte[] key, byte[] iv, byte[] cipherText) throws Exception {
        Cipher cipher = generateCbcCipher(2, key, iv);
        return cipher.doFinal(cipherText);
    }

    public static byte[] hexStringToBytes(String hexString) {
        if (hexString == null || hexString.equals("")) {
            return null;
        }
        String hexString2 = hexString.toUpperCase();
        int length = hexString2.length() / 2;
        char[] hexChars = hexString2.toCharArray();
        byte[] d = new byte[length];
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            d[i] = (byte) ((charToByte(hexChars[pos]) << 4) | charToByte(hexChars[pos + 1]));
        }
        return d;
    }

    private static byte charToByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    public static class BouncyCastleSingleton {
        private static final BouncyCastleSingleton bouncyCastleSingleton = new BouncyCastleSingleton();

        private BouncyCastleSingleton() {
        }

        public static synchronized BouncyCastleSingleton getInstance() {
            Security.addProvider(new BouncyCastleProvider());
            return bouncyCastleSingleton;
        }
    }

    public static void main(String[] args) {

//        String key = "675c4bf02ec8f0769105c01712e70494";
        try {
            //prod
        String key = "68f92f1c47debdc2c8e356f6d1c409aa";

            String str = "123456";

            System.out.println(str);
            System.out.println(encryptSM4(key, str));
            System.out.println(decryptSM4(key, encryptSM4(key, str)));

            System.out.println(decryptSM4(key, "42950d7d32b4ad65e7480e56002bd1144272c660c7aaa575c078cb170b140374a45b5b376a3e0fc203744e22510efc5e23d1325327f540e77f47f9bc5ef385dd3a313199003ffe50b57711834e1ed149e17d5e775d5b27e1f14ae04e620273a8c5a71b8d96f75f20f4118bb169abefa68bfd028fb0341a62008835500f77a9656fa7a2b1cb62eb7440ee64cdc2dd4a368aea89f7231819d240e7875d4744150470920ced2c3914cc4b59da5a253f0a43b528c9fea90b0a59e7431c3806d55543503a1b2fca0b289859dece644d6c7be634d3a62bba8902afb74f145393c4ac7bfcd5da5f1613327f2397e9b8b01d2d6314e148b86afb3dd28f87a09acd0cb8a8eeaa50b90106fe456a5be552fba419c9511b8b04d10cd653f84b0d8480c861072dc9594d9b42174dbb85a553bd252185cc4e13769906823bc38a51bdf13b649a673a5b758dd2b6b533779471e5f35587b8f5f9cb08cbfd766d77abbbfa359b97fd014731f88aab7e035c1861014b4722ead7a0be2ff7fbfa6aa539fac6bfeb18845e32b89c781609767bd8d432178df2f777abb339cb99940f61b033043358c1d4aa6bdd863c0abef3ab2c33f93c3f93f38ecee27473f1013b4fa7f59ed976fd8da2f9a7a8d3a7e2353dd3113e6ad1872a3438465f3a8655828576215f55fac533700ce17eb5725a7813b823a1c68467cf1dfc23f8d58c1b9f141895a4243dbefbbe07b9d0128fc80495e466560d2bdad53ec5ba5417dd858033fe245a5190b57504a0d2492aaf650b7f9a6e287c969fc4c15dd542d6944d3c4a510552b2074454ebba9e0abb97005ed473d8e2c055000de0eb795bea06871c90e33cf955c77fe39c60155366be8346fdd3f542f60f3c43532b1df8931ab355f710a183cfb3110a198ee21924cce2269fa6c966b424f9ea78ccd38c18ba32edc413ed86cdf9e79b7493d790edf8483e430c6e0d7214ee1ab1a31bba34daf33367af2fcfff8ac123f8377243021d35e650e0ac546b8c13aa173e67e99ef9aa4ef18e6324433469070270340810c0da81506e8b2161ede33802e06931c761b1d9ed8797ccacd337f023eab7d0ea28b94b4ac893a9999deb2fa2b6942a66a7a5c056ad5c65f5b5e22ed1d2cfda57a44060d8696ffdcedf078b153d747f2c8e65ea45941bf28baf6eb3aa939454e81fe01ef0809788c897f61c4d15cd556d95820a7fa5d04137ef9b3244dcbe93b3313cf1212138a340a67595366765b329de51dfef0e95e34ab0911d926e0bf0f372ac5e395baf24b19057fa060c8ab9a88b63e836e9e9833f50d4da97eeaeca4c49c703f8204796960ab0435f6d2a9c855dc58e0cb544cc137e15e39764ef166615afadbc4de74bb99461cdd437aef5a4e782a510da38a2f1c305ac6739c1f34b89b9602303d2af780a1963061754c976d95c9833aa2aa880bb8f1c8b09ea0641eaa63666ae31cbbc402b73995de4369b3881b03ade453dd42e99cd1b041919bb5986ce160dcc1d502b914c2dad52ccd81fb8307759371170fd6dca978e9f625246c02ad1e962fbfdbb1468eaa46358745626eb18476ea4911bc7fcf0eef465c517d1c7beb1f75470a9e7f07d0c174d5dff6ee412e8913b35c14499e540d802c62992909492025becc51b447a94892d089f83da942f7e40888666a0035213a399f0b9e935379defa266f1f11499590947f3dd394d8dbad3e46e51bb348144ab42c8d00698010022cb034bb8cae118d1d0b326061120c1b9233dc38bb884936b2aa34aabfb728076a7fa6a3877dcbed7653f07ee7de43449a8e2894f8b44c7e9885f21f2f9aec111fbd9bc9dcffb875f8af5640bcd88365c65b01a7a120a9d44248936655a001957944f6952d2c2361e891e48a97b628abeedc89bd1ba61bc034517fb166fc638fdc834ef0a9030b5349b05bf3f6fa039018d9a1b9602755f3ce8337945fe7665fba9e993b2274534b286fb030d895dae10ee4193b5cb527313f8627e4f70cb78b774653bc0ed4c0da0c7d67917e04dc22bfc52978fab0e0b4c32d237a9354b253461dffc14f54496cc2e422cef647680d5c951f4e908be24e45e9201b4186ee4a39134b63ef29cad87e3cb27e5710cf90291dcdc8da3e9240721433445089bc9a73323a314f595876bb37f7bda5786ae16357e4b8933058b95841a125ceab5ab593f6496b5d79ee1ec64b9ed399655d0d08534c98f23873e857cb6b871d3244ec978c96f2ab26d060f021e091ddc180b2923bf3e5691d1e343d603332815e13a3cfe812d4c740246187b2ec6246ba93e22e873fe690fc6af1cf0abf92eba6aae6625ba44ac6a4c1fe5957b1d48d844e75e9a1546902f1deab2f58a28742eddbcc61e9c9507d3ff9092c8bfcbebf57bd4c2518cd5188dc8608488d5b54285da2f0cf99fd823ef7cf3b263d7c88d495a0b5568403ac31268a025ec12ed6e6049c4412de9e22a956f7d565487afb7745b1ff41665e263cd52545f4dacb7ffad9dd1530f59f2305fd0add76d7d3dabbd4d55f277310a774fdb19db700abf784608e8bc3e7533ab177072482e2094e20832a8a312928d46c9496d59ce3fa0e091f31eefdb40e8d76a3115c0130db130dcaaa0563f5915a49f73495a54b05c8cb4959b0f29cb809437518c5aaaca4cb07544c0e18ab4deaa67bd0067eec46f53702052923e024e773944bbbede0911d993aedb4bca21e09a3cc2b4a6a015398b73ad8bd32ec8ef7bd956e6ef02a29876ac6807c887b07a18868a0524959e5698fec4990a92f9a74359094fc76fa8ba25790aa7d8d9856ec62b04f798763b0bbdac2f41aa73b005c2092cb396fe748e57c049b7cbc1800c86c4808e266436a9a9b417e6211da1258e47eb5fb1b022c4099353ec61860d8e4b42c54250304375beca3460c0fa6c656e8dca97de93d5cc944bcf77112fdf5c6530d0ce09d3938ae41bcdade956df87a7c7c67ee0d68341e8ae824e009a42ed81937dfdab5b4cf8afd6538295259e13fa01028a064a90180b909dc1e253e81a27d96d2fc5794c1031885507e55eaa28a7e77b0eb3799817a29f93d4830df04f1c240d5645351c29a5bf5d4a6c11cb780325907e86a4af39431960165065bac06bdbc7fc5fe95938780049fbcdf9f23bf055648ad0b62730c96e2af27e56eecb5668daa947f67ec00452c91c6bf85ece6ab7a2632534672aeb6db617f1b7a7600058e9b1ebcada5b5ceaa8af60093c81615b5aaf79166710bc7072d371d507e2a681aca3ff01ca8c9e766f3591763bab203993947c6dec4afc69118247e982893cdf12b6edb3445442d80c777655989a5020a6082f47b9c6cae8f9a58d01dc3547c2e096fd7b37481c14227873e22c466a52fbb655e91be761ff01ae43d681b971600251dcc707ca06f6641aa066cf1881e48333f2dbb5b7180f3354036f0f4c707e783b327ade5368140be555d0a8522c9ff9e492cc53665a6874b9af37331145f342eb5a27938931d68efd127d702962de1ad1e2536a6092a396e87de161f80aebb3d5829bf85d577374bf004c2ed7421bba51f5bb2472779702260409d4486bc28c87a1383c9142ae4050c1be159fbc7ba4b7d1197ae9985c65ba028ee312ad1799a2bec54d90da34469ec8d285624e9a2b3e9d804f8a6c90d9ce00749d1d50f16a78abf20020797c386b4ff6ee9bc93cca98bb02da79ef1e4862b0138cd7984131b96a6d711eac5ebe8ec26b2c5038b709097c118b3194f13bbd53bb34d213c053d752c4c583b3658f574cdd97d28bb8d0d107c8b989e88840511a42c7723869313bdd2e3809c1659bff8afafaa5aa443e5867f8e67d26c4efbdc4dfb0f41cb5fce48ba24836a20efe222e86b396bd1b2b1cfd575977c927e6afb7da5c37ffada20b8c41cc9a67091a6c245ec1991f848e6fafdc60e1205d5bfa791c69839fe674f1dd4347f0e0ffbc7558d3c24ed39ab93eaae10100f89d4e46a629e1987a84181cea8367e7638cd3e5ea046974da3ef140a81ea4d5b3b7c530cf87a0e67e139a804824ad725c8024503fa8679ef2afe0f205dae0d39ee0fb4a1e74d6221d4bdb5f98475a4dfaa527a1599354ca98dc4ec2caf8a9e3e06b23c1e2f7c8a2a7fe42470adc855e3bc0acbf76a735f68ed783c8d079775729b79563179f84c7012b4f6f5d56abd11dbf81d4e927de7b0760a850b52dc13baa2c58b137e0656c9dd327334310dc87d168cca756540b9c578b87923b6e33c24d6cf91a19f33b49d507dd4b422f747e0b11b988095bbe312f0c8aa6a5bc812e643510e9ff91406bd02849f995635f791782b0b5daa1e1a06f146394334d6fc7ad802ed643fd58ac3670c23885947e078fd4db15da3d81ad6d35dcc06d395abb465d53c8ff7004a223205b9ad71a5a792b914a8565d8c4c83fc182b0c4646aa54ff4138088253dd00667f68aacd7bb775970160b26a895d6e71206bda9440361d5ef1dc6ba0f7749afdd1932c37098d96273f8a7e87a13b7e51d625f5c720f33d3ff49c17fe0bd425c95e8aa00a723a48c0c60339d91da081ee490c2769347503063640ecbb788cad37aeff9e4f7d0aeaac161634b8e26f383c1c9ba0ca701ed0573b557972189d83d52b5d70e0e54648ea68ac14be21f8302c724d141d6695a6c3cc4be828ace6a256b58edc2639fc21faa30423a5b23da15728c1da3bffe4818d0eb73c7ee6acbebf10f95ed90d1631d5ceec5a6df9f9ffcf3931eaf729998c273be646ab5dbab8929f5bf67b02f092c8bc406a620f5fd1b1bd3dede09e22d88f1661ce1a00bf7f749674f6803e4588ed5ead9c4cdb8fe5f108fb73d3436802dd7d2c521a0a5315cbb904eecd33dbcad814b6cad22babfb58ac4e1deddc3ae7e0552b5c407f28e68595098fbcee3bde337fc14a589433c93e988a8a60c995925b385c37e1879982ddd19b4ac0c68404c531079e59bde83b5d60a26f4416e786f0561c63a93b983fa36f9317625e671ad45661b3bf1bea0ceb70efd2cf574219006a848624c0e3facb9c337363f6785acd4b6dba90854ba0d8a742aca1349ffc22bff08df22843b9ad9d85bc4bdbf64551e09de454041c031e38be680d6fb4bec2be262da56b8bc7cf1b6e1473ba7f3efc7b9fc7c031743f7751a7b7c8b3ee95eb11cf6957e6ec2b475f8d076699fc905144321c85b9ba5cdb94b6a3c527afe21ab1cb9a2ddd6b6981c304eaff0c94b1496fe9229d82295d2fb247dd3ca3f08a3c5dc612d842fa3566f5373b6d7e3fd329b66df38195bc79b8b4968afc5d4bac87c9d149d45b65d834664b1b4bfd7c61af657657885707723310bb653b4c9251acc281ed920affeb122c1c9f9f4bdbdf838cdf7a3e728fd629e3036de9a3764c73be6d9279727f29a3816732f394fa345db497d2d82771fff06d752f46e65e2ec9542947b1847d430e127ef9e98bb284fe5e980d835baa0e12a55e15b0bbb64eb26b7b6adf46ea9303251fe6b89de8acaf4e22e2b26860ad816571e59d9551715b09bb5b695681693f97aa643eae3f3d1abb597d38a81d6cb345d8cd43077153722454e59adbefc96309639700e6e4d98b6409e604cffe1c83d00d030f1fd186a9fbc5af731a16a2cc3a22e0bc0e0f8b9a0b3d31e7c6f1452e7fdd1031bb3f3b502c18f39b76f91fe15eb5ea8e1996e1f4617ba96773e466fe750926dbb4c5d9470fc2d4db8a7836ccdb0cb62831815fb2b1c03e0779c27f09c2018ee04153d88b5551756d42778583b503749c4f52d976893f9bd468e9d71d561e3c8b7d8b31f0b4373f43f928f5cf867a3b33a73cfa190d617581cbd54c2273b52a874d47abf6cb5fe79cfa6d941de1bad6318465d88bee834e65a74031a0ab044a9c8f42c5efd93f7eeaf18ab4556ee058d17506e901c5f17f9d2cf07aa3f9de1beb423a9cc717763aa80ef6d6b27ab322e458652d00f3b7221f74711f8b150fc63b2c51927779a20c06d3a337c9cdd84f48c823122d4221c36cc8e24d5bd7a654580ebf2eee7816a06aa11e75496887b21fe50906ce83c49b8d43dcf43e7be2827126b21887e637ef858681cc4a1c918f63e5eea50d1d8d2a9f7919c1ca30713dd016025015631425eec68a8d99b34098cba2de33d8af1fccc11ee9b6bd00990a585891c5ccdc32f0d440b9ce20dace01e8846cef4e0127a4bf4a8540100a3a8aa6aa03371613271b16db7c4f15831c4e57a49d07d010d2f32b233a48e5bf373ddfa030ffee0764d232c262edc072f6a8a6b88460e0097c60f003bebc382b59a32d90006eca112a1d222c95e78707d58c31cab4b49dce4bf5366c0e611ae65f6bbddbfd366fe1213a29093a9e4f70c4abf517f8e8eda78165bfa2d13efba9ea7e070cf16fa02a14d501f45bddc7dd74fa157f109ca6aa57af0a8a1f9778f5409f070c2941b9d10d78e304caf19b304c7edc6460c364504ed3f3531b9ce7758f250009ebde7e286515f1684092ce5a83bc1de1c266db41edb5e481e9ca3d59749551ec3ba705539f909cff7e1dc18f16ab56a2b3260d233d2242771342cc40efe88ca8e3611bb6f401cb0e9c275bc33052bdf2c09198d5975c470b546b5c0d3074299b0fce7f8ee4f228bda73e1f70b3c701f199c2d7c78351ce26bc232cb2c2371d1f753f035c37691e7bfd56a797ec614a39afa3fa43af34de5f4a0a915ffede82216c7b3b25cb1252c5ee9724feac7b121a6fa893d03bf84e74a86ac3603f6af40f4b2c800d9dcb2aa2ebd2f9b7c28e369b8a858576684d8cd6f5dff32b52b49978ab32c4b28ea7be353cb172a515adc2ffb43d02f9e76b7e14aea276a4f2713db0e45695908b749783c22850ecef2ec911d25a48cfec3717a8ded8a2e79344ec21628f64dbd1f5ceb47f81e4d165d999308fecbf250f43ded722dda23024bf7f7791363ad887cfdcdd37066e08a8aef14358cda0c5972b8612c93ea50f5010bfe6e43052d29e1ed102536ddb0f929158eb51e35823e84341707378a0bfbc092d252ae02e4d9218c1911eeb2fca9f16c5a77a1df799dc6b52ac6157524f0be979c8fc5eb8b628d0e2b648d"));
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}