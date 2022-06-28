package com.test;

import cn.hutool.core.io.FileUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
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


//        peopleList.add(People.builder().setIdMd5("f4ad0fa9c8239b8fb6221a72b39fe6b4").setNameMd5("447bbd3b4c2cca43ef08b8de8cf26d65").setPhoneMd5("7404ffef04d569619d82c25c9d284981").setBirthday("1962/03/05").setInsureProvince("51").setSex("0"));
//        peopleList.add(People.builder().setIdMd5("dfc2770bad6c2f1f09dd27dedf34c1b0").setNameMd5("169d6c8645a533568ff88745921b998c").setPhoneMd5("64997cef45969defbe3705135a69bcc6").setBirthday("1988/06/22").setInsureProvince("11").setSex("1"));
//        peopleList.add(People.builder().setIdMd5("c15da147ca9a873517d154623b53dfca").setNameMd5("169d6c8645a533568ff88745921b998c").setPhoneMd5("64997cef45969defbe3705135a69bcc6").setBirthday("1988/06/22").setInsureProvince("11").setSex("1"));
//        peopleList.add(People.builder().setIdMd5("18e639fa4cd6ca3246566ab6a95a44c0").setNameMd5("169d6c8645a533568ff88745921b998c").setPhoneMd5("64997cef45969defbe3705135a69bcc6").setBirthday("1988/06/22").setInsureProvince("11").setSex("1"));
//        peopleList.add(People.builder().setIdMd5("63e1a8b9aaad69638787c9c0903c7536").setNameMd5("169d6c8645a533568ff88745921b998c").setPhoneMd5("64997cef45969defbe3705135a69bcc6").setBirthday("1988/06/22").setInsureProvince("11").setSex("1"));

//        peopleList.add(People.builder().setName("熊影").setIdCard("522422199503216845")
//                .setIdCard(MD5.create().digestHex("522422199503216845")).setNameMd5(MD5.create().digestHex("熊影")).setPhoneMd5("5b7020562a2da1ae28a0e3c7c7a8d44e").setBirthday("1991/01/01").setInsureProvince("34").setSex("0"));


//        peopleList.add(People.builder().setName("王河南").setIdCard("440303199003072631")
//                .setIdMd5(MD5.create().digestHex("440303199003072631")).setNameMd5(MD5.create().digestHex("王河南")).setPhoneMd5("5b7020562a2da1ae28a0e3c7c7a8d44e").setBirthday("1991/01/01").setInsureProvince("41").setSex("0"));
//
//       peopleList.add(People.builder().setName("张福建").setIdCard("350102199003077679")
//                .setIdMd5(MD5.create().digestHex("350102199003077679")).setNameMd5(MD5.create().digestHex("张福建")).setPhoneMd5("5b7020562a2da1ae28a0e3c7c7a8d44e").setBirthday("1991/01/01").setInsureProvince("22").setSex("0"));
//
//       peopleList.add(People.builder().setName("张福建").setIdCard("350102199003077679")
//                .setIdMd5(MD5.create().digestHex("350102199003077679")).setNameMd5(MD5.create().digestHex("张福建")).setPhoneMd5("5b7020562a2da1ae28a0e3c7c7a8d44e").setBirthday("1991/01/01").setInsureProvince("35").setSex("0"));

//

//        peopleList.add(People.builder().setIdMd5("435a3c4c4ee9d6cdba22bf1f30a7f336").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("34347c343003e57232a5d21f14fe399e").setBirthday("1992/08/25").setInsureProvince("51").setSex("0"));
//        peopleList.add(People.builder().setQueryTime("2017/01/01").setIdMd5("720e59eea926547afcece9e03966a7b6").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("a4d9e6bc74ce1bfdff66ce7da854791d").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));
//        peopleList.add(People.builder().setIdMd5("ce8ecb80b0268f91ae0b981dd0e8e46a").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("a4d9e6bc74ce1bfdff66ce7da854791d").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));
//        peopleList.add(People.builder().setIdMd5("1b0b0dbf7650414b7117fcaadce9ddad").setNameMd5("36c942351ec9cc3ad124e288a5c9cf0b").setPhoneMd5("36c942351ec9cc3ad124e288a5c9cf0b").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));
//


        peopleList.add(People.builder().name("张晓飞").idCard("413026199503180933").phone("15201243425")
                .idMd5(MD5.create().digestHex("413026199503180933")).nameMd5(MD5.create().digestHex("张晓飞")).phoneMd5(MD5.create().digestHex("15201243425"))
                .birthday("1995/03/18").insureProvince("41").sex("1").build());


        peopleList.add(People.builder().name("杜兰柯").idCard("412822198706103471").phone("15201348597")
                .idMd5(MD5.create().digestHex("412822198706103471")).nameMd5(MD5.create().digestHex("杜兰柯")).phoneMd5(MD5.create().digestHex("15201348597"))
                .birthday("1987/06/10").insureProvince("41").sex("1").build());


//        Company company =CompanyData.buildCompany("lecheng", "test","PA003001");
//        Company company =CompanyData.buildCompany("hengqin", "prod","CI003001");
//        Company company =CompanyData.buildCompany("xinmei", "test","L003001");
//        Company company =CompanyData.buildCompany("tongfang", "prod","L003001");
//        Company company =CompanyData.buildCompany("changcheng", "test","PA003002");
//        Company company =CompanyData.buildCompany("guangfa", "test","PA002001");
//        Company company =CompanyData.buildCompany("aixin", "prod","L002001");
        Company company =CompanyData.buildCompany("guolian", "prod","L002001");


        String Url =  CompanyData.getUrl(company,"prod");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);

//            jsonObject.putOpt("idMd5", "f8506153e5b377ed223e5b262c751c4e");
            jsonObject.putOpt("idMd5", people.getIdMd5());
            jsonObject.putOpt("phoneMd5", people.getPhoneMd5());
            jsonObject.putOpt("nameMd5", people.getNameMd5());
            jsonObject.putOpt("timestamp", System.currentTimeMillis());

            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(),aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(),aesKey));
                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(),aesKey));
//                jsonObject.putOpt("aesVersion", "v1");
            } catch (Exception e) {
                e.printStackTrace();
            }

            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "bee0001");
//            jsonObject.putOpt("authorAgreementUrl", "https://mpcoss-int.ygibao.com/mpc-doc-manage/fileApi/authAgreementDownload?orderNo=O1481878273135800001");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());
            jsonObject.putOpt("queryTime", people.getQueryTime());
//            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");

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
                    curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(),StandardCharsets.UTF_8.name())).append("&");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }

            String curStr = "-d'" + curlBuilder.substring(0,curlBuilder.length() - 1) + "'";


            System.out.println("curl -k " + curStr + " " + Url + "/Base");
            System.out.println("--------------------");

//            params.add(jsonObject);


        });

//        System.out.println(params);
    }


}
