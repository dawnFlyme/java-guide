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


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V006001/medex_v006001_v2.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"hospitalIcd\":\"||||K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17|K63/A17\",\"hospitalIcdScore\":\"||||45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013|45.009/49.013\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68/11811.68\",\"hospitalHospitalScore\":\"南通大学附属医院\",\"hospitalFrequencyScore\":\"0/0/0/0/2/2/2/2/2/2/2/2/2/2/2\",\"outpatientIcd\":\"||||||||||||||\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\",\"diagnosticCodes\":[\"K63\",\"A17\"],\"diagnosticNames\":[\"肠的其他疾病\",\"神经系统的结核\"],\"hospitals\":[\"南通大学附属医院\"],\"departments\":[]}";



        Map<String,   Object>  dsParam  = JacksonUtil.parseObject(syr,Map.class);

        insuredMap.put(DataSourceCode.SHGSISHUO.getCode(), dsParam);
        System.out.println(JacksonUtil.toJsonStrWithFormat(dsParam));


        Object execute1 = compile1.execute(toEnvMap(insuredMap));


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
