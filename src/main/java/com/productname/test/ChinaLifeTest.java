package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.encrypt.Sm4Util;
import org.apache.commons.codec.digest.DigestUtils;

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


        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";
//        String aesKey = "a24RE6K_6TbUvJRe";
//        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";

        peopleList.add(People.builder()
                .name("张晓飞").idCard("413026199503180933").phone("15201243425")
                .birthday("1994/03/18").insureProvince("11").sex("1").build());

        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1953/03/18").insureProvince("50").sex("1").build());

        peopleList.add(People.builder()
                .name("曾明").idCard("320124197212073221").phone("13913361408")
                .birthday("1972/12/07").insureProvince("32").sex("1").build());


        Company company = CompanyData.buildCompany("中国人寿", "prod", "A001001");


        String Url = CompanyData.getUrl(company, "prod");

        String str = "authorContent=本人同意中国人寿保险股份有限公司向医疗机构、行政司法机关、单位和个人检索、调阅、摘抄、复印或其他方式获取任何本人或被保险人与投保申请相关的资料。\n" +
                "本人谨此授权凡知道或拥有任何有关本人健康及其他情况的任何医疗机构、行政司法机关、单位或个人，均可将有关资料提供给中国人寿保险股份有限公司。本人愿意承担由此产生的一切\n" +
                "法律责任，此授权书的影印本也同样有效。, insureProvince=41, birthday=1978/03/01, phoneMd5=21374029efb93523404d7084\n" +
                "1b1565e2, effectiveTime=2022/09/10, occupationName=, channel=1, reqSerialNo=0, productName=SR8, nameMd5=468ef74fd5f2c2a6f78b65b62e7e588c, idMd5=9ec8afa8c77005b54d831\n" +
                "76f41e9ee61, digest=A178951B96B6232CCB7D0343A645E1FD, insurePolicy=0.0, timestamp=1656984608229, occupationGrade=1," +
                ", sex=1, productNumber=TKE3011, securityYearsLimit=0, productCode=, payYearsLimit=0, channelName=个险业务";


        str = "authorContent=本人同意中国人寿保险股份有限公司向医疗机构、行政司法机关、单位和个人检索、调阅、摘抄、复印或其他方式获取任何本人或被保险人与投保申请相关的资料。本人谨此授权凡知道或拥有任何有关本人健康及其他情况的任何医疗机构、行政司法机关、单位或个人，均可将有关资料提供给中国人寿保险股份有限公司。本人愿意承担由此产生的一切法律责任，此授权书的影印本也同样有效。;insureProvince=35;birthday=1972/03/11;" +
                "idAes=BKNo1ow30NOEZ5eBovlY2eP5+5mEV0x7Vd2Flv6Ix7k=;phoneMd5=3b5545235b88c2f200a3cca7c230f606;effectiveTime=2022/08/20;occupationName=;channel=1;reqSerialNo=0;productName=SR8;nameMd5=111a8cb44a09ec84ebe5df7a4240af99;idMd5=5c9a1ed7b60b4fdb2bf3009f3b03b9ca;digest=DCB72B928450601F7DF11117BB03C246;insurePolicy=0.0;insureCity=3500;timestamp=1661168820342;occupationGrade=1;nameAes=osLk+pDw1klNQGD/PQIg3Q==;sex=1;productNumber=TKE3011;securityYearsLimit=0;productCode=;phoneAes=Jxpz+4HIz79HTgaLNbrgmQ==;payYearsLimit=0;channelName=个险业务;authorAgreementUrl=https://yxz.bee-tech.cn/static-oss/oss/region/za/object/location/tke/chinalife/pdf/20220822/7fafa035e0a74e1db9a7460c797a4847.pdf?md5=YOsFB3i9SU8iPo2okmQtdA&expires=1976528820;";


//        String[] split = str.split(";");
//        for (String s : split) {
//            String[] split1 = s.split("=");
//            if (split1.length > 1) {
//                jsonObject.putOpt(split1[0], split1[1]);
//            }else {
//                jsonObject.putOpt(split1[0], "");
//            }
//        }
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);


            jsonObject.putOpt("idMd5", MD5.create().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameMd5", MD5.create().digestHex(people.getName()));
            jsonObject.putOpt("phoneMd5", MD5.create().digestHex(people.getPhone()));
            jsonObject.putOpt("timestamp", System.currentTimeMillis());

            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(), aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(), aesKey));
                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(), aesKey));
            } catch (Exception ignored) {

            }

            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "bee001");
            jsonObject.putOpt("channelName", "bee");
//            jsonObject.putOpt("authorContent", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
            jsonObject.putOpt("authorAgreementUrl", "https://yxz.bee-tech.cn/static-oss/oss/region/za/object/location/tke/chinalife/pdf/20260410/4194ec3bed2049a5b645f9379735c8df.pdf?md5=RO_N37xQgcWCi-kjj3Yh3Q&expires=2091170096");
            jsonObject.putOpt("occupationName", "police");
            jsonObject.putOpt("occupationGrade", "6");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());


            jsonObject.remove("digest");


            jsonObject.putOpt("productNumber", "TKE3011");


            List<String> unSin = new ArrayList<>();

            unSin.add("socialIdentity");
            unSin.add("insurePolicy");
            unSin.add("productCode");
            unSin.add("occupationName");
            unSin.add("securityYearsLimit");
            unSin.add("payYearsLimit");
            unSin.add("authorAgreementFile");
            unSin.add("timestamp");

            StringBuilder stringBuilder = new StringBuilder();
            Object[] arr = jsonObject.keySet().toArray();
            Arrays.sort(arr);
            for (Object key : arr) {
                if (StrUtil.isNotBlank(jsonObject.getStr((String) key)) && !unSin.contains(key)) {
                    System.out.println(key);
                    stringBuilder.append(jsonObject.get(key)).append("_");
                }
            }
            stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());


            String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

            jsonObject.putOpt("digest", signByMd5);

            System.out.println(jsonObject.toStringPretty());

//            String sm4Key = "E259FBF83B2BF95CC5F0015DA2CB75BB";

            //prod
        String sm4Key = "DC29886F96FFA3DF2786F18166958EF5";


            String encryptEcb = Sm4Util.encryptECB(sm4Key, jsonObject.toString());


            System.out.println(encryptEcb);
        });

    }


}
