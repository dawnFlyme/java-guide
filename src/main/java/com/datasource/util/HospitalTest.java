package com.datasource.util;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.util.Map;

public class HospitalTest {

    public static void main(String[] args) {



        String str = "{\n" +
                "        \"outpatientHospitalScore\": \"\",\n" +
                "        \"outpatientCostScore\": \"0/0/0/0/0\",\n" +
                "        \"hospitalIcdScore\": \"0|90.021/67.008/66.01/66.009/64.004/60.017/52.003/36.05/30.038/29|90.021/67.008/66.01/66.009/64.004/60.017/52.003/36.05/30.038/29|90.021/67.008/66.01/66.009/64.004/60.017/52.003/36.05/30.038/29|90.021/67.008/66.01/66.009/64.004/60.017/52.003/36.05/30.038/29\",\n" +
                "        \"hospitalCostScore\": \"0/56/56/56/56\",\n" +
                "        \"outpatientIcdScore\": \"0|0|0|0|0\",\n" +
                "        \"hospitalFrequencyScore\": \"0/1/1/1/1\",\n" +
                "        \"hospitalHospitalScore\": \"\",\n" +
                "        \"outpatientFrequencyScore\": \"0/0/0/0/0\"\n" +
                "    }";

        final JSONObject jsonObject = JSONUtil.parseObj(str);


        final Map<String, Object> medexMap = jsonObject.toBean(Map.class);
        final String icdKey = medexMap.keySet().stream().filter(x -> x.startsWith("icd") || x.startsWith("hospitalIcd")).findFirst().orElse(null);
        final String costKey = medexMap.keySet().stream().filter(x -> x.startsWith("cost") || x.startsWith("hospitalCost")).findFirst().orElse(null);
        final String hospitalKey = medexMap.keySet().stream().filter(x -> x.startsWith("hospital") || x.startsWith("hospitalHospital")).findFirst().orElse(null);

        final String icdScore = (String) medexMap.get(icdKey);
        final String costScore = (String) medexMap.get(costKey);
        final String hospitalScore = (String) medexMap.get(hospitalKey);


        System.out.println(costScore);
        System.out.println(hospitalScore);


    }

}
