package com.demo;

import org.apache.commons.codec.digest.DigestUtils;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class UrlTest {
    public static void main(String[] args) {
        String Url = "https://mpcoss.ygibao.com/mpc-doc-manage/fileApi/authAgreementDownload?orderNo=O1499331739132604416";
//        String Url = "http://localhost:8180/guozhi/login.jsp?preappid=guozhi&preownerid=1234";

        System.out.println("参数orderNo的值是：" + getUrl(Url, "orderNo"));


        String orderNo = getUrl(Url, "orderNo");

        String cid = "FZ";
        String sign = DigestUtils.md5Hex(orderNo+cid+ "9d802d025089abb7d0525f3ce68c13e3").toLowerCase(Locale.ROOT);
        String finalUrl =  Url + "&cid=" + cid + "&sign=" + sign;


        System.out.println(finalUrl);


        String srt = "||||";

        System.out.println(srt.split("//|").length);

    }

    public static String getUrl(String url, String key) {
        try {
            String substring = url.substring(url.indexOf("?") + 1);
            Map<String, String> collect = Arrays.stream(substring.split("&")).collect(Collectors.toMap(s -> s.split("=")[0], s -> s.split("=")[1]));
            return collect.getOrDefault(key, null);
        } catch (Exception e) {
            return null;
        }
    }
}
