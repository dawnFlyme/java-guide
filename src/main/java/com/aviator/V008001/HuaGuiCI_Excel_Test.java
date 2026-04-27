package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HuaGuiCI_Excel_Test {
    public static void main(String[] args) {



        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/ci_v008001_v2.av";


        AviatorInit.Init();

         Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Downloads/华贵重疾拒保_202603041639.xlsx");

        List<RuleParam> ruleParams = reader.readAll(RuleParam.class);

        for (RuleParam ruleParam : ruleParams) {
            String syr = ruleParam.getMedicalsummary();
            Map<String, Map<String, Object>> outputMapScore = new HashMap<>();
            try {
                Map map = JacksonUtil.parseObject(syr, Map.class);
                outputMapScore.put("medicalSummary", map);
            } catch (Exception e) {
                System.err.println("Exception");
                System.err.println(syr);
                continue;
            }


            Object execute1 = compile1.execute(toEnvMap(outputMapScore));
            String result = JacksonUtil.toJsonStr(execute1);
            System.out.println(result);
            TkeRiskDetailInfo tkeRiskInfo = JacksonUtil.parseObject(execute1, TkeRiskDetailInfo.class);
            ruleParam.setResult(tkeRiskInfo.getRiskScore().toString());
        }

//        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Desktop/华贵new.ruleparam.result.xlsx");
//        writer.write(ruleParams, true);
//        writer.close();
//        System.out.println("done");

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
        /**
         * serial_no	id_md5	name_md5	medicalsummary	score_info
         */
        private String serial_no;
        private String id_md5;
        private String name_md5;
        private String medicalsummary;
        private String score_info;
        private String result;
        private String create_date;
    }

}
