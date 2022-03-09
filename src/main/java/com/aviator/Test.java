package com.aviator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.aviator.expression.AviatorInit;
import com.aviator.model.BatchBaseData;
import com.aviator.model.BatchScoreData;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.googlecode.aviator.Options;

import java.io.File;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) {


//        String name = "ci_v001002.av";
        String name = "picc_ci_v001002.av";

        String av = FileUtil.
                readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                        "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();





        Double[] yibao = { 78.34};
        Double[] tongdun = {44.0};
        Double[] baihang = {954.00};
        Double[] jindou = {71.8896, 38.9995};
        Double[] yikang = {68.8896, 38.222};
        Double[] yilianzhong = {51.8896, 66.0};
        Double[] br = {	49.4459	, 95.6659};
        Double[] haisheng = {	41.8895	, 49.9995};
        Double[] age = {26.0};
        params.put("yibao", yibao);
        params.put("age", age);
        params.put("tongdun", tongdun);
        params.put("yilianzhong", yilianzhong);
        params.put("baihang", baihang);
        params.put("min", 50);
        params.put("max", 50);
        params.put("yikang", null);
        params.put("jindou", null);
        params.put("bairong", br);
        params.put("haisheng", haisheng);

//        AviatorEvaluator.setOption(Options.ALWAYS_PARSE_FLOATING_POINT_NUMBER_INTO_DECIMAL,true);


        Expression compile1 = AviatorEvaluator.compile(av);


        Object execute1 = compile1.execute(params);
        System.out.println(execute1.getClass());
        System.out.println("av:" + execute1);



    }
}
