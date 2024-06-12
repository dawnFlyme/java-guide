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


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V006001\\ci_sub_v006001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"haisheng_v3\":{\"DsDetail\":[{\"cost\":97.91,\"dischDate\":\"2019-01-22\",\"clinicDate\":\"2019-01-22\",\"medicalType\":\"门诊\",\"hospitalName\":\"重庆市万州区白羊镇中心卫生院\",\"diagnosticCode\":\"未知\",\"diagnosticName\":\"未知\",\"diagnosticScore\":\"30\"},{\"cost\":340,\"dischDate\":\"2023-09-16\",\"clinicDate\":\"2023-09-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"重庆万州乐康门诊部\",\"diagnosticCode\":\"未知\",\"diagnosticName\":\"未知\",\"diagnosticScore\":\"30\"},{\"cost\":60,\"dischDate\":\"2019-11-16\",\"clinicDate\":\"2019-11-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"万州区白羊镇鱼泉社区卫生所\",\"diagnosticCode\":\"未知\",\"diagnosticName\":\"未知\",\"diagnosticScore\":\"30\"},{\"cost\":63.8,\"dischDate\":\"2023-09-16\",\"clinicDate\":\"2023-09-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"重庆万州乐康门诊部\",\"diagnosticCode\":\"未知\",\"diagnosticName\":\"未知\",\"diagnosticScore\":\"30\"},{\"cost\":57.82,\"dischDate\":\"2021-12-24\",\"clinicDate\":\"2021-12-24\",\"medicalType\":\"门诊\",\"hospitalName\":\"重庆市万州区白羊镇中心卫生院\",\"diagnosticCode\":\"未知\",\"diagnosticName\":\"未知\",\"diagnosticScore\":\"30\"}],\"hospitalIcdScore\":\"|||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"30|30|30|30|30|30|30|30|30|30\",\"outpatientCostScore\":\"403.8/403.8/461.62/461.62/521.62/619.53/619.53/619.53/619.53/619.53\",\"hospitalHospitalScore\":\"\",\"hospitalFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0\",\"outpatientHospitalScore\":\"重庆万州乐康门诊部/重庆市万州区白羊镇中心卫生院/万州区白羊镇鱼泉社区卫生所\",\"outpatientFrequencyScore\":\"2/2/3/3/4/5/5/5/5/5\"}}";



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
