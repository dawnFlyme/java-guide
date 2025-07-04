package com.encrypt;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.SM2;
import com.util.JacksonUtil;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Sm2Test {

    public static void main(String[] args) {
        System.out.println(IdUtil.nanoId(16));
        Map<String, String> map = generateKey();
        System.out.println(JacksonUtil.toJsonStrWithFormat(map));
    }

    /**
     * 生成密钥对
     */
    public static Map<String, String> generateKey() {
        final SM2 sm2 = new SM2();
        Map<String, String> map = new HashMap<>();
        map.put("pub", sm2.getPublicKeyBase64());
        map.put("pri", sm2.getPrivateKeyBase64());
        return map;
    }


    /**
     * 公钥加密
     */
    public static String encrypt(String publicKey, String content) {
        final SM2 sm2 = new SM2(null, publicKey);
        return sm2.encryptHex(content, KeyType.PublicKey);
    }

    /**
     * 私钥解密
     */
    public static String decrypt(String privateKey, String encryptHex) {
        final SM2 sm2 = new SM2(privateKey, null);
        byte[] decrypt = sm2.decrypt(encryptHex, KeyType.PrivateKey);
        return StrUtil.str(decrypt, CharsetUtil.CHARSET_UTF_8);
    }

    /**
     * 私钥签名
     */
    public static String sign(String privateKey, String content) {
        final SM2 sm2 = new SM2(privateKey, null);
        sm2.usePlainEncoding();
        byte[] sign = sm2.sign(content.getBytes(StandardCharsets.UTF_8), null);
        return HexUtil.encodeHexStr(sign);
    }


    /**
     * 公钥验签
     */
    public static boolean verify(String publicKey, String content, String signHex) {
        final SM2 sm2 = new SM2(null, publicKey);
        sm2.usePlainEncoding();
        return sm2.verify(content.getBytes(StandardCharsets.UTF_8), HexUtil.decodeHex(signHex));
    }

}
