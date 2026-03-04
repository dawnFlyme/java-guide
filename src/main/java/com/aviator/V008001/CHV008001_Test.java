package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeRiskJdInfo;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class CHV008001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/mm_ch_v008002_v1.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));





        String syr = "{\"insured#yinshu_v3\":{\"DsDetail\":[{\"cost\":518.26,\"dischDate\":\"\",\"clinicDate\":\"2025-07-27\",\"department\":\"小儿内科急诊(滑翔)\",\"medicalType\":\"门诊\",\"hospitalName\":\"中国医科大学附属盛京医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"}],\"hospitals\":[\"中国医科大学附属盛京医院\"],\"departments\":[\"小儿内科急诊(滑翔)\"],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[],\"diagnosticNames\":[],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26/518.26\",\"hospitalHospitalScore\":\"\",\"hospitalFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\",\"outpatientHospitalScore\":\"中国医科大学附属盛京医院\",\"outpatientFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1/1/1/1/1/1\"},\"policy#bairong_v2\":{\"bfscoreintegrated\":\"96.9\",\"bftl_id_eletail_num\":\"1\",\"bftl_id_eletail_org\":\"1\",\"bftl_id_eletail_lasttime\":\"2025-10-10\",\"bftl_id_eletail_lasttype\":\"f\",\"bftl_id_m6_nbank_passnum\":\"1\",\"bftl_id_m6_nbank_passorg\":\"1\",\"bftl_id_m6_nbank_passlendamt\":\"8\"}}";
        Map<String, Map<String, Object>>  outputMapScore  = JacksonUtil.parseObject(syr,Map.class);

        Map<String, Map<String, Object>> policyMap = new HashMap<>();
        Map<String, Object> personMap1 = new HashMap<>();
        personMap1.put("type", "policy");
        policyMap.put("person", personMap1);

        outputMapScore.keySet().stream().filter(dsKey -> dsKey.startsWith("policy")).forEach(key -> policyMap.put(key.split("#")[1], outputMapScore.get(key)));

        Map<String, Map<String, Object>> flatRuleParam = MedexDetailUtil.flatMedexRuleParam(policyMap);

        System.out.println(JacksonUtil.toJsonStrWithFormat(flatRuleParam));

        Object policyScoreMap = compile1.execute(toEnvMap(flatRuleParam));

        System.out.println(JacksonUtil.toJsonStr(policyScoreMap));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();
        Map<String, Object> personMap2 = new HashMap<>();
        personMap2.put("type", "insured");
        insuredMap.put("person", personMap2);

        outputMapScore.keySet().stream().filter(dsKey -> dsKey.startsWith("insured")).forEach(key -> insuredMap.put(key.split("#")[1], outputMapScore.get(key)));
        Map<String, Map<String, Object>> flatRuleParam2 = MedexDetailUtil.flatMedexRuleParam(insuredMap);


        System.out.println(JacksonUtil.toJsonStrWithFormat(flatRuleParam2));

        Object insuredScoreMap = compile1.execute(toEnvMap(flatRuleParam2));
        System.out.println(JacksonUtil.toJsonStr(insuredScoreMap));

        //合并规则结果
        Map<String, Map<String, Object>> summaryMap = new HashMap<>();
        Map<String, Object> scoreMap = new HashMap<>();
        scoreMap.put("policy", policyScoreMap);
        scoreMap.put("insured", insuredScoreMap);
        summaryMap.put("summary", scoreMap);


        System.out.println(JacksonUtil.toJsonStrWithFormat(summaryMap));
        Object summaryMapResult = compile1.execute(toEnvMap(summaryMap));
        System.out.println(JacksonUtil.toJsonStr(summaryMapResult));


    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
