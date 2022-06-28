package com.test;

import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.encrypt.Sm4Util;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChinaLifeTest {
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





        peopleList.add(People.builder().name("张晓飞").idCard("413026199503180933").phone("15201243425")
                .idMd5(MD5.create().digestHex("413026199503180933")).nameMd5(MD5.create().digestHex("张晓飞")).phoneMd5(MD5.create().digestHex("15201243425"))
                .birthday("1995/03/18").insureProvince("41").sex("1").build());



        Company company =CompanyData.buildCompany("chinalife", "test","CI003001");


        String Url =  CompanyData.getUrl(company,"dev");
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);
            jsonObject.putOpt("idMd5", people.getIdMd5());
            jsonObject.putOpt("phoneMd5", people.getPhoneMd5());
            jsonObject.putOpt("nameMd5", people.getNameMd5());
            jsonObject.putOpt("timestamp", System.currentTimeMillis());

            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(),aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(),aesKey));
                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(),aesKey));
            } catch (Exception e) {
                e.printStackTrace();
            }

            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "bee0001");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());
            jsonObject.putOpt("queryTime", people.getQueryTime());
            jsonObject.putOpt("authorContent", "授权条款 本人授权贵公司就保险事宜，可以向相关单位、组织和个人调查、索取、检阅与我本人有关的全部信息(包括但 不限于投保、承保、理赔、医疗、财务信息等);贵公司及与其具有必要合作关系的机构可对上述信息进行合理的使用。 为确保信息安全，保险公司及其合作机构应采取有效措施并承担保密义务。");
            jsonObject.putOpt("productNumber", "TKE3011,TKE5001");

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


            String sm4Key = "E259FBF83B2BF95CC5F0015DA2CB75BB";


            String encryptEcb = Sm4Util.encryptECB(sm4Key, jsonObject.toString());


            System.out.println(encryptEcb);

        });

    }


}
