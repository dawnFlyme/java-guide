package com.encrypt;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

public class AesUtils {

    /**
     * 参数分别代表 算法名称/加密模式/数据填充方式
     */
    private static final String ALGORITHM_ECB = "AES/ECB/PKCS5Padding";


    /**
     * 加密算法
     */
    public static final String KEY_ALGORITHM = "AES";

    /**
     * 加密
     *
     * @param content    加密的字符串
     * @param encryptKey key值
     * @return String
     * @throws Exception 加密异常
     */
    public static String encrypt(String content, String encryptKey) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(encryptKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM_ECB);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] b = cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));
        // 采用base64算法进行转码,避免出现中文乱码
        return Base64.encodeBase64String(b);
    }


    public static String encryptHex(String content, String encryptKey) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(encryptKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM_ECB);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] b = cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));
        // 采用HEX进行转码,避免出现中文乱码
        return Hex.encodeHexString(b);
    }


    /**
     * 加密
     *
     * @param content    加密的字符串
     * @param encryptKey key值
     * @return byte[]
     * @throws Exception 加密异常
     */
    public static byte[] encryptByte(String content, String encryptKey) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(encryptKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM_ECB);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 解密
     *
     * @param encryptStr 解密的字符串
     * @param decryptKey 解密的key值
     * @return String
     * @throws Exception
     */
    public static String decrypt(String encryptStr, String decryptKey) throws Exception {
        return decrypt(ALGORITHM_ECB, encryptStr, decryptKey);
    }

    public static String decryptHex(String encryptStr, String decryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_ECB);
        SecretKeySpec keySpec = new SecretKeySpec(decryptKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, keySpec);

        byte[] encryptBytes = Hex.decodeHex(encryptStr);
        byte[] decryptBytes = cipher.doFinal(encryptBytes);
        return new String(decryptBytes, StandardCharsets.UTF_8);
    }

    /**
     * 解密
     *
     * @param encryptStr 解密的字符串
     * @param decryptKey 解密的key值
     * @return String
     * @throws Exception
     */
    public static String decrypt(String paddingModel, String encryptStr, String decryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(paddingModel);
        SecretKeySpec keySpec = new SecretKeySpec(decryptKey.getBytes(StandardCharsets.UTF_8), KEY_ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, keySpec);

        // 采用base64算法进行转码,避免出现中文乱码
        byte[] encryptBytes = Base64.decodeBase64(encryptStr);
        byte[] decryptBytes = cipher.doFinal(encryptBytes);
        return new String(decryptBytes, StandardCharsets.UTF_8);
    }


    /**
     * 解密
     *
     * @param encryptBytes 解密的字符串
     * @param decryptKey   解密的key值
     * @return String
     * @throws Exception
     */
    public static byte[] decrypt(byte[] encryptBytes, String decryptKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM_ECB);
        SecretKeySpec keySpec = new SecretKeySpec(decryptKey.getBytes(StandardCharsets.UTF_8), "AES");
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        // 采用base64算法进行转码,避免出现中文乱码
        return cipher.doFinal(encryptBytes);
    }

    @Data
    public class Model {
        private String aesId;
        private String aesName;
        private String aesPhone;
        private String idCard;
        private String name;
        private String phone;
    }

    public static void main(String[] args) throws Exception {

        String key = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";



//        System.out.println(decrypt("O5XrBX7O79QWYd0yL3349p9vLeOk8XGYocBDlpq3VN8=", key));
        System.out.println(decrypt("pCOvP1tzr25jIClRNA/Z/jiqovUuo63SIugB45dj0VA=", key));

        System.out.println("[\\\"com.beetech.yxz.model.oauth.User3rdLoginInfo\\\",{\\\"appId\\\":\\\"IAs6ax9m3B0B1DwY\\\",\\\"clientId\\\":\\\"6feb925ecb8d41f4b3149a89068650d0\\\",\\\"userId\\\":\\\"cabbfa34de294280924b494976d316a4\\\",\\\"roleType\\\":22,\\\"userType\\\":0,\\\"sha256HexSign\\\":\\\"3ac1550a820692fc7f4be8e366f946f96a7ba77972ab06361bdded09415dfe36\\\"}]");

//        final List<Model> models = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\zijieceshi.xlsx").readAll(Model.class);
//
//        final List<Model> collect = models.stream().peek(x -> {
//            try {
//                x.setIdCard(decrypt(x.getAesId(), key));
//                x.setName(decrypt(x.getAesName(), key));
//                x.setPhone(decrypt(x.getAesPhone(), key));
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        }).collect(Collectors.toList());
//
//        ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\zijie_20241021.xlsx").write(collect).flush();

    }


}
