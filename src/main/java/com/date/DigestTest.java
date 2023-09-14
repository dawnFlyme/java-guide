package com.date;

import org.apache.commons.codec.binary.Base64;

public class DigestTest {
    public static void main(String[] args) {

        String url = "/static-oss/oss/region/za/object/location/tke/chinalife/pdf/20230317/ba7730446704436c878e873806dbe8ba.pdf";

        String md5 = "rOdtM9EFVsLBchRS1VEHdQ";
        String expires = "1994401450";

        String  SecureSecret = "NDk0ZTRiN2UtOGIw";

        System.out.println(  Base64.encodeBase64URLSafeString(org.apache.commons.codec.digest.DigestUtils.md5(SecureSecret + url + expires)));


        String ss = "{\"area\":\"500000\",\"certNum\":\"JnYCYy/8i3zMU5zbiJ3Xk69aRV93cRio3kGu1xPLL6c=\",\"lsh\":\"20230424143847059-xRFKkP-s35Rz-0000\",\"name\":\"KOEiPZz6jCK2xJvuTs2AZg==\",\"secretKey\":\"UePjBg1PQJ944nSsk3NOY1s882VDe63V\"}";


        String key = "";


    }
}
