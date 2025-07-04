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

public class FIN_V007001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/fin_v007001_v1.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        final List<FinData> finData = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/brv2.xlsx").readAll(FinData.class);

        for (FinData finDatum : finData) {
            Map<String, Map<String, Object>> insuredMap = new HashMap<>();
            final Map map = JacksonUtil.parseObject(finDatum.getBairong_v2(), Map.class);
            Map<String, Object> newMap = new HashMap<>();
            newMap.put("id_check_result",map.get("id_check_result"));
            newMap.put("bfscoreintegrated",map.get("bfscoreintegrated"));
            newMap.put("bftl_id_m6_nbank_passorg",map.get("bftl_id_m6_nbank_passorg"));
            newMap.put("bftl_cell_m6_nbank_passorg",map.get("bftl_cell_m6_nbank_passorg"));
            newMap.put("bftl_id_m6_nbank_passnum",map.get("bftl_id_m6_nbank_passnum"));
            newMap.put("bftl_cell_m6_nbank_passnum",map.get("bftl_cell_m6_nbank_passnum"));
            newMap.put("cpusereva_insA1",map.get("cpusereva_insA1"));
            newMap.put("cpusereva_insA2",map.get("cpusereva_insA2"));
            newMap.put("cpusereva_insA18",map.get("cpusereva_insA18"));
            newMap.put("cpusereva_insA19",map.get("cpusereva_insA19"));

            finDatum.setBairongV2(JacksonUtil.toJsonStr(newMap));

            insuredMap.put("bairong_v2", newMap);


            Object execute1 = compile1.execute(toEnvMap(insuredMap));

            final TkeScoreInfo tkeScoreInfo = JacksonUtil.parseObject(execute1, TkeScoreInfo.class);

            finDatum.setFinancialScore(tkeScoreInfo.getFinancialScore());
            finDatum.setBehaviorScore(tkeScoreInfo.getBehaviorScore());
        }


        final ExcelWriter writer = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\br_res.xlsx");
        writer.write(finData);
        writer.flush();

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
