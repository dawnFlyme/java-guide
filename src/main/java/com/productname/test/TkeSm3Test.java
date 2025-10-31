package com.productname.test;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.encrypt.Sm3Util;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import org.apache.commons.codec.digest.DigestUtils;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TkeSm3Test {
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





        /**
         * 张十八 152222199804019087
         * 张十七 152222199704017260
         * 张十六 152222199604010627
         */
        peopleList.add(People.builder()
                .name("张十八").idCard("152222199804019087").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

        peopleList.add(People.builder()
                .name("张十七").idCard("152222199704017260").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1953/03/18").insureProvince("37").insureCity("4205").sex("1").build());

       peopleList.add(People.builder()
                .name("蜂测壹").idCard("251881199608229058").phone("15201243425")
                .birthday("1953/03/18").insureProvince("37").insureCity("4205").sex("1").build());

        Company company = CompanyData.buildCompany("平安科技", "test", "A001001");

        String Url = CompanyData.getUrl(company, "test");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);

//            jsonObject.putOpt("modelNumber", "L,CI");


            JSONObject insure1 = new JSONObject();
            insure1.putOpt("insuranceCode","001");
            insure1.putOpt("productNumber","8");

            JSONObject insure2 = new JSONObject();
            insure2.putOpt("insuranceCode","002");
            insure2.putOpt("productNumber","2");

            List objects = Lists.newArrayList();

            objects.add(insure1);
            objects.add(insure2);


            System.out.println(JacksonUtil.toJsonStr(objects));

            jsonObject.putOpt("insuranceInfo", JacksonUtil.toJsonStr(objects));


            jsonObject.putOpt("needDetail", "1");
//            jsonObject.putOpt("async", "1");
            jsonObject.putOpt("idSm3", SmUtil.sm3().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameSm3", SmUtil.sm3().digestHex(people.getName()));
            jsonObject.putOpt("phoneSm3", SmUtil.sm3().digestHex(people.getPhone()));

            jsonObject.putOpt("timestamp", System.currentTimeMillis());



            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "beetest");
            jsonObject.putOpt("channelName", "bee");
            jsonObject.putOpt("partnerCode", "WeChat");
//            jsonObject.putOpt("authorAgreementCode", "SR2023010915364395796127");
//            jsonObject.putOpt("authorContent", "本人授权个人信息查询");
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
//            jsonObject.putOpt("authorAgreementUrl", "P6pNY6uPotONTqjGZ9aWGV9Rwz3acheir73B0kApqoZaveExhpZNRnO5uMIMc5APyJI6kLke8JS6fVrHhIP7ETCxEgOLekuOm1tJTKXb4ZBlDQ/azfxTteLNGZIZsxNNr4hH3UCACvdBFLh4r//J7skKOyT5AAp2i7eaUugp53mG631IjPULO0ZjxEkDxDKBo/AQyjTYrwLlMcbfovHN9iEoy19wv3IlT3x8cZwFIn50Xzd+UzFySUTMpIP70ZLgF/v63ENkfNXToOaFL/HIx2qAFrio/O3hM+En77G/0frDS6YEK1c8BCxXK40F2W1HQZWkZjTVqpX6qh8hgpMHVaNpBYawsYY+ecGLUZusDZNQWN/LKlX00YTWivsejH4TuaZV9TZBmDkCZ5fzj9tX4lNg5lfWCOhELup7c9nHirvugcvly8rj5p3Be1uvZIVyJ9XbVfVBKVMaHyMqrS5G5Ehg5Zw5mBx64ikx344FhryswWQmriywTVka6bcWKc9bKLEp999rv8vmobKDW7vlZtsn3l1bPV90WlPAgeCaJQRPhfNytPpnRs59IDFclN9Jy/MJ7QUNr06Z8zat57IQtSXEMcJcqNQqTtvPhZ8DFJRC/dwC85NZsaBmwK6OZp0nkf8Xoc+i2vqkIRTrBFBCVLBAVJlZ6jYD7hB3QjPUPLg=");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());
            jsonObject.putOpt("insurePolicy","999999999999.333");

            StringBuilder stringBuilder = new StringBuilder();
            Object[] arr = jsonObject.keySet().toArray();
            Arrays.sort(arr);
            for (Object key : arr) {
                if (jsonObject.get(key) != null && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                    if (key.equals("insurePolicy")) {
                        stringBuilder.append(jsonObject.getBigDecimal((String) key).toPlainString()).append("_");
                    }else{
                        stringBuilder.append(jsonObject.get(key)).append("_");
                    }                }
            }
            System.out.println(jsonObject.getBigDecimal("insurePolicy").toPlainString());
            stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());
            String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();


            System.out.println(stringBuilder);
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
