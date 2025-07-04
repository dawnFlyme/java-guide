package com.rehab;

public class TokenParamGen {
    public static void main(String[] args) {
        String clientId = "FE81B5160F194ADD963D287EED6DCFED";
        String timestamp = ""+System.currentTimeMillis();
        String appId = "IARj0dhz5cNP8Fdz";
        String appKey = "3nXlqX6XTBvv9XYVALB4p04GNcY0GkIM";

        String orgStr = clientId+"_"+timestamp+"_"+appKey;
        String digest = org.apache.commons.codec.digest.DigestUtils.md5Hex(orgStr).toUpperCase();


        System.out.println(timestamp);
        System.out.println(digest);

        main2(args);
    }

    public static void main2(String[] args) {
        String clientId = "ZSRHJYTEST01073";
        String timestamp = ""+System.currentTimeMillis();
        String appKey = "VglbvmPAhSHWWpTgYH41oL8orkGLmzSq";

        String orgStr = clientId+"_"+timestamp+"_"+appKey;
        String digest = org.apache.commons.codec.digest.DigestUtils.md5Hex(orgStr).toUpperCase();


        System.out.println(timestamp);
        System.out.println(digest);
    }



}
