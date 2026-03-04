package com.aviator.V006001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeRiskLevelInfo;
import com.aviator.expression.AviatorInit;
import com.dsjson.DataSourceCode;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V006001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V006001/重疾v6.1.2十年icdCIV006001_v6.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();


        String syr = "{\"tkeParam\":{\"insurePolicy\":1000000},\"yifangjs\":{\"DsDetail\":[{\"cost\":2000,\"dischDate\":\"2023-05-12\",\"clinicDate\":\"2023-05-10\",\"medicalType\":\"住院\",\"hospitalName\":\"贵州茅台医院\",\"diagnosticCode\":\"P59.9\",\"diagnosticName\":\"未特指的新生儿黄疸\",\"diagnosticScore\":\"39.039\"}],\"hospitals\":[\"贵州茅台医院\"],\"departments\":[],\"hospitalIcd\":\"||P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[\"P59.9\"],\"diagnosticNames\":[\"未特指的新生儿黄疸\"],\"hospitalIcdScore\":\"||39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039\",\"hospitalCostScore\":\"0.0/0.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"贵州茅台医院\",\"hospitalFrequencyScore\":\"0/0/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"},\"medicalSummary\":{\"DsDetail\":[{\"cost\":2000,\"dischDate\":\"2023-05-12\",\"clinicDate\":\"2023-05-10\",\"medicalType\":\"住院\",\"hospitalName\":\"贵州茅台医院\",\"diagnosticCode\":\"P59.9\",\"diagnosticName\":\"未特指的新生儿黄疸\",\"diagnosticScore\":\"39.039\"}],\"hospitals\":[\"贵州茅台医院\"],\"departments\":[],\"hospitalIcd\":\"||P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9|P59.9\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[\"P59.9\"],\"diagnosticNames\":[\"未特指的新生儿黄疸\"],\"hospitalIcdScore\":\"||39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039|39.039\",\"hospitalCostScore\":\"0.0/0.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0/2000.0\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"贵州茅台医院\",\"hospitalFrequencyScore\":\"0/0/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}}";

        System.out.println(syr);

        Map<String, Map<String, Object>> dsParam  = JacksonUtil.parseObject(syr,Map.class);


        Object execute1 = compile1.execute(toEnvMap(dsParam));


        System.out.println(execute1);

    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inmap) {
        Map<String, Object> outmap = new HashMap<>();
        inmap.forEach((key, value) -> {
            outmap.put(key, value);
        });
        return outmap;
    }


}
