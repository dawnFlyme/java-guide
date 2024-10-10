package com.encrypt;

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


        String aesKey = "0123456789abcdef";

        String encry = "ZoPKSz+Z1HKKZmxNXSpBnc/hcox9x4DiYmu00cHm+Eo=";

        System.out.println(decrypt(encry, aesKey));


        final ExcelReader reader = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\zijie.xlsx");

        final List<Model> list = reader.readAll(Model.class).stream().map(x -> {


            try {
                x.setIdCard(decrypt(x.getAesId(), aesKey));
                x.setName(decrypt(x.getAesName(), aesKey));
                x.setPhone(decrypt(x.getAesPhone(), aesKey));
            }catch (Exception e){
                e.printStackTrace();
            }
            return x;
        }).collect(Collectors.toList());

        ExcelWriter excelWriter = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\zijie_res.xlsx");

        excelWriter.write(list);

        excelWriter.close();
    }


}
