package com.encrypt;


import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.google.common.collect.Lists;
import org.apache.commons.codec.binary.Base64;


import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class StrTest {
    public static void main(String[] args){


        String str = "人保寿险粤港澳大湾区粤享无忧重大疾病保险（卓越版）（基本部分）";

        final ArrayList<String> strings = Lists.newArrayList(str);

        System.out.println(str.contains("粤港澳"));
        System.out.println(strings.stream().anyMatch(x -> x.contains("粤港澳")));


        System.out.println("2021/06/01".replaceAll("/","-"));


        System.out.println(MD5.create().digestHex16("BeeTech"));

    }
    public static String genAesSecret(){
        try {
            KeyGenerator kg = KeyGenerator.getInstance("AES");
            //下面调用方法的参数决定了生成密钥的长度，可以修改为128, 192或256
            kg.init(192);
            SecretKey sk = kg.generateKey();
            byte[] b = sk.getEncoded();
            String secret = Base64.encodeBase64String(b);
            return secret;
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new RuntimeException("没有此算法");
        }
    }
}
