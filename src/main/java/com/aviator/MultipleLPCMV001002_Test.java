package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class MultipleLPCMV001002_Test {
    public static void main(String[] args) {


        String name = "multiple_lpcm_v001002.av";

        String multiple_v001002 = FileUtil.readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();

        Double[] yibao = {488.66};

        Double[] jindou = {50.8896,46.9996};
        Double[] yilianzhong = {52.8894,44.9994};
        Double[] tongdun = {41.0};
        Double[] baihang = {-1.0};
        Double[] br = { 43.4459,0.0};
        params.put("yibao",yibao);
//        params.put("tongdun",null);
        params.put("yilianzhong",null);
//        params.put("baihang",null);
//        params.put("yikang",null);
        params.put("jindou",jindou);
//        params.put("bairong",null);
//        params.put("haisheng",null);
        Expression compile1 = AviatorEvaluator.compile(multiple_v001002);
        Object execute1 = compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
