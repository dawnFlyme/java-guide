package com.aviator.module;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;


public class ModuleAvTest {
    public static void main(String[] args) {


        String ci_v001002 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\module\\test_qsort.av",
                "utf-8");

        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(ci_v001002);
        Object execute1 = compile1.execute();
        System.out.println("av:" + execute1);


    }
}
