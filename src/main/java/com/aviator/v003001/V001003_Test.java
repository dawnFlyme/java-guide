package com.aviator.v003001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class V001003_Test {
    public static void main(String[] args) {

        Map<String, String> avFile = new HashMap<>();

        avFile.put("ca", "ca_v003001.av");
//        avFile.put("life", "life_v003001.av");
//        avFile.put("ci","ci_v003001.av");
//        avFile.put("pa","pa_v003001.av");
//        avFile.put("medex","medex_v003001.av");


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003001\\";


        AviatorInit.Init();


        JSONObject json = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003001\\test_CA_V003001_0701.json"), Charset.defaultCharset());


        Set<String> keySet = json.keySet().stream().sorted().collect(Collectors.toCollection(LinkedHashSet::new));


        JSONObject result = new JSONObject(true);

        for (String key : keySet) {

            String mapKey = key.substring(0, key.length() - 3);

            String avScript = avFile.get(mapKey);


            if (avScript == null) {
                continue;
            }


            Map<String, Map<String, Object>> map = JacksonUtil.parseObject(json.get(key), Map.class);

            Map<String, Object> param = toEnvMap(map);

            System.out.println(JacksonUtil.toJsonStrWithFormat(param));



//            String avs = FileUtil.readString(new File(avPath + avScript), "utf-8");
//
//            Expression compile1 = AviatorEvaluator.compile(avs);
//            Double execute1 = (Double) compile1.execute(param);
//
//            result.putOpt(key, execute1);

        }


        System.out.println(JacksonUtil.toJsonStrWithFormat(result));


    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
