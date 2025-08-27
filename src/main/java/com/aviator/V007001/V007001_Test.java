package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V007001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/life_v006001_v2.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"lingtu_v2\":{\"DsDetail\":[{\"cost\":5888.34,\"dischDate\":\"2022-09-12\",\"clinicDate\":\"2022-09-04\",\"medicalType\":\"住院\",\"hospitalName\":\"鄂州市中心医院\",\"diagnosticCode\":\"O36.303/O36.303\",\"diagnosticName\":\"慢性胎心型胎儿宫内窘迫/慢性胎心型胎儿宫内窘迫\",\"diagnosticScore\":\"38.032/38.032\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2024-05-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":2328.58,\"dischDate\":\"2024-08-30\",\"clinicDate\":\"2024-08-25\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-22\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":337.68,\"dischDate\":\"\",\"clinicDate\":\"2024-05-21\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":255.72,\"dischDate\":\"\",\"clinicDate\":\"2024-03-26\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":2.38,\"dischDate\":\"\",\"clinicDate\":\"2023-12-01\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":4.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-04\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-13\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":31.38,\"dischDate\":\"\",\"clinicDate\":\"2024-07-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-08\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":250.71,\"dischDate\":\"\",\"clinicDate\":\"2024-01-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":27458.71,\"dischDate\":\"2024-08-14\",\"clinicDate\":\"2024-08-04\",\"medicalType\":\"住院\",\"hospitalName\":\"武汉大学中南医院\"}],\"hospitalIcdScore\":\"39|41|45||||||38.032/38.032|38.032/38.032\",\"hospitalCostScore\":\"\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45\",\"hospitalHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/2/2\",\"outpatientHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12\"},\"bairong_v2\":{\"cpusereva_insA1\":\"36\",\"cpusereva_insA2\":\"25\",\"cpusereva_insA3\":\"0.00\",\"cpusereva_insA4\":\"0.00\",\"cpusereva_insA5\":\"7266\",\"cpusereva_insA6\":\"121\",\"cpusereva_insA7\":\"0\",\"cpusereva_insA8\":\"0\",\"cpusereva_insA9\":\"144\",\"id_check_result\":\"1\",\"cpusereva_insA10\":\"0\",\"cpusereva_insA11\":\"178084020\",\"cpusereva_insA12\":\"\",\"cpusereva_insA13\":\"74\",\"cpusereva_insA14\":\"4356\",\"cpusereva_insA15\":\"9.00\",\"cpusereva_insA16\":\"9\",\"cpusereva_insA17\":\"4\",\"cpusereva_insA18\":\"16\",\"cpusereva_insA19\":\"36\",\"cpusereva_insA20\":\"36\",\"cpusereva_insA21\":\"25\",\"bfscoreintegrated\":\"0\",\"Flag_custportrait_fz\":\"1\"}}";



//        String syr ="{\"jindou_v2\":{\"icdScore\":\"||||98.013/36.047\",\"costScore\":\"0.0/0.0/0.0/0.0/46.0\",\"hospitalScore\":\"9641.000038\",\"frequencyScore\":\"0/0/0/0/2\"},\"bairong_v2\":{\"bfscoreintegrated\":\"0\",\"bftl_cell_eletail_num\":\"1\",\"bftl_cell_eletail_org\":\"1\",\"bftl_cell_eletail_lasttime\":\"2024-10-29\",\"bftl_cell_eletail_lasttype\":\"h\",\"bftl_cell_m6_nbank_passnum\":\"2\",\"bftl_cell_m6_nbank_passorg\":\"2\",\"bftl_cell_m6_nbank_passlendamt\":\"40\"}}";
//        String syr ="{\"lingtu_v2\":{\"hospitalIcd\":\"|||||||||\",\"hospitalIcdScore\":\"|||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"\",\"hospitalFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0\",\"outpatientIcd\":\"|||||||||\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0\",\"DsDetail\":[]},\"bairong_v2_portrait\":{\"FraudRelation_g\":{\"list_level\":\"10\",\"group_num\":\"a\"}},\"bairong_v2\":{},\"bairong_v2_insurance\":{\"error\":\"100002\"}}";
        insuredMap  = JacksonUtil.parseObject(syr,Map.class);


        System.out.println(JacksonUtil.toJsonStrWithFormat(insuredMap));


        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        final TkeScoreInfo tkeScoreInfo = JacksonUtil.parseObject(execute1, TkeScoreInfo.class);

        System.out.println(execute1);
        System.out.println(tkeScoreInfo);

    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
