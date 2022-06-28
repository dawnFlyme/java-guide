package com.test;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("lecheng", "prod", "PA003001");


        String Url = CompanyData.getUrl(company, "prod");

        JSONObject jsonObject = new JSONObject(true);


        String str = "idMd5=fb3b0f099931a4ea2e95d4b7f81c6721;nameMd5=a7ca68f3e78b3addbf910b7f89706220;phoneMd5=d5873dc3acf7390c0f6eaed26fc5a286;birthday=1978/08/20;sex=0;insureProvince=13;insureCity=1302;productName=平安橙护卫成人意外险2号（尊享版）（互联网专属）;productCode=MP18050562;digest=8C8804375C1FA0797985D7D7154CF688;timestamp=1656142230834;authorAgreementUrl=https://static.51tsbx.com/data/insurance/pingan/ocr/2022/06/25/20220625153015272.jpeg;";


        String[] split = str.split(";");

        for (String s : split) {

            String[] split1 = s.split("=");

            jsonObject.putOpt(split1[0], split1[1]);

        }


        jsonObject.remove("digest");


        jsonObject.putOpt("phoneAes", "6yhcaWt3aoOgXLgYz94JQw==");
        jsonObject.putOpt("nameAes", "xzg+/2DnOC+iC3edn88p9Q==");
        jsonObject.putOpt("idAes", "Fn6kF8hoVa42/qMpsiRrSCA+wW9DpT8LjIHBj1sHLDo=");



        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (jsonObject.get(key) != null && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


        StringBuilder curlBuilder = new StringBuilder();

        for (Object key : jsonObject.keySet()) {
            try {
                curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append("&");
//                    curlBuilder.append(key).append("=").append(jsonObject.get(key).toString()).append("&");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        String curStr = "-d'" + curlBuilder.substring(0, curlBuilder.length() - 1) + "'";


        System.out.println("curl -k " + curStr + " " + Url + "/Base");
        System.out.println("--------------------");

//            params.add(jsonObject);


        //参数加签
//        String url = "https://test.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId() + "/Base";
//
//
//        String result = HttpRequest.post(url)
//                .form(jsonObject)//表单内容
//                .timeout(20000)//超时，毫秒
//                .execute().body();
//
//        Console.log(JSONUtil.toJsonPrettyStr(result));

//        System.out.println(params);
    }


}
