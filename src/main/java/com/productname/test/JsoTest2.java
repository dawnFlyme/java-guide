package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class JsoTest2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("changcheng", "test", "L003002");


        String Url = CompanyData.getUrl(company, "real_test");


        String str = "{\n" +
                "  \"payYearsLimit\": \"1\",\n" +
                "  \"authorAgreementUrl\": \"https://xxxxx/xxx.pdf\",\n" +
                "  \"productName\": \"长城爱永随终身寿险\",\n" +
                "  \"phoneMd5\": \"bb3e7eff7e6352b2ccff3d364616124b\",\n" +
                "  \"nameMd5\": \"adefbddf78b99e16a2679f02c2e2378e\",\n" +
                "  \"sex\": \"0\",\n" +
                "  \"occupationName\": \"企业经理\",\n" +
                "  \"insureCity\": \"1100\",\n" +
                "  \"securityYearsLimit\": \"9\",\n" +
                "  \"nameAes\": \"0BBO5WgyCqNSQ1WK09/E+Q==\",\n" +
                "  \"timestamp\": \"1658737866488\",\n" +
                "  \"digest\": \"19EF976ECFEFAD26A3D929120833909A\",\n" +
                "  \"channel\": \"1\",\n" +
                "  \"insureProvince\": \"1100\",\n" +
                "  \"reqSerialNo\": \"100219857288\",\n" +
                "  \"birthday\": \"1993-10-10\",\n" +
                "  \"productCode\": \"00005\",\n" +
                "  \"idAes\": \"7mSwUZNePMeqsu2ecX5Ow4gQKQXrFwC6UzpL6YP27v8=\",\n" +
                "  \"phoneAes\": \"KxCj3pYZ3O4ENKqa7gZHKw==\",\n" +
                "  \"idMd5\": \"1da326c562d59f0264c1f68e5eee1076\",\n" +
                "  \"socialIdentity\": \"0\",\n" +
                "  \"channelName\": \"个险业务\",\n" +
                "  \"insurePolicy\": \"\",\n" +
                "  \"effectiveTime\": \"\",\n" +
                "  \"occupationGrade\": \"1\"\n" +
                "}";


        final JSONObject jsonObject = JSONUtil.parseObj(str);


        jsonObject.remove("digest");




        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank((String) jsonObject.get(key)) && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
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
