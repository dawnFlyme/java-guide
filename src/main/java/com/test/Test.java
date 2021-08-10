package com.test;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.test.multiple_v001002.MultipleV001002Data;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        generatedigest();
    }

    public static void generatedigest() {


        List<People> peopleList = new ArrayList<>();
        JSONArray params = new JSONArray();


//        peopleList = MultipleV001002Data.peopleList;


        peopleList.add(new People().setIdMd5("be7ff10557c202161ba3fcb11a380336").setNameMd5("96b14df429691234c431339592a61fd8")
                .setPhoneMd5("20f3be0508e9a6b445dbd961f1d1bb1c").setBirthday("1975/06/29").setInsureProvince("44").setQueryTime("2019/11/28").setSex("1"));




        Company company =CompanyData.buildCompany("hengan", "test","MULTIPLE_LPCM");



        String Url =  CompanyData.getUrl(company);
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);
            jsonObject.putOpt("idMd5", people.getIdMd5());
            jsonObject.putOpt("phoneMd5", people.getPhoneMd5());
            jsonObject.putOpt("nameMd5", people.getNameMd5());
            jsonObject.putOpt("timestamp", people.getTimestamp());
            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("queryTime", people.getQueryTime());
            StringBuilder stringBuilder = new StringBuilder();
            Object[] arr = jsonObject.keySet().toArray();
            Arrays.sort(arr);
            for (Object key : arr) {
                if (jsonObject.get(key) != null && !"timestamp".equals(key)) {
                    stringBuilder.append(jsonObject.get(key)).append("_");
                }
            }
            stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());
            String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

            jsonObject.putOpt("digest", signByMd5);

            String result2 = "idMd5:" + people.getIdMd5() + "\n" +
                    "phoneMd5:" + people.getPhoneMd5() + "\n" +
                    "nameMd5:" + people.getNameMd5() + "\n" +
                    "timestamp:" + people.getTimestamp() + "\n" +
                    "digest:" + signByMd5 + "\n" +
                    "reqSerialNo:" + serialNo + "\n" +
                    "sex:" + people.getSex() + "\n" +
                    "birthday:" + people.getBirthday() + "\n" +
                    "insureProvince:" + people.getInsureProvince() + "\n" +
                    "queryTime:" + people.getQueryTime() + "";
            System.out.println(result2);
            System.out.println("--------------------");

            String result = "-d'idMd5=" + people.getIdMd5() + "&phoneMd5=" + people.getPhoneMd5() + "&nameMd5=" + people.getNameMd5() + "&timestamp=" + people.getTimestamp() + "&digest=" + signByMd5 + "&reqSerialNo=" + serialNo + "&sex=" + people.getSex() + "&birthday=" + people.getBirthday() + "&queryTime=" + people.getQueryTime() + "&insureProvince=" + people.getInsureProvince() + "'";
            System.out.println("curl " + result + " " + Url);
            System.out.println("--------------------");

//            params.add(jsonObject);


        });


//        System.out.println(params);
    }


}
