package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class L001002_Test {
    public static void main(String[] args) {


        String name = "life_v001002.av";

        String life_v001002 = FileUtil.readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();

        Double[] yibao = {794.1200};
        Double[] tongdun = {35.0};
        Double[] baihang = {423.0};
        Double[] jindou = {61.8896,90.9996};
        Double[] yilianzhong = {52.8894,44.9994};
        Double[] br = { 49.4459,0.0};
        params.put("yibao",yibao);
        params.put("tongdun",tongdun);
        params.put("yilianzhong",null);
        params.put("baihang",baihang);
        params.put("yikang",null);
        params.put("jindou",jindou);
        params.put("bairong",br);
        params.put("haisheng",null);
        Expression compile1 = AviatorEvaluator.compile(life_v001002);
        Double execute1 = (Double)compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
