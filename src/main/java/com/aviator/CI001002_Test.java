package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class CI001002_Test {
    public static void main(String[] args) {


//        String name = "ci_v001002.av";
        String name = "ds_rule.av";

        String ci_v001002 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();


        params.put("age",12);
        Expression compile1 = AviatorEvaluator.compile(ci_v001002);
        Object execute1 = compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
