package com.aviator.V005001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.io.File;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class V005001_Test {
    public static void main(String[] args) {


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V005001\\ci_sub_v005001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        Map<String, Map<String, Object>> map = new HashMap<>();

        Map<String, Map<String, Object>> insuredMap = new HashMap<>();
        Map<String, Object> personMap2 = new HashMap<>();
        personMap2.put("type", "insured");
        insuredMap.put("person", personMap2);


        Map<String, Object> jindou = new HashMap<>();

//        jindou.put("icdScore" ,"32.016/29|46.009/32.016/29|52.01/46.009/32.016/29|52.01/46.009/32.016/29|52.01/46.009/32.016/29");
//        jindou.put("frequencyScore" ,"0/0/1/1/1");
//        jindou.put("costScore" ,"0.0/0.0/0.0/0.0/0.0");

        jindou.put("hospitalIcdScore" ,"0|0|52.01|52.01|52.01");
        jindou.put("hospitalFrequencyScore" ,"0/0/1/1/1");
        jindou.put("hospitalCostScore" ,"0.0/0.0/0.0/0.0/0.0");
//        jindou.put("outpatientIcdScore" , "32.016/29|46.009/32.016/29|52.01/46.009/32.016/29|52.01/46.009/32.016/29|52.01/46.009/32.016/29");

        insuredMap.put("quyi", jindou);


        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        System.out.println(execute1);
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
