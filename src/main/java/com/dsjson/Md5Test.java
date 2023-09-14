package com.dsjson;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.SM3;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Security;

public class Md5Test {
    private static final char[] HEX_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void main(String[] args) throws Exception {

        String str = "Ukk";
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] digest = md5.digest(str.getBytes(StandardCharsets.UTF_8));
        String hexStr = toHexString(digest);
        System.out.println(hexStr);

        System.out.println(md5("sasd"));

        System.out.println(SecureUtil.md5().digestHex16("sasd"));
        System.out.println(SecureUtil.md5().digestHex("sasd"));
        System.out.println(SM3.create().digestHex("sasd"));
        System.out.println(sm3("sasd"));
    }

    public static String sm3(String message) throws Exception {
        Security.addProvider(new BouncyCastleProvider());
        MessageDigest md = MessageDigest.getInstance("SM3", "BC");
        md.update(message.getBytes(StandardCharsets.UTF_8));
        byte[] digest = md.digest();
        return  String.format("%032x", new java.math.BigInteger(1, digest));
    }

    public static String md5(String text) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes());
        byte[] byteDigest = md.digest();
        StringBuffer buffer = new StringBuffer();
        for (byte b : byteDigest) {
            int num = b & 0xff;
            String hex = Integer.toHexString(num);
            if (hex.length() == 1) {
                buffer.append("0");
            }
            buffer.append(hex);
        }
        return buffer.toString();
    }


    public static String toHexString(byte[] var0) {
        String var1 = "";

        for(int var2 = 0; var2 < var0.length; ++var2) {
            var1 = var1 + HEX_CHARS[var0[var2] >>> 4 & 15];
            var1 = var1 + HEX_CHARS[var0[var2] & 15];
        }
        return var1;
    }

}
