
package com.dsjson;



import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Md5Util {

    public static void main(String[] args) throws Exception {
        System.out.println(md5("123"));
    }

    public static String md5(String text) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes());
        byte[] byteDigest = md.digest();
        StringBuilder buffer = new StringBuilder();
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
}
