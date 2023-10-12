package com.aviator.V006001;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V006001_Test {
    public static void main(String[] args) {


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V006001\\tongfang_life_v006001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"hospitalIcdScore\":\"||||66.009/66.009\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/5995.11\",\"hospitalHospitalScore\":\"扬中市中医院\",\"hospitalFrequencyScore\":\"0/0/0/0/1\",\"outpatientIcdScore\":\"||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0\",\"DsDetail\":[{\"clinicDate\":\"2017-03-08\",\"dischDate\":\"2017-03-11\",\"medicalType\":\"住院\",\"diagnosticName\":\"低钠血症[I05228]\",\"diagnosticCode\":\"E87.101\",\"diagnosticScore\":\"70.016\",\"hospitalName\":\"扬中市人民医院\",\"cost\":2653.03},{\"clinicDate\":\"2018-07-19\",\"dischDate\":\"2018-07-30\",\"medicalType\":\"住院\",\"diagnosticName\":\"腰椎间盘突出/腰椎间盘突出\",\"diagnosticCode\":\"M51.202/M51.202\",\"diagnosticScore\":\"66.01/66.01\",\"hospitalName\":\"扬中市中医院\",\"cost\":7227.45},{\"clinicDate\":\"2018-12-16\",\"dischDate\":\"2018-12-29\",\"medicalType\":\"住院\",\"diagnosticName\":\"颈椎间盘突出/颈椎间盘突出\",\"diagnosticCode\":\"M50.201/M50.201\",\"diagnosticScore\":\"66.009/66.009\",\"hospitalName\":\"扬中市中医院\",\"cost\":5995.11}]}";


        Map<String, Object> jindou = JacksonUtil.parseObject(syr,Map.class);

//        insuredMap.put("lingtu_v2", jindou);


        Map<String, Object> bairong = new HashMap<>();
        bairong.put("bfscoreintegrated", "0");
        bairong.put("bftl_id_m6_nbank_passnum","13");
        bairong.put("bftl_id_m6_nbank_passorg","6");
        bairong.put("bftl_id_m6_nbank_passlendamt","101");
        bairong.put("bftl_cell_m6_nbank_passnum","1");
        bairong.put("bftl_cell_m6_nbank_passorg","1");
        bairong.put("bftl_cell_m6_nbank_passlendamt","2");
        bairong.put("cpusereva_insA6","441");
        bairong.put("cpusereva_insA18","2916");

        insuredMap.put("bairong_v2", bairong);


        Map<String, Object> yikang_v2 = new HashMap<>();
        yikang_v2.put("icdScore","63.001/63.004|63.001/63.004|63.001/63.004|63.001/63.004|63.001/63.004");
        yikang_v2.put("frequencyScore","3/3/3/3/3");
        yikang_v2.put("costScore","48/48/48/48/48");

//        insuredMap.put("yikang_v2", yikang_v2);




        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        System.out.println(execute1);
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
