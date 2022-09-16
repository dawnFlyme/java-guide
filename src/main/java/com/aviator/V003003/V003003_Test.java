package com.aviator.V003003;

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

public class V003003_Test {
    public static void main(String[] args) {




        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003003\\picc_ci_v003003.av";


        AviatorInit.Init();


        JSONObject json = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003003\\test_pa_V003003.json"), Charset.defaultCharset());





            Map<String, Map<String, Object>> map = JacksonUtil.parseObject(json.getJSONObject("pa001"), Map.class);

            Map<String, Object> param = toEnvMap(map);


            String avs = FileUtil.readString(new File(avPath ), "utf-8");

            Expression compile1 = AviatorEvaluator.compile(avs);
            Object execute1 = compile1.execute(param);

            System.out.println(execute1);



    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            if (value != null && value.isEmpty()) {
                outMap.put(key, null);
            } else {
                outMap.put(key, value);
            }
        });
        return outMap;
    }


}
