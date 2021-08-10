package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class MultipleLPCMV001002_Test {
    public static void main(String[] args) {


        String name = "multiple_v001002.av";

        String multiple_v001002 = FileUtil.readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();

        Double[] yibao = {578.92};
        Double[] tongdun = {74.0};
        Double[] baihang = {664.00};
        Double[] jindou = {0.00,0.00};
        Double[] yilianzhong = {52.8894,44.9994};
        Double[] br = { 52.4459,97.6659};
        params.put("yibao",yibao);
        params.put("tongdun",tongdun);
        params.put("yilianzhong",yilianzhong);
        params.put("baihang",baihang);
        params.put("yikang",null);
        params.put("jindou",null);
        params.put("bairong",br);
        params.put("haisheng",null);
        Expression compile1 = AviatorEvaluator.compile(multiple_v001002);
        Object execute1 = compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
