package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class PICCTest {
    public static void main(String[] args) {


        String name = "picc_ci_v001002.av";

        String av = FileUtil.
                readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                        "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();


        /**
         *
         * 金豆1	金豆2	易康1	易康2	海盛1	海盛2
         * 59	79	59	79	59	79
         * 60	79	0	0	0	0
         * 0	0	60	79	0	0
         *
         * 0	0	0	0	60	79
         * 55	81	0	0	0	0
         * 0	0	55	81
         * 0	0	0	0	55	81
         *
         * 69	38	0	0	0	0
         * 0	0	69	38	0	0
         * 0	0	0	0	69	38
         * 59	81	60	79	69	83
         *
         */
        Double[] jindou = {0.0,0.0};
        Double[] yikang = {0.0, 0.0} ;
        Double[] haisheng = {0.0, 0.0};

        params.put("yikang", jindou);
        params.put("jindou", null);
        params.put("haisheng", null);

        Expression compile1 = AviatorEvaluator.compile(av);

        Object execute1 = compile1.execute(params);
        System.out.println(execute1.getClass());
        System.out.println("av:" + execute1);



    }
}
