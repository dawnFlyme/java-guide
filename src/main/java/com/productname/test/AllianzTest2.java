package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;
import org.intellij.lang.annotations.Language;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class AllianzTest2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        Company company =CompanyData.buildCompany("hasl", "test","CI005001D");

        String Url = CompanyData.getUrl(company, "test");



        String request = "idMd5=642cf942e9c1dcd14993844294f9943f;socialIdentity=2;nameMd5=c36f7788177902eb7b9312335c03181d;phoneMd5=c32314be96ce920cc3f850278361d826;sex=0;productName=恒安标准贝享福重大疾病保险（互联网）;idAes=bGCLg7nJLq32V2RORr2TQUp7dI3Nkdfqqdse+X4W3Eo=;nameAes=xBmObwq/USo/CxseyUzU7A==;birthday=2015/03/18;phoneAes=0Cwzlt+XpdiLYu/HkGrRPg==;reqSerialNo=b5145e34eed611ed9471525400a70052;insurePolicy=;effectiveTime=;insureProvince=13;channel=1;channelName=个险业务;insureCity=1300;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=D3A22237EC27058AE4728182100675F9;timestamp=1683684144;authorAgreementUrl=http://172.19.70.202/bservice/hasl/nb/risk/pdf/b5066b5deed611edbb0b525400a70052/v2;";





        @Language("JSON") String json = "[{\"Key\":\"idMd5\",\"Value\":\"3e4fdafded4b4dd3a8c4e8c409ec3c18\"},{\"Key\":\"nameMd5\",\"Value\":\"621caeca95224ae897509bfd15ff9118\"},{\"Key\":\"phoneMd5\",\"Value\":\"dcfd4c0b123dad164c9a9b071baebebe\"},{\"Key\":\"idAes\",\"Value\":\"Vtz22Fcjv+jZbxw9gpHtpj0KuDEI3UsM5CjuV1Wtetc=\"},{\"Key\":\"nameAes\",\"Value\":\"0Q5GW0rmiDcsE+1vFitIyA==\"},{\"Key\":\"phoneAes\",\"Value\":\"NKmmAwC4ECVBqsOpiQ65Rg==\"},{\"Key\":\"insuredIdMd5\",\"Value\":\"c4d4fdde10ba638089329d49d6865591\"},{\"Key\":\"insuredNameMd5\",\"Value\":\"2c39367707dadeeb4fc1f2999dfbbfe2\"},{\"Key\":\"insuredPhoneMd5\",\"Value\":\"dcfd4c0b123dad164c9a9b071baebebe\"},{\"Key\":\"insuredIdAes\",\"Value\":\"CMhpe4zhoSdipKEXKABEnw==\"},{\"Key\":\"insuredNameAes\",\"Value\":\"ftXpWwFLrJ9Y4PkLXMxIzw==\"},{\"Key\":\"insuredPhoneAes\",\"Value\":\"NKmmAwC4ECVBqsOpiQ65Rg==\"},{\"Key\":\"birthday\",\"Value\":\"2022/01/25\"},{\"Key\":\"sex\",\"Value\":\"1\"},{\"Key\":\"channel\",\"Value\":\"6\"},{\"Key\":\"channelName\",\"Value\":\"37269193726919\"},{\"Key\":\"insureProvince\",\"Value\":\"37\"},{\"Key\":\"insureCity\",\"Value\":\"3706\"},{\"Key\":\"productName\",\"Value\":\"安联附加安心常伴少儿重大疾病保险\"},{\"Key\":\"authorAgreementUrl\",\"Value\":\"https://dev.allianz.com.cn/portal/Interface/iPad/AuthorizedUrl?transId=1&partner=AZCL&sign=D69C3605EEDEE207CF639658B4CE7249\"},{\"Key\":\"timestamp\",\"Value\":\"1658476220933\"},{\"Key\":\"digest\",\"Value\":\"3EA237EA33A913150B33BBFB3C2CEC75\"}]";
        final JSONArray jsonArray = JSONUtil.parseArray(json);
        JSONObject jsonObject = new JSONObject();
        for (int i = 0; i < jsonArray.size(); i++) {
            final JSONObject data = jsonArray.getJSONObject(i);
            jsonObject.putOpt(data.getStr("Key"), data.get("Value"));
        }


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


        System.out.println(stringBuilder);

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
