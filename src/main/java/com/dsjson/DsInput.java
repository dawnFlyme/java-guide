package com.dsjson;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.util.Arrays;

public class DsInput {

    public static void main(String[] args) {

        String ruleParam= "{\"lingtu\": {\"hospitalIcdScore\": \"0|0|0|0|0\", \"hospitalCostScore\": \"0.00/0.00/0.00/0.00/0.00\", \"outpatientIcdScore\": \"0|0|0|0|0\", \"outpatientCostScore\": \"0.00/0.00/0.00/0.00/0.00\", \"hospitalHospitalScore\": \"\", \"hospitalFrequencyScore\": \"0/0/0/0/0\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0\"}}";



        final JSONObject dsObj = JSONUtil.parseObj(ruleParam);

        Arrays.stream(DataSourceCode.values()).filter(x -> "medex".equals(x.getType())).filter(ds -> dsObj.containsKey(ds.getCode())).findFirst().ifPresent(ds -> {
            final JSONObject dsParam = dsObj.getJSONObject(ds.getCode());
            final String icdStr = dsParam.getStr("icdScore", dsParam.getStr("hospitalIcdScore"));
            System.out.println(icdStr);
        });
    }
}
