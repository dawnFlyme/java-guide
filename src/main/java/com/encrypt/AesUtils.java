package com.encrypt;

import cn.hutool.crypto.digest.MD5;
import cn.hutool.poi.excel.ExcelUtil;
import com.aviator.expression.MD5Function;
import com.google.common.collect.Lists;
import lombok.Data;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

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

    public static void main(String[] args) throws Exception {


        //cn.beetech.generated.json.vendor.haishengv2.HaishengParamV2@c46845b[
        // certNum=GLgBIfupWWPhWQZVG8lxDQxDIBk2WVqNsdwMXUujBeg=,area=500000,lsh=20220324152523987-GzDTpH-zER3q-0062,
        // name=p6ekFAVyYrmW7RycipVP6A=,queryDate=2022-03-24,
        // secretKey=aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo,additionalProperties={}]"

        //16位
        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";
//        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";
//                String aesKey = "fq4Swlq_sTkvmZYJ";
//        String aesKey = "a24RE6K_6TbUvJRe";
//        String content = "https://ilis-uat.aegonthtf.com/images/httpsinterface.do?contno=f6c8527de64d84c4291865650e2af302d7eb3d4daafd26a8d423a6c34b3ca613&type=N271#";
        String content = "123456";


        String encryptContent = encrypt(content, aesKey);
//        System.out.println(encryptContent);





        final ArrayList<String> strings = Lists.newArrayList(
                "gn7Ogd9J3WWVjhfZ9KNIX/zGTode39dbd+u7u+MRDGs="
        );

        strings.forEach(x -> {
            try {
                System.out.println(decrypt(x,aesKey));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });



        System.out.println(String.format("%03d", 12));
    }



}
