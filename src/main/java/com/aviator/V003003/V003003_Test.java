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




        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003003\\pa_v003003.av";


        AviatorInit.Init();


        JSONObject json = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v003003\\test_pa_V003003.json"), Charset.defaultCharset());


        Set<String> keySet = json.keySet().stream().sorted().collect(Collectors.toCollection(LinkedHashSet::new));


        JSONObject result = new JSONObject(true);


        String paramStr = "{\n" +
                "  \"tongdun\": null,\n" +
                "  \"haina\": {\n" +
                "    \"antifraud_01\": \"0\",\n" +
                "    \"antifraud_02\": \"0\",\n" +
                "    \"antifraud_03\": \"0\",\n" +
                "    \"antifraud_04\": \"0\",\n" +
                "    \"antifraud_05\": \"0\",\n" +
                "    \"antifraud_06\": \"0\",\n" +
                "    \"antifraud_07\": \"0\",\n" +
                "    \"antifraud_08\": \"0\",\n" +
                "    \"antifraud_09\": \"0\",\n" +
                "    \"antifraud_10\": \"0\",\n" +
                "    \"device_index\": \"409\"\n" +
                "  },\n" +
                "  \"jindou_v2\": {\n" +
                "    \"icdScore\": \"||||\",\n" +
                "    \"hospitalScore\": \"\",\n" +
                "    \"frequencyScore\": \"0/0/0/0/0\",\n" +
                "    \"costScore\": \"0.0/0.0/0.0/0.0/0.0\"\n" +
                "  },\n" +
                "  \"baihang_alpha\": null,\n" +
                "  \"bairong_v2\": {\n" +
                "    \"cpusereva_insA9\": \"144\",\n" +
                "    \"cpusereva_insA8\": \"0\",\n" +
                "    \"cpusereva_insA7\": \"0\",\n" +
                "    \"cpusereva_insA6\": \"25\",\n" +
                "    \"cpusereva_insA5\": \"\",\n" +
                "    \"cpusereva_insA18\": \"0\",\n" +
                "    \"cpusereva_insA4\": \"0.25\",\n" +
                "    \"cpusereva_insA17\": \"\",\n" +
                "    \"cpusereva_insA3\": \"0.25\",\n" +
                "    \"cpusereva_insA2\": \"49\",\n" +
                "    \"cpusereva_insA19\": \"81\",\n" +
                "    \"cpusereva_insA1\": \"25\",\n" +
                "    \"bftl_id_eletail_lasttime\": \"2021-12-15\",\n" +
                "    \"bftl_id_eletail_num\": \"1\",\n" +
                "    \"bftl_id_m6_nbank_passnum\": \"4\",\n" +
                "    \"bfscoreintegrated\": \"0\",\n" +
                "    \"bftl_id_eletail_lasttype\": \"a\",\n" +
                "    \"cpusereva_insA21\": \"\",\n" +
                "    \"cpusereva_insA20\": \"\",\n" +
                "    \"bftl_id_eletail_org\": \"1\",\n" +
                "    \"Flag_custportrait_fz\": \"1\",\n" +
                "    \"bftl_id_m6_nbank_passorg\": \"2\",\n" +
                "    \"bftl_id_m6_nbank_passlendamt\": \"101\",\n" +
                "    \"cpusereva_insA14\": \"\",\n" +
                "    \"cpusereva_insA13\": \"\",\n" +
                "    \"cpusereva_insA16\": \"\",\n" +
                "    \"cpusereva_insA15\": \"\",\n" +
                "    \"cpusereva_insA10\": \"36\",\n" +
                "    \"cpusereva_insA12\": \"\",\n" +
                "    \"cpusereva_insA11\": \"\"\n" +
                "  },\n" +
                "  \"yikang_v2\": null\n" +
                "}";


            Map<String, Map<String, Object>> map = JacksonUtil.parseObject(paramStr, Map.class);

            Map<String, Object> param = toEnvMap(map);


            String avs = FileUtil.readString(new File(avPath ), "utf-8");

            Expression compile1 = AviatorEvaluator.compile(avs);
            Double execute1 = (Double) compile1.execute(param);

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
