package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class AVTest {
    public static void main(String[] args){
        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/test1.av";

        AviatorInit.Init();

        Expression compile = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Object> insuredMap = new HashMap<>();

        insuredMap.put("age",25);
        insuredMap.put("insureProvince",21);

        System.out.println(compile.execute(insuredMap));

    }
}
