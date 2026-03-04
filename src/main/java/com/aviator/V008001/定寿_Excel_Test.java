package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V003002.TkeRiskDetailInfo;
import com.aviator.expression.AviatorInit;
import com.google.common.collect.Lists;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class 定寿_Excel_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/djbx_life_v008001_v1.av";


        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        String string = FileUtil.readUtf8String("/Users/xiaofei.zhang/Downloads/测试数据v2.2.816.json");


        List<RuleParam> ruleParams = JacksonUtil.parseList(string, RuleParam.class);

        for (RuleParam ruleParam : ruleParams) {
            String syr = ruleParam.getDs_param_input();
            Map<String, Map<String, Object>> outputMapScore;
            try {
                //替换 '
                syr = syr.replaceAll("'", "\"");
                outputMapScore = JacksonUtil.parseObject(syr, Map.class);


                Object execute1 = compile1.execute(toEnvMap(outputMapScore));
                String result = JacksonUtil.toJsonStr(execute1);
                System.out.println(result);
                ruleParam.setResult(result);
                TkeRiskDetailInfo tkeRiskInfo = JacksonUtil.parseObject(execute1, TkeRiskDetailInfo.class);
                if (tkeRiskInfo.getRiskScore() > 100) {
                    System.err.println("Over100:" + result);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
                System.err.println(syr);
                continue;
            }

        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".result.xlsx");
        writer.write(ruleParams, true);
        writer.close();
        System.out.println("done");

    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }

    @Data
    public static class RuleParam {
        private String serial_no;
        private String ds_param_input;
        private String result;
    }

}
