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

// peopleList.add(new People().setIdMd5("b9ccfe08aef3ed2322dcc51dfdd95c18").setNameMd5("d9f95e9662baf97c1ef7df013f933aa3").setPhoneMd5("44c3fd542d9aa6173f07408695e49478").setBirthday("1982/11/14").setInsureProvince("32").setSex("0"));
// peopleList.add(new People().setIdMd5("298042d336cdec3fab606282ff3c301a").setNameMd5("4879a186e358e0ecbb3b14e477079b81").setPhoneMd5("af80fce09a1f4b139606f17a7c993379").setBirthday("1994/02/12").setInsureProvince("11").setSex("1"));
// peopleList.add(new People().setIdMd5("79091f90089b4ec46f353ec401a41aa3").setNameMd5("b188b594eb9a2edba7c78f835bb46e02").setPhoneMd5("34c78a58b001c11f45ff37fd120a3c5c").setBirthday("1983/02/13").setInsureProvince("33").setSex("1"));
// peopleList.add(new People().setIdMd5("6c5c63e99c11979febe82824236d88cf").setNameMd5("534fb872845b058832c65338efb25bb6").setPhoneMd5("657fc4bb5466ba5df912bdc8a5961460").setBirthday("2021/01/12").setInsureProvince("21").setSex("1"));
// peopleList.add(new People().setIdMd5("298042d336cdec3fab606282ff3c301a").setNameMd5("4879a186e358e0ecbb3b14e477079b81").setPhoneMd5("af80fce09a1f4b139606f17a7c993379").setBirthday("1994/02/12").setInsureProvince("11").setSex("1"));
// peopleList.add(new People().setIdMd5("742d5c72bc5b1c15a289ccb1f35298af").setNameMd5("3f3a3a8c779bfc79b465af821e252840").setPhoneMd5("13dfd52c556593914d3d3e783f748e17").setBirthday("1965/11/28").setInsureProvince("21").setSex("0"));
// peopleList.add(new People().setIdMd5("4796fd30764ba1ec8a578c66f28fea73").setNameMd5("3c3d2d46f8886e97a3509ee59a352a07").setPhoneMd5("62adcea612a7b99c9adad18c717f20bf").setBirthday("1981/01/15").setInsureProvince("11").setSex("1"));
// peopleList.add(new People().setIdMd5(AesCBCUtils.encryptCbc("513723197607166961",aesKey,iv)).
//         setNameMd5(AesCBCUtils.encryptCbc("张小翠",aesKey,iv)).
//         setPhoneMd5(AesCBCUtils.encryptCbc("15201244517",aesKey,iv)).setBirthday("1981/01/15").setInsureProvince("35").setSex("1"));
 peopleList.add(new People().setIdMd5("0003e2893cfce5fcdb812abe09a3cf62").setNameMd5("0003e2893cfce5fcdb812abe09a3cf62").setPhoneMd5("0003e2893cfce5fcdb812abe09a3cf62").setBirthday("1981/01/15").setInsureProvince("11").setSex("1"));
// peopleList.add(new People().setIdMd5("4796fd30764ba1ec8a578c66f28fea73").setNameMd5("3c3d2d46f8886e97a3509ee59a352a07").setPhoneMd5("62adcea612a7b99c9adad18c717f20bf").setBirthday("1981/01/15").setInsureProvince("11").setSex("1"));


        Company company =CompanyData.buildCompany("xys", "dev","PA002001");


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
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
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
