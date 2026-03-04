package com.productname.test;

import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONObject;
import com.encrypt.AesDemoUtil;
import com.encrypt.IcbcSm4Util;

import java.util.ArrayList;
import java.util.List;

public class CignacmbTest {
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



        String param = "{\n" +
                "  \"transNo\": \"12345123451234512345\",\n" +
                "  \"transDate\": \"2017-09-20 14:10:00\",\n" +
                "  \"access_token\": \"f35f0f06c7f18a332dd3857acfd4a0fb\",\n" +
                "  \"tradeCode\": \"000002QUERY\",\n" +
                "  \"companyName\": \"保险公司名称\",\n" +
                "  \"companyCode\": \"保险公司code\",\n" +
                "  \"channelName\": \"渠道名称\",\n" +
                "  \"channelCode\": \"渠道code\",\n" +
                "  \"sync\": 1,\n" +
                "  \"data\": {\n" +
                "    \"patientName\": \"张三\",\n" +
                "    \"identityType\": \"01\",\n" +
                "    \"identityNumber\": \"152222199804019087\",\n" +
                "    \"birthDate\": \"2011-11-11\",\n" +
                "    \"gender\": \"1\",\n" +
                "    \"mobile\": \"17673512426\",\n" +
                "    \"regionQueries\": [\n" +
                "      {\n" +
                "        \"provinceCode\": \"44\",\n" +
                "        \"provinceName\": \"广东\",\n" +
                "        \"cityCode\": \"4401\",\n" +
                "        \"cityName\": \"广州\"\n" +
                "      },\n" +
                "      {\n" +
                "        \"provinceCode\": \"44\",\n" +
                "        \"provinceName\": \"广东\",\n" +
                "        \"cityCode\": \"4401\",\n" +
                "        \"cityName\": \"广州\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"policyNo\": \"P190518237451234\",\n" +
                "    \"businessSourceType\": \"CLM\",\n" +
                "    \"businessSourceNum\": \"CLM10451245\",\n" +
                "    \"riskList\": [\n" +
                "      {\n" +
                "        \"productName\": \"保险产品名称\",\n" +
                "        \"productCode\": \"保险产品code\",\n" +
                "        \"productType\": \"L\",\n" +
                "        \"mainFlag\": \"Y\",\n" +
                "        \"amnt\": \"50000.00\",\n" +
                "        \"prem\": \"50000.00\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"surveyList\": [\n" +
                "      {\n" +
                "        \"surveyType\": \"调查1\",\n" +
                "        \"treatBeginDate\": \"20211125\",\n" +
                "        \"treatEndDate\": \"20211129\"\n" +
                "      },\n" +
                "      {\n" +
                "        \"surveyType\": \"调查2\",\n" +
                "        \"treatBeginDate\": \"20211125\",\n" +
                "        \"treatEndDate\": \"20211129\"\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "}";


        System.out.println(AesDemoUtil.encrypt(param, aesKey));
        System.out.println(AesDemoUtil.decrypt("dK2HIIebCSxfETXMdjE8JlYRwikIZFhKNhFqPY7K20ETuBWT9xtdDPgzBzMfylR6kZcGQVPQf8JpUtBCY+aEX8Tz9pqXHlTj4FSV49criZGSEqE2h9Gqttmf0sLKoVNJcxpJeabhH/8jCd5Vvsm+wq+3tQ3M5LqcEBKHJ7kDBgIjZRDvqNfuCxHQMcHdZR8rkDX7y2UhDzwGHG4UMEvUoOcjSrBSojA9BiBEcBQOQXJz9g2XWlAo7Q8sPrL8f8BD3LpeH9YDc+Zu21mjEzaQEIJF8JKUr2OpZW5s0RQSCwJ/nxjF7ZR+H3bX1t2Cmw05Uu91JNOl7CMZaoE+YQ13AIY+bn1CEE70lCgRImwpnQ+/Y5s0z5eK8jHdTSyc5TpyPXXz9rCyRTAoLWZrcKDwSPzPLnBPKTgjQDroPTtr6UGDbren5fAXidOhng+A0PEtyH8xa/LlVlbbRwi4NYaQm05MYkFZoDWee46ktblMfe4Xdo3fPxteksu3KSzj/40kGNaWqhBAqzGAm9eNrFoec6Dw15bV9UaKxjC5Ssq2teWDGn1u5KnVZF4ue7Rh4meD1/cwDGZrlwNGZygilFkkRY+J40C8lOz2Gw6am/ewsNbXWfRb716+/XMeAmh6f5JUdPC6BPaBB9e1jOVB1BmbmRnJP8OU4bc4Z12DwJKAXQYWDES9h2aPu9BHNAuGYDf+bJPDCLtPModXvcwF8r0F2TKGM9Dx2z5ugRdKIjVXbVwGirexL/W2TZs/PZAH7WWuTAa/db+AqvMlGc6UmEXg4OI3DSHvMmCwH0YGm2nkx68lLj7ZOnV0DKUyDEFyIIr5dODfiAD+3YFRBBhAglOmU/+A6Vlv0YN2TjD9rbnHVq0kRndKHOZlM3VUdEjmAHDO4yOtclmf19FIoKtMZciVSA==", aesKey));

    }




}
