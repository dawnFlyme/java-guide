package com.aes;

import cn.hutool.core.codec.Base64Decoder;

import javax.xml.bind.DatatypeConverter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Random;

public class AesTest {
    public static void main(String[] args) throws UnsupportedEncodingException {
        byte[] skData = new byte[16];
        Random rand = new SecureRandom();
        rand.nextBytes(skData);
        String plainSk = DatatypeConverter.printBase64Binary(skData);


        byte[] bytes = DatatypeConverter.parseBase64Binary(plainSk);

        String s = new String(bytes, StandardCharsets.UTF_8);


        int len = 32;
        int f =0;
        char[] pwd = new char[len];
        for(int i = 0 ; i<len;i++){
            //随机生成0，1，2三个数中的一个f，作为判断条件
            f = (int)(Math.random()*3);
            //System.out.println(f);
            if(f==0){
                //生成0-9之间的随机数字
                pwd[i] = (char)('0'+Math.random()*10);
            }else if(f==1){
                //随机生成一个小写字母
                pwd[i] = (char)('a'+ Math.random()*26);
            }else
                //随机生成一个大写字母
                pwd[i] =(char)('A'+Math.random()*26);

        }
        String str = new String(pwd);
        System.out.print(Base64Decoder.decodeStr(str).substring(0,16));
//        System.out.print(getCode(16));

    }

    /**
     * 随机生成由数字、字母组成的N位验证码
     *
     * @return 返回一个字符串
     */
    public static String getCode(int n) {
        char arr[] = new char[n];
        int i = 0;
        while (i < n) {
            char ch = (char) (int) (Math.random() * 124);
            if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' || ch >= '0' && ch <= '9') {
                arr[i++] = ch;
            }
        }
        //将数组转为字符串
        return new String(arr);
    }


}
