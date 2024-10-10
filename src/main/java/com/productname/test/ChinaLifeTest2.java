package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.encrypt.Sm3Util;
import com.encrypt.Sm4Util;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChinaLifeTest2 {
    public static void main(String[] args) {

        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        List<People> peopleList = new ArrayList<>();


//        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";
        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";

        peopleList.add(People.builder()
                .name("张晓飞").idCard("413026199503180933").phone("15201243425")
                .birthday("1994/03/18").insureProvince("11").sex("1").build());

        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1951/03/18").insureProvince("11").insureCity("3713").sex("1").build());



        Company company = CompanyData.buildCompany("中国人寿", "test", "A001001");


        String Url = CompanyData.getUrl(company, "test");

        String sm4Key = "E259FBF83B2BF95CC5F0015DA2CB75BB";

        //prod
//        String sm4Key = "DC29886F96FFA3DF2786F18166958EF5";




        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);


            jsonObject.putOpt("idSm3", SmUtil.sm3().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameSm3", SmUtil.sm3().digestHex(people.getName()));
            jsonObject.putOpt("phoneSm3", SmUtil.sm3().digestHex(people.getPhone()));
            jsonObject.putOpt("timestamp", System.currentTimeMillis());

            try {
                jsonObject.putOpt("idSm4", Sm4Util.encryptECB(sm4Key,people.getIdCard()));
                jsonObject.putOpt("nameSm4", Sm4Util.encryptECB(sm4Key,people.getName()));
                jsonObject.putOpt("phoneSm4", Sm4Util.encryptECB(sm4Key,people.getPhone()));
            } catch (Exception ignored) {
                  ignored.printStackTrace();
            }

            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "DCU");
            jsonObject.putOpt("productCode", "bee001");
            jsonObject.putOpt("channelName", "bee");
            jsonObject.putOpt("authorContent", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());


            jsonObject.remove("digest");


//            jsonObject.putOpt("productNumber", "TKE3011");
            jsonObject.putOpt("productNumber", "TKE5001");


            StringBuilder stringBuilder = new StringBuilder();
            Object[] arr = jsonObject.keySet().toArray();
            Arrays.sort(arr);
            for (Object key : arr) {
                if (StrUtil.isNotBlank(jsonObject.getStr((String) key))) {
                    System.out.println(key);
                    stringBuilder.append(jsonObject.get(key)).append("_");
                }
            }
            stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());


            String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

            jsonObject.putOpt("digest", signByMd5);

            System.out.println(jsonObject.toStringPretty());


            String encryptEcb = Sm4Util.encryptECB(sm4Key, jsonObject.toString());


            System.out.println(encryptEcb);
        });

    }


}
