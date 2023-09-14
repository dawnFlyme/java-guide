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
        String Url = "https://mpcoss.ygibao.com/mpc-doc-manage/fileApi/authAgreementDownload?orderNo=HZBXJJ202206250167534344";
//        String Url = "http://localhost:8180/guozhi/login.jsp?preappid=guozhi&preownerid=1234";

        System.out.println("参数orderNo的值是：" + getUrl(Url, "orderNo"));


        String orderNo = getUrl(Url, "orderNo");

        String cid = "FZ";
        String sign = DigestUtils.md5Hex(orderNo+cid+ "9d802d025089abb7d0525f3ce68c13e3").toLowerCase(Locale.ROOT);
        String finalUrl =  Url + "&cid=" + cid + "&sign=" + sign;


        System.out.println(finalUrl);
        System.out.println( getUrl(""));
    }

    public static String getUrl(String url){
         url = "http://testai.ihasl.com/bservice/hasl/nb/risk/pdf/238e77e01dc44800aae376041f08304b/v2";


        final String[] split = url.split("/");

        final String orderId = split[split.length - 2];
        System.out.println(orderId);


        String acckey = "fz";
        String accsecret = "f35db25e63440c7cd0543e9f4cc8660a";
        String haslsign = DigestUtils.sha1Hex(acckey + accsecret + orderId).toLowerCase(Locale.ROOT);
        return url + "?acckey=" + acckey + "&sign=" + haslsign;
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
