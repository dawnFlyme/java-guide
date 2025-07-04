package com.encrypt;

import org.apache.commons.codec.binary.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class AesDemoUtil {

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
        String aesKey2 = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";

        String string="123456";

//        String string="{\"modelNumber\":\"PA\",\"corpName\":\"北京一蜂科技有限公司\",\"corpUsCreditCode\":\"xxxxx\",\"corpOwnerName\":\"xxxxx\",\"corpOwnerIdCard\":\"xxxxx\",\"corpOwnerPhone\":\"xxxxx\",\"insureProvince\":41,\"insureCity\":4152,\"insuredNum\":2,\"staffNum\":20,\"channelName\":\"团体业务\",\"productName\":\"团体健康险\",\"insurePremium\":100000.00,\"insureDate\":\"2025-04-18\",\"industryType\":\"01\",\"authorAgreementUrl\":\"http:xxxx.com/1.pdf\",\"insuredList\":[{\"idMd5\":\"913d3b24c52a9a5363ecb8c4e6abf0b3\",\"nameMd5\":\"ec2d1a8f403d84e91cd59aeb188dd3ce\",\"phoneMd5\":\"53c838286eb7bd4d1d0d8a45c4aedb29\",\"idAes\":\"fHrAuh0SzCkpesKXrjyrTwEduCMp/JJLaUuMekb/L8o=\",\"nameAes\":\"xWw4kNtf12VYISr1BBEbyg==\",\"phoneAes\":\"qPuhaQ0nnTWt4eXL9aLpJw==\",\"insureProvince\":41,\"insureCity\":4152,\"authorAgreementUrl\":\"https://xxxx.com/1.pdf\"},{\"idMd5\":\"29cfa3ddc01ea724dd4812acfadca019\",\"nameMd5\":\"9e3041cf4570d13cc86de44391006557\",\"phoneMd5\":\"53c838286eb7bd4d1d0d8a45c4aedb29\",\"idAes\":\"i2adzTHinkpdLUs6DmiT4grfI3pLIKVJZRQU0tt1vWo=\",\"nameAes\":\"b5gekwva2ICSTX/Psrp4JQ==\",\"phoneAes\":\"qPuhaQ0nnTWt4eXL9aLpJw==\",\"insureProvince\":41,\"insureCity\":4152,\"authorAgreementUrl\":\"https://xxxx.com/1.pdf\"}]}";

        System.out.println(encrypt(string, aesKey2));

    }

}
