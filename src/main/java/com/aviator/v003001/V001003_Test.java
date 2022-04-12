package com.aviator.v003001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class V001003_Test {
    public static void main(String[] args) {



        String name = "test.av";

        String pa_v001002 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003001\\" + name,
                "utf-8");

        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(pa_v001002);

        compile1.execute();








    }



}
