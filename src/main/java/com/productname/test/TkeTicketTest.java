package com.productname.test;

 import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
 import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TkeTicketTest {
    public static void main(String[] args) {

        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        List<People> peopleList = new ArrayList<>();
        JSONArray params = new JSONArray();



        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1953/03/18").insureProvince("37").insureCity("4205").sex("1").build());


        Company company = CompanyData.buildCompany("中意人寿", "test", "NT001001");

        String Url = CompanyData.getUrl(company, "dev");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);


            jsonObject.putOpt("productType", "1");
            jsonObject.putOpt("fpdm", "00060225");
            jsonObject.putOpt("fphm", "0000054658");
            jsonObject.putOpt("fpje", "19342.45");
            jsonObject.putOpt("jym", "yex47s");
            jsonObject.putOpt("kprq", "2025-07-28");


            jsonObject.putOpt("fpdm", "4180125");
            jsonObject.putOpt("fphm", "108596251");
            jsonObject.putOpt("fpje", "1000");
            jsonObject.putOpt("jym", "daf6f9");
            jsonObject.putOpt("kprq", "2025-01-01");

            jsonObject.putOpt("timestamp", System.currentTimeMillis());
            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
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


            StringBuilder curlBuilder = new StringBuilder();

            for (Object key : jsonObject.keySet()) {
                try {
                    curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append("&");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }

            System.out.println(jsonObject.toStringPretty());

            String curStr = "-d'" + curlBuilder.substring(0, curlBuilder.length() - 1) + "'";


            System.out.println("curl -k " + curStr + " " + Url + "/Base");
            System.out.println("--------------------");

//            params.add(jsonObject);


//            System.out.println(DigestUtils.md5Hex("https://dev.allianz.com.cn/portal/Interface/iPad/AuthorizedUrl?transId=1&partner=AZCL&sign=D69C3605EEDEE207CF639658B4CE7249_2022/01/25_6_37269193726919_Vtz22Fcjv+jZbxw9gpHtpj0KuDEI3UsM5CjuV1Wtetc=_3e4fdafded4b4dd3a8c4e8c409ec3c18_3706_CMhpe4zhoSdipKEXKABEnw==_c4d4fdde10ba638089329d49d6865591_ftXpWwFLrJ9Y4PkLXMxIzw==_2c39367707dadeeb4fc1f2999dfbbfe2_NKmmAwC4ECVBqsOpiQ65Rg==_dcfd4c0b123dad164c9a9b071baebebe_37_0Q5GW0rmiDcsE+1vFitIyA==_621caeca95224ae897509bfd15ff9118_NKmmAwC4ECVBqsOpiQ65Rg==_dcfd4c0b123dad164c9a9b071baebebe_安联附加安心常伴少儿重大疾病保险_1_1658476220933_s1nzYAiqTh2mjdn9AliiCggxUxDYVvw2").toUpperCase());
        });
    }


}
