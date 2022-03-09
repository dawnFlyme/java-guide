package com.test;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.aes.AesCBCUtils;
import com.test.multiple_v001002.MultipleV001002Data;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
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




        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";
        String iv = "lN3M+mN5iFg4yAg=";


//        peopleList.add(new People().setIdMd5("f4ad0fa9c8239b8fb6221a72b39fe6b4").setNameMd5("447bbd3b4c2cca43ef08b8de8cf26d65").setPhoneMd5("7404ffef04d569619d82c25c9d284981").setBirthday("1962/03/05").setInsureProvince("51").setSex("0"));
        peopleList.add(new People().setIdMd5("3ddd444d888b5ac9d92e120908458fe7").setNameMd5("169d6c8645a533568ff88745921b998c").setPhoneMd5("64997cef45969defbe3705135a69bcc6").setBirthday("1988/06/22").setInsureProvince("51").setSex("1"));
//        peopleList.add(new People().setIdMd5("c064e1c66786a608a9810e8861ee989a").setNameMd5("c4c367423c1cabb47b8be4cd7a18b466").setPhoneMd5("5b7020562a2da1ae28a0e3c7c7a8d44e").setBirthday("1991/01/01").setInsureProvince("22").setSex("0"));
//        peopleList.add(new People().setIdMd5("65fda31cdfb121b1502b814b162cf0c9").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("a4d9e6bc74ce1bfdff66ce7da854791d").setBirthday("1992/08/25").setInsureProvince("51").setSex("0"));
//        peopleList.add(new People().setQueryTime("2017/01/01").setIdMd5("720e59eea926547afcece9e03966a7b6").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("a4d9e6bc74ce1bfdff66ce7da854791d").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));
//        peopleList.add(new People().setIdMd5("ce8ecb80b0268f91ae0b981dd0e8e46a").setNameMd5("82fc070c536452c2ffe9f6963e22e7c7").setPhoneMd5("a4d9e6bc74ce1bfdff66ce7da854791d").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));
//        peopleList.add(new People().setIdMd5("1b0b0dbf7650414b7117fcaadce9ddad").setNameMd5("36c942351ec9cc3ad124e288a5c9cf0b").setPhoneMd5("36c942351ec9cc3ad124e288a5c9cf0b").setBirthday("1992/08/25").setInsureProvince("41").setSex("0"));



        Company company =CompanyData.buildCompany("bee", "test","OP002001");


        String Url =  CompanyData.getUrl(company,"test");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);
//            jsonObject.putOpt("authorAgreementFile", file);
            jsonObject.putOpt("idMd5", people.getIdMd5());
            jsonObject.putOpt("phoneMd5", people.getPhoneMd5());
            jsonObject.putOpt("nameMd5", people.getNameMd5());
            jsonObject.putOpt("timestamp", people.getTimestamp());
            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "bee0001");
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
//            jsonObject.putOpt("authorAgreementUrl", "https://mpcoss-int.ygibao.com/mpc-doc-manage/fileApi/authAgreementDownload?orderNo=O1481878273135800001");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("queryTime", people.getQueryTime());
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


            System.out.println("curl " + curStr + " " + Url + "/Base");
            System.out.println("--------------------");

//            params.add(jsonObject);


        });

//        System.out.println(params);
    }


}
