package com.ocr;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class ParsingResult {
    public static void main(String[] args) {


        JSONObject jsonObject = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\ocr\\result.json"), StandardCharsets.UTF_8);


        JSONArray results = jsonObject.getJSONArray("Results");


        JSONObject resultsJSONObject = results.getJSONObject(0);

        String structureResult = resultsJSONObject.getStr("StructureResult");


        JSONObject jsonObject1 = JSONUtil.parseObj(structureResult);


        System.out.println(jsonObject1.toString());


    }
}
