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


        peopleList.add(new People().setIdMd5("435a3c4c4ee9d6cdba22bf1f30a7f336").setNameMd5("07bef03b6b09a8a9988dd9af256d3b6c")
                .setPhoneMd5("29a12a2e478b37499fff09313be5cb2e").setBirthday("1985/09/23").setInsureProvince("35").setQueryTime("2019/10/20").setSex("0"));



        Company company =CompanyData.buildCompany("xys", "test","PA002001");



        String Url =  CompanyData.getUrl(company,company.getEnv());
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
            jsonObject.putOpt("productName", "bee0001");
            jsonObject.putOpt("productCode", "bee0001");
            jsonObject.putOpt("authorAgreementUrl", "https://test-yxz.bee-tech.cn");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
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


            StringBuilder curlBuilder = new StringBuilder();

            for (Object key : jsonObject.keySet()) {
                    curlBuilder.append(key).append("=").append(jsonObject.get(key)).append("&");
            }

            String curStr = "-d'" + curlBuilder.substring(0,curlBuilder.length() - 1) + "'";

            String result = "-d'idMd5=" + people.getIdMd5() + "&phoneMd5=" + people.getPhoneMd5() + "&nameMd5=" + people.getNameMd5() + "&timestamp=" + people.getTimestamp() + "&digest=" + signByMd5 + "&reqSerialNo=" + serialNo + "&sex=" + people.getSex() + "&birthday=" + people.getBirthday() + "&queryTime=" + people.getQueryTime() + "&insureProvince=" + people.getInsureProvince() + "'";
            System.out.println("curl " + curStr + " " + Url);
            System.out.println("--------------------");

//            params.add(jsonObject);


        });


//        System.out.println(params);
    }


}
