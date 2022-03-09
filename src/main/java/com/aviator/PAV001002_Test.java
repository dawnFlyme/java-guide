package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class PAV001002_Test {
    public static void main(String[] args) {


        String name = "pa_v001002.av";

        String pa_v001002 = FileUtil.readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();

//        Double[] tongdun = {37.0};
        Double[] tongdun = {49.0};

        Double[] br1 = {196.6659,90.45 };
        Double[] br2 = { 96.6659,90.45};
        Double[] br3 = {48.4459	,95.6659 };
        Double[] br4 = { 39.4459 , 95.6659  };

        params.put("tongdun", tongdun);


        params.put("bairong", br3);
        Expression compile1 = AviatorEvaluator.compile(pa_v001002);
        Object execute1 = compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
