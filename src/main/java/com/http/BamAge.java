package com.http;

import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

public class BamAge {
    public static void main(String[] args) {
        String ageUrl = "https://btl188.com/bam_picc/multiCalculate";
        String key = "GWEAtW2h3Cq63H1721aseJLsyEO6l863";



        long timestamp = System.currentTimeMillis()/1000;
        String digest = DigestUtils
                .md5Hex(("timestamp=" + timestamp + ":secretKey=" + key).getBytes()).toUpperCase();
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("timestamp", ""+timestamp);
//        headers.set("sign", digest);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.set("Accept", "application/json");
//
//
//        String result = HttpRequest.post(ageUrl)
//                .form(paraMap)//表单内容
//                .timeout(20000)//超时，毫秒
//                .execute().body();
//
//
//        Console.log(JSONUtil.toJsonPrettyStr(result));

    }
}
