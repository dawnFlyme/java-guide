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


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V006001\\taiping_pa_v003001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"yikang_v2\":{\"icdScore\": \"0.0|0.0|78.52|88.003/88.005|88.003/88.005\",\"hospitalIcdScore\":\"74.005|74.005|74.005|74.005|74.005|74.005|74.005|74.005|74.005|74.005\",\"hospitalCostScore\":\"1200.9/1200.9/1200.9/1200.9/1200.9/1200.9/1200.9/1200.9/1200.9/1200.9\",\"hospitalHospitalScore\":\"四川大学华西医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"20000.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0\",\"DsDetail\":[{\"clinicDate\":\"2024-10-01\",\"dischDate\":\"2024-10-07\",\"medicalType\":\"住院\",\"diagnosticName\":\"睡眠障碍\",\"diagnosticCode\":\"G47.900\",\"diagnosticScore\":\"74.005\",\"hospitalName\":\"四川大学华西医院\",\"cost\":1200.9}]}}";



         insuredMap  = JacksonUtil.parseObject(syr,Map.class);


        System.out.println(JacksonUtil.toJsonStrWithFormat(insuredMap));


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
