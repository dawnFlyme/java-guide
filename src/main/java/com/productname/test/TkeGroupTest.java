package com.productname.test;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;

import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.encrypt.AesUtils;
import com.util.JacksonUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TkeGroupTest {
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


        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";

//        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";

//        String aesKey = "a24RE6K_6TbUvJRe";
//        String aesKey = "fq4Swlq_sTkvmZYJ";


        /**
         * 张十八 152222199804019087
         * 张十七 152222199704017260
         * 张十六 152222199604010627
         */
//        peopleList.add(People.builder()
//                .name("张十八").idCard("152222199804019087").phone("15201243425")
//                .birthday("1953/03/18").insureProvince("21").insureCity("3707").sex("1").build());
//
//        peopleList.add(People.builder()
//                .name("张十七").idCard("152222199704017260").phone("15201243425")
//                .birthday("1953/03/18").insureProvince("50").insureCity("3707").sex("1").build());
//
//
//        peopleList.add(People.builder()
//                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
//                .birthday("1913/03/18").insureProvince("35").insureCity("3707").sex("1").build());
//
//
//        peopleList.add(People.builder()
//                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
//                .birthday("1913/03/18").insureProvince("35").insureCity("3707").sex("1").build());
//
//
//
//
//        peopleList.add(People.builder()
//                .name("单珊").idCard("321084194506061672").phone("18331960177")
//                .birthday("1953/03/18").insureProvince("37").insureCity("3707").sex("1").build());
//



        peopleList.add(People.builder()
                .name("42068319891009341X").idCard("42068319891009341X").phone("18331960177")
                .birthday("1953/03/18").insureProvince("37").insureCity("3707").sex("1").build());



        Company company = CompanyData.buildCompany("北京一蜂科技", "prod", "G001001");

        String Url = CompanyData.getUrl(company, "prod");

        List<JSONObject> jsonObjects = new ArrayList<>();
        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);

            jsonObject.putOpt("idMd5", MD5.create().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameMd5", MD5.create().digestHex(people.getName()));
//            jsonObject.putOpt("phoneMd5", MD5.create().digestHex(people.getPhone()));

            jsonObject.putOpt("timestamp", System.currentTimeMillis());
            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(), aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(), aesKey));
//                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(), aesKey));
            } catch (Exception ignored) {

            }
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());


            jsonObjects.add(jsonObject);
        });

        /**
         * search_key：上海塔克有限公司
         * id：329255196911307086
         * cell：18239825131
         * name：焦讫
         * 针对只传search_key或key_no的只传‘上海塔克有限公司’即可
         */

        TkeGroupBizParam tkeGroupBizParam = new TkeGroupBizParam();
        tkeGroupBizParam.setModelNumber("PA");
        tkeGroupBizParam.setCorpName("武汉璟燊建筑工程有限公司");
        tkeGroupBizParam.setCorpUsCreditCode("91420102MABPPQ2P4A");
        tkeGroupBizParam.setCorpOwnerName("");
        tkeGroupBizParam.setCorpOwnerIdCard("");
        tkeGroupBizParam.setCorpOwnerPhone("");
        tkeGroupBizParam.setInsureProvince(11);
        tkeGroupBizParam.setInsureCity(1120);
        tkeGroupBizParam.setInsuredNum(5);
        tkeGroupBizParam.setStaffNum(5);
        tkeGroupBizParam.setChannelName("bee");
        tkeGroupBizParam.setProductName("beetest");
        tkeGroupBizParam.setInsurePremium(1110.0D);
        tkeGroupBizParam.setInsureDate("2024/01/01");
        tkeGroupBizParam.setIndustryType("091");
        tkeGroupBizParam.setAuthorAgreementUrl("https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
        tkeGroupBizParam.setInsuredList(jsonObjects);

        String jsonStr = JacksonUtil.toJsonStr(tkeGroupBizParam);

        String url = Url + "/Base";
        TkeGroupRequestParam tkeGroupRequestParam = new TkeGroupRequestParam();
        tkeGroupRequestParam.setReqSerialNo(IdUtil.fastSimpleUUID());
        tkeGroupRequestParam.setTimestamp("" + System.currentTimeMillis());
        tkeGroupRequestParam.setDigest(IdUtil.fastSimpleUUID().toUpperCase());
        tkeGroupRequestParam.setBizContent(AesUtils.encrypt(jsonStr, aesKey));
        tkeGroupRequestParam.setVersion("1.0");
        tkeGroupRequestParam.setAesVersion("v0");


        System.out.println("请求参数：" + jsonStr);
        System.out.println("url：" + url);
        System.out.println("参数：" + JacksonUtil.toJsonStr(tkeGroupRequestParam));

//        String post = HttpUtil.post(url.replaceAll("-X POST ", ""), JacksonUtil.toJsonStr(tkeGroupRequestParam));

//        System.out.println("响应结果：" + post);

    }


}
