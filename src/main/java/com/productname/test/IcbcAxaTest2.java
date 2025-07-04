package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.encrypt.IcbcSm4Util;
import com.encrypt.Sm4Util;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IcbcAxaTest2 {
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
                .name("张十八").idCard("152222199804019087").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

     peopleList.add(People.builder()
                .name("善敏敏").idCard("420101196703203320").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

     peopleList.add(People.builder()
                .name("赵卫民").idCard("420101199505158761").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

     peopleList.add(People.builder()
                .name("邓晓").idCard("420101199603137681").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());

        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1953/03/18").insureProvince("11").sex("1").build());


        Company company = CompanyData.buildCompany("工银安盛", "test", "A001001");


        String Url = CompanyData.getUrl(company, "test") + "/Base";

        String sm4Key = "675c4bf02ec8f0769105c01712e70494";

        //prod
//        String sm4Key = "68f92f1c47debdc2c8e356f6d1c409aa";


        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);
            jsonObject.putOpt("modelNumber", "CI");

            jsonObject.putOpt("idMd5", MD5.create().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameMd5", MD5.create().digestHex(people.getName()));
            jsonObject.putOpt("phoneMd5", MD5.create().digestHex(people.getPhone()));

            jsonObject.putOpt("timestamp", System.currentTimeMillis());


            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "DCU");
            jsonObject.putOpt("productCode", "bee001");
            jsonObject.putOpt("channelName", "bee");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("authorAgreementUrl", "https://yxz.bee-tech.cn/static-oss/oss/region/za/object/location/tke/icbc-axa/pdf/20250317/LN166105918P000002568831941546932220071.pdf?md5=C1LSRFGr0yT9x2JK5Ydg7A&expires=2057563598");
//            jsonObject.putOpt("authorAgreementCode", "SR2023010915364395796127");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());


            jsonObject.remove("digest");




            System.out.println(jsonObject.toStringPretty());


            String encryptEcb = null;
            try {
                encryptEcb = IcbcSm4Util.encryptSM4(sm4Key, jsonObject.toString());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }


            System.out.println(encryptEcb);
        });

        System.out.println(Url);

    }




}
