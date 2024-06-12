package com.taiping;

import cn.hutool.core.util.DesensitizedUtil;
import com.util.JacksonUtil;

import java.util.List;
import java.util.stream.Collectors;

public class DistinctTest {
    public static void main(String[] args) {
         List<TkeRiskInfo> tkeRiskInfos = JacksonUtil.parseList("[{\"clinicDate\":\"2017-02-21\",\"dischDate\":\"2017-02-26\",\"medicalType\":\"住院\",\"diagnosticName\":\"耳皮肤良性肿瘤\",\"diagnosticCode\":\"1117D23.201\",\"hospitalName\":\"浠水县人民医院\",\"cost\":4446.13},{\"clinicDate\":\"2017-02-21\",\"dischDate\":\"2017-02-26\",\"medicalType\":\"住院\",\"diagnosticName\":\"耳皮肤良性肿瘤\",\"diagnosticCode\":\"1117D23.201\",\"hospitalName\":\"浠水县人民医院\",\"cost\":4446.13},{\"clinicDate\":\"2022-01-08\",\"dischDate\":\"2022-01-18\",\"medicalType\":\"住院\",\"diagnosticName\":\"支气管肺炎\",\"diagnosticCode\":\"1303J18.001\",\"hospitalName\":\"浠水县中医院\",\"cost\":3888.06},{\"clinicDate\":\"2022-01-08\",\"dischDate\":\"2022-01-18\",\"medicalType\":\"住院\",\"diagnosticName\":\"支气管肺炎\",\"diagnosticCode\":\"1303J18.001\",\"hospitalName\":\"浠水县中医院\",\"cost\":3888.06}]", TkeRiskInfo.class);

        tkeRiskInfos =  tkeRiskInfos.stream().distinct().collect(Collectors.toList());


        System.out.println(tkeRiskInfos);

        System.out.println(DesensitizedUtil.idCardNum("413026199503180933",5,4));
    }
}
