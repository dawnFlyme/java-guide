package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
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

    private static JSONObject dealLogAccessDetail(String str) {
        JSONObject data = new JSONObject(true);
        Arrays.stream(str.split(";")).forEach(row -> {
            final int eqStrIndex = StrUtil.indexOf(row, '=');
            String key = StrUtil.sub(row, 0, eqStrIndex);
            String value = StrUtil.sub(row, eqStrIndex + 1, row.length());
            data.putOpt(key, value);
        });
        return data;
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("changcheng", "test", "CI003002");


        String Url = CompanyData.getUrl(company, "real_test");





        String str = "birthday=1958/07/30;insureProvince=31;sex=1;nameMd5=60c87cfba09d902c09f271c87b70cce5;digest=EEECFAEE5CC6EB32670F5B7682FEEF8A;socialIdentity=0;timestamp=1662146364115;reqSerialNo=210028406188;occupationName=中国共产主义青年团负责人;OSSAccessKeyId=LTAI5tEq94V2Bzj1pWi71NBa;Signature=rt06rs6HeU%2FAWdBC0hyYTBHjs2s%3D;nameAes=QLu7Oaa+S7Fl+Pdb15npzQ==;insurePolicy=;channelName=专业保险中介;insureCity=;productCode=00011;payYearsLimit=6;idAes=lCBF+/F7+ndUxyIhtGvlLl5UZPNjTdzE8jLtXmagvJ0=;phoneAes=p2LLZIkObFxblwmeQ2Wapg==;aesVersion=v1;phoneMd5=d41d8cd98f00b204e9800998ecf8427e;securityYearsLimit=9;occupationGrade=1;effectiveTime=;productName=长城司马\n" +
                "台终身寿险（互联网专属）;channel=6;idMd5=75426079fe3caa4bb5ea313bc89075d6";


        final JSONObject jsonObject = dealLogAccessDetail(str);

        jsonObject.remove("digest");
        jsonObject.putOpt("productName","专业保险中");



        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank((String) jsonObject.get(key)) && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder.toString());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


        StringBuilder curlBuilder = new StringBuilder();

        for (Object key : jsonObject.keySet()) {
            try {
                if (key.equals("productName")){
                    curlBuilder.append(key).append("=").append(jsonObject.get(key).toString()).append("&");
                }else{
                    curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append("&");
                }

//                curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append("&");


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
