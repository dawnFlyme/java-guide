package com.aviator.v002;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.io.File;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.aviator.v002.PAV001002_Test.buildParam;

public class JSON_Test {
    public static void main(String[] args) {

        Map<String,String> avFile = new HashMap<>();

//        avFile.put("life","xys_life_v002001.av");
//        avFile.put("ci","xys_ci_v002001.av");
        avFile.put("op","op_v002001.av");
//        avFile.put("medex","xys_medex_v002001.av");


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v002\\";


        AviatorInit.Init();


        JSONObject json = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v002\\test_op_V002001_3.json"), Charset.defaultCharset());


        Set<String> keySet = json.keySet().stream().sorted().collect(Collectors.toCollection(LinkedHashSet::new));


        JSONObject result = new JSONObject(true);

        for (String key : keySet) {

            String mapKey = key.substring(0, key.length() - 3);

            String avScript = avFile.get(mapKey);


            if (avScript == null){
                continue;
            }


            Map<String,Map<String,Object>> map = JacksonUtil.parseObject(json.get(key),Map.class);

            Map<String, Object> param = toEnvMap(map);


            String avs = FileUtil.readString(new File(avPath + avScript), "utf-8");

            Expression compile1 = AviatorEvaluator.compile(avs);
            Double execute1 = (Double) compile1.execute(param);

            result.putOpt(key,execute1);

        }


        System.out.println(JacksonUtil.toJsonStrWithFormat(result));


//
//
//
//        Map<String, Object> stringMapMap = buildParam();
//
//        Double execute1 = (Double) compile1.execute(stringMapMap);
//
//
//        System.out.println("execute:"+execute1);
//
//
//        System.out.println(JacksonUtil.toJsonStr(params));



    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }

}
