package com.aviator.V006001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeRiskLevelInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V006001_Test {
    public static void main(String[] args) {


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V006001\\picc_apa_v006001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"bairong_v2\":{\"bftl_cell_m6_nbank_passlendamt\":\"101\",\"bftl_cell_eletail_num\":\"15\",\"bftl_cell_eletail_lasttype\":\"h\",\"bftl_cell_eletail_org\":\"4\",\"bftl_cell_m6_nbank_passorg\":\"10\",\"bftl_cell_m6_nbank_passnum\":\"19\",\"bftl_cell_eletail_lasttime\":\"2023-11-16\",\"bfscoreintegrated\":\"0\"},\"lingtu\":{\"outpatientHospitalScore\":\"\",\"outpatientCostScore\":\"0.00/0.00/0.00/0.00/0.00\",\"hospitalIcdScore\":\"0|0|0|0|0\",\"hospitalCostScore\":\"0.00/0.00/0.00/0.00/0.00\",\"outpatientIcdScore\":\"0|0|0|0|0\",\"hospitalFrequencyScore\":\"0/0/0/0/0\",\"hospitalHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0\"}}";



         insuredMap =  insuredMap = JacksonUtil.parseObject(syr,Map.class);







        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        System.out.println(execute1);

//        final TkeRiskLevelInfo tkeRiskLevelInfo = JacksonUtil.parseObject(execute1, TkeRiskLevelInfo.class);

//        System.out.println(tkeRiskLevelInfo);


    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
