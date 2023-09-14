package com.productname.test;

import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TkeTest {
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


//        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";
//        String aesKey = "a24RE6K_6TbUvJRe";
        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";
        String iv = "lN3M+mN5iFg4yAg=";





//
//        peopleList.add(People.builder()
//                .name("张晓飞").idCard("413026199503180933").phone("15201243425")
//                .birthday("1994/03/18").insureProvince("22").sex("1").build());
//
//        peopleList.add(People.builder()
//                .name("周调吉").idCard("22010519760728141X").phone("15201243425")
//                .birthday("1994/03/18").insureProvince("11").sex("1").build());
//

        peopleList.add(People.builder().name("张福建").idCard("350102199003077679")
               .phone("15201243421").birthday("1991/01/01").insureProvince("35").insureCity("3501").sex("0").build());


//        peopleList.add(People.builder().name("杜兰柯").idCard("412822198706103471").phone("15201348597")
//                .idMd5(MD5.create().digestHex("412822198706103471")).nameMd5(MD5.create().digestHex("杜兰柯")).phoneMd5(MD5.create().digestHex("15201348597"))
//                .birthday("1987/06/10").insureProvince("41").sex("1").build());


        Company company = CompanyData.buildCompany("taipingcai", "test", "A001001");


        String Url = CompanyData.getUrl(company, "test");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);

            jsonObject.putOpt("modelNumber", "M");
            jsonObject.putOpt("idMd5", MD5.create().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameMd5", MD5.create().digestHex(people.getName()));
            jsonObject.putOpt("phoneMd5", MD5.create().digestHex(people.getPhone()));


//            jsonObject.putOpt("insuredIdMd5", MD5.create().digestHex(people.getInsuredIdCard()));
//            jsonObject.putOpt("insuredNameMd5", MD5.create().digestHex(people.getInsuredName()));
//            jsonObject.putOpt("insuredPhoneMd5", MD5.create().digestHex(people.getInsuredPhone()));


            jsonObject.putOpt("timestamp", System.currentTimeMillis());

            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(), aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(), aesKey));
                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(), aesKey));


//                jsonObject.putOpt("insuredIdAes", AesUtils.encrypt(people.getInsuredIdCard(), aesKey));
//                jsonObject.putOpt("insuredNameAes", AesUtils.encrypt(people.getInsuredName(), aesKey));
//                jsonObject.putOpt("insuredPhoneAes", AesUtils.encrypt(people.getInsuredPhone(), aesKey));

//                jsonObject.putOpt("aesVersion", "v1");
            } catch (Exception ignored) {

            }

            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "bee001");
            jsonObject.putOpt("channelName", "bee");
//            jsonObject.putOpt("authorAgreementCode", "SR2023010915364395796127");
//            jsonObject.putOpt("authorContent", "本人授权个人信息查询");
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());
//            jsonObject.putOpt("queryTime", people.getQueryTime());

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

//        System.out.println(params);
    }


}
