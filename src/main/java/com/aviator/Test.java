package com.aviator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.googlecode.aviator.Options;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {



//        String name = "ci_v001002.av";
        String name = "medex_v001002.av";

        String av = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\"+name,
                        "utf-8");




        AviatorInit.Init();

        Map<String,Object> params = new HashMap<>();

        Double[] yibao = {63.29};
        Double[] tongdun = {44.0};
        Double[] baihang = {954.00};
        Double[] jindou = {41.8896,66.0};
        Double[] yilianzhong = {51.8896,66.0};
        Double[] br = {60.45,96.6659};
        params.put("yibao",yibao);
        params.put("tongdun",tongdun);
        params.put("yilianzhong",yilianzhong);
        params.put("baihang",baihang);
        params.put("min",50);
        params.put("max",50);
        params.put("yikang",null);
        params.put("jindou",jindou);
        params.put("bairong",br);
        params.put("haisheng",null);


        Expression compile1 = AviatorEvaluator.compile(av);
        Object execute1 =  compile1.execute(params);
        System.out.println(execute1.getClass());
        System.out.println("av:"+ execute1);

    }
}
