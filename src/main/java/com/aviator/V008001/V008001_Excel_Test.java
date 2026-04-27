package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V003002.TkeRiskDetailInfo;
import com.aviator.expression.AviatorInit;
import com.google.common.collect.Lists;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.taiping.TkeRiskInfo;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class V008001_Excel_Test {
    public static void main(String[] args) {


        ArrayList<String> strings = Lists.newArrayList("scor_le");

        strings.forEach(s -> {

        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/scor_le_v008001_v1.av";


        AviatorInit.Init();

         Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/20250920.ruleparam.xlsx");

        List<RuleParam> ruleParams = reader.readAll(RuleParam.class);

        for (RuleParam ruleParam : ruleParams) {
            String syr = ruleParam.getDs_param_input();
            Map<String, Map<String, Object>> outputMapScore;
            try {
               outputMapScore = JacksonUtil.parseObject(syr,Map.class);

            } catch (Exception e) {
                System.err.println("Exception");
                System.err.println(syr);
                continue;
            }

            Map<String, Map<String, Object>> insuredMap = MedexDetailUtil.flatMedexRuleParam(outputMapScore);

            insuredMap.putAll(outputMapScore);

            insuredMap.remove("lingtu_v2");
            insuredMap.remove("leyue_v2");
            insuredMap.remove("yifangjs");
            insuredMap.remove("yilianzhong");
            insuredMap.remove("jingdou_v3");
            Object execute1 = compile1.execute(toEnvMap(insuredMap));
            String result = JacksonUtil.toJsonStr(execute1);
            System.out.println(result);
            ruleParam.setResult(result);
            TkeRiskDetailInfo tkeRiskInfo = JacksonUtil.parseObject(execute1, TkeRiskDetailInfo.class);
            if (tkeRiskInfo.getRiskScore() > 100){
                System.err.println("Over100:"+result);
            }
        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Desktop/20250920.ruleparam.result."+s+".xlsx");
        writer.write(ruleParams, true);
        writer.close();
        System.out.println("done");

        });
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }

    @Data
    public   static class RuleParam {
        private String ds_param_input;
        private String result;
    }

}
