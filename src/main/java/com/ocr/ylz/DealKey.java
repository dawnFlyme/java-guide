package com.ocr.ylz;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class DealKey {
    public static void main(String[] args) {


        //language=JSON
        String json = "{\n" +
                "    \"patientName\": \"XXX\",\n" +
                "    \"idCardNo\": \"31010119520903XXXX\",\n" +
                "    \"isExist\": 1,\n" +
                "    \"scoreOne\": 41,\n" +
                "    \"scoreTwo\": 42,\n" +
                "    \"scoreThree\": 43,\n" +
                "    \"scoreFour\": 44,\n" +
                "    \"scoreFive\": 44,\n" +
                "    \"scoreSix\": 29,\n" +
                "    \"scoreSeven\": 29,\n" +
                "    \"scoreEight\": 29,\n" +
                "    \"scoreNine\": 29,\n" +
                "    \"scoreTen\": 29,\n" +
                "    \"scoreEleven\": 1,\n" +
                "    \"scoreTwelve\": 1,\n" +
                "    \"scoreThirteen\": 1,\n" +
                "    \"scoreFourteen\": 1,\n" +
                "    \"scoreFivteen\": 1,\n" +
                "    \"scoreSixteen\": 0.01,\n" +
                "    \"scoreSeventeen\": 41,\n" +
                "    \"scoreEighteen\": 42,\n" +
                "    \"scoreNineteen\": 43,\n" +
                "    \"scoreTwenty\": 44,\n" +
                "    \"scoreTwentyOne\": 44,\n" +
                "    \"scoreTwentyTwo\": 29,\n" +
                "    \"scoreTwentyThree\": 29,\n" +
                "    \"scoreTwentyFour\": 29,\n" +
                "    \"scoreTwentyFive\": 29,\n" +
                "    \"scoreTwentySix\": 29,\n" +
                "    \"scoreTwentySeven\": 1,\n" +
                "    \"scoreTwentyEight\": 1,\n" +
                "    \"scoreTwentyNine\": 1,\n" +
                "    \"scoreThirty\": 1,\n" +
                "    \"scoreThirtyOne\": 1,\n" +
                "    \"scoreThirtyTwo\": 0.01\n" +
                "}\n";


        JSONConfig jsonConfig = new JSONConfig();
        jsonConfig.setOrder(true);
        JSONObject data = JSONUtil.parseObj(json,jsonConfig);


        System.out.println(data.toStringPretty());


        new ArrayList<>(data.keySet()).forEach(System.out::println);

    }
}
