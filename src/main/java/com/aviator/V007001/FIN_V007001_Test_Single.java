package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FIN_V007001_Test_Single {
    public static void main(String[] args) {


//        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/fin_v007001_v1.av";
        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/lt_v008001_v1.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


            String str = "{\"tkeParam\":{\"insurePolicy\":0},\"bairong_v2\":{\"Custportrait_fz\":{\"cpusereva_insA1\":\"0\",\"cpusereva_insA2\":\"81\",\"cpusereva_insA3\":\"1.00\",\"cpusereva_insA4\":\"1.00\",\"cpusereva_insA5\":\"\",\"cpusereva_insA6\":\"0\",\"cpusereva_insA7\":\"0\",\"cpusereva_insA8\":\"0\",\"cpusereva_insA9\":\"144\",\"cpusereva_insA10\":\"225\",\"cpusereva_insA11\":\"\",\"cpusereva_insA12\":\"\",\"cpusereva_insA13\":\"\",\"cpusereva_insA14\":\"\",\"cpusereva_insA15\":\"\",\"cpusereva_insA16\":\"\",\"cpusereva_insA17\":\"\",\"cpusereva_insA18\":\"0\",\"cpusereva_insA19\":\"0\",\"cpusereva_insA20\":\"\",\"cpusereva_insA21\":\"\",\"Flag_custportrait_fz\":\"1\"},\"cpusereva_insA1\":\"0\",\"cpusereva_insA2\":\"81\",\"cpusereva_insA3\":\"1.00\",\"cpusereva_insA4\":\"1.00\",\"cpusereva_insA5\":\"\",\"cpusereva_insA6\":\"0\",\"cpusereva_insA7\":\"0\",\"cpusereva_insA8\":\"0\",\"cpusereva_insA9\":\"144\",\"id_check_result\":\"1\",\"cpusereva_insA10\":\"225\",\"cpusereva_insA11\":\"\",\"cpusereva_insA12\":\"\",\"cpusereva_insA13\":\"\",\"cpusereva_insA14\":\"\",\"cpusereva_insA15\":\"\",\"cpusereva_insA16\":\"\",\"cpusereva_insA17\":\"\",\"cpusereva_insA18\":\"0\",\"cpusereva_insA19\":\"0\",\"cpusereva_insA20\":\"\",\"cpusereva_insA21\":\"\",\"bfscoreintegrated\":\"96.9\",\"Flag_custportrait_fz\":\"1\"}}";

        Map<String, Map<String, Object>> insuredMap = JacksonUtil.parseObject(str, Map.class);




            Object execute1 = compile1.execute(toEnvMap(insuredMap));

            System.out.println(JacksonUtil.toJsonStr(execute1));

        System.out.println("end");
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


    @Data
    public static class FinData {
        private String bairong_v2;
        private String bairongV2;
        private Double healthScore;
        private Double financialScore;
        private Double behaviorScore;
    }

}
