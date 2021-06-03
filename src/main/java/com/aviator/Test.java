package com.aviator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {

        String lifeScoreRuleString = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\medex.av",
                        "utf-8");

        String CI = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\multiple_ci.av",
                        "utf-8");

        String PA = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\multiple_pa.av",
                        "utf-8");


        String Life = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\multiple_life.av",
                        "utf-8");


        String rand = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\rand.av",
                        "utf-8");


        AviatorInit.Init();

        Expression compile = AviatorEvaluator.compile(rand);


        Map<String,Object> params = new HashMap<>();

        Double[] yibao = {90.0};
        params.put("yibao",yibao);
        params.put("min",50);
        params.put("max",50);
        params.put("yikang",null);
        params.put("jindou",null);
        params.put("bairong",null);
        params.put("haisheng",null);


        Object execute = compile.execute(null);

        System.out.println(execute);


//
//        Double medical = (Double) execute;
//        params.put("medical",new Double[]{medical});
//
//
//        Expression compile1 = AviatorEvaluator.compile(CI);
//        Object execute1 = compile1.execute(params);
//        System.out.println("CI:"+execute1);
//
//        Expression compile2 = AviatorEvaluator.compile(Life);
//        Object execute2 = compile2.execute(params);
//        System.out.println("Life:"+execute2);
//
//
//        Expression compile3 = AviatorEvaluator.compile(PA);
//        Object execute3 = compile3.execute(params);
//        System.out.println("PA:"+execute3);

    }
}
