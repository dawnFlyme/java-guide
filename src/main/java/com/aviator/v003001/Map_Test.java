package com.aviator.v003001;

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

public class Map_Test {
    public static void main(String[] args) {

        Map<String, String> avFile = new HashMap<>();


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003001\\map_test.av";


        Map<String, Map<String, Object>> map = new HashMap<>();


        final Map<String, Object> paramMap =  new HashMap<>();

        paramMap.put("cpusereva_insA1","21");
        paramMap.put("cpusereva_insA2","23");

        map.put("tkeParam", paramMap);

        Map<String, Object> param = toEnvMap(map);

        System.out.println(JacksonUtil.toJsonStrWithFormat(param));


            String avs = FileUtil.readString(new File(avPath), "utf-8");



        Expression compile = AviatorEvaluator.compile(avs);
       compile.execute(param);



    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
