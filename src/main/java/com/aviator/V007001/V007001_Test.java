package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V007001_Test {
    public static void main(String[] args) {


        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V007001\\med_sub_v007001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

//        String syr = "{\"lingtu_v2\":{\"DsDetail\":[{\"cost\":5888.34,\"dischDate\":\"2022-09-12\",\"clinicDate\":\"2022-09-04\",\"medicalType\":\"住院\",\"hospitalName\":\"鄂州市中心医院\",\"diagnosticCode\":\"O36.303/O36.303\",\"diagnosticName\":\"慢性胎心型胎儿宫内窘迫/慢性胎心型胎儿宫内窘迫\",\"diagnosticScore\":\"38.032/38.032\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2024-05-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":2328.58,\"dischDate\":\"2024-08-30\",\"clinicDate\":\"2024-08-25\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-22\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":337.68,\"dischDate\":\"\",\"clinicDate\":\"2024-05-21\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":255.72,\"dischDate\":\"\",\"clinicDate\":\"2024-03-26\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":2.38,\"dischDate\":\"\",\"clinicDate\":\"2023-12-01\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":4.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-04\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-13\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":31.38,\"dischDate\":\"\",\"clinicDate\":\"2024-07-16\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-11-08\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":21.5,\"dischDate\":\"\",\"clinicDate\":\"2023-12-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"武汉大学中南医院\"},{\"cost\":250.71,\"dischDate\":\"\",\"clinicDate\":\"2024-01-09\",\"medicalType\":\"门诊\",\"hospitalName\":\"鄂州市中心医院\"},{\"cost\":27458.71,\"dischDate\":\"2024-08-14\",\"clinicDate\":\"2024-08-04\",\"medicalType\":\"住院\",\"hospitalName\":\"武汉大学中南医院\"}],\"hospitalIcdScore\":\"39|41|45||||||38.032/38.032|38.032/38.032\",\"hospitalCostScore\":\"\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45/3318.45\",\"hospitalHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/2/2\",\"outpatientHospitalScore\":\"武汉大学中南医院/鄂州市中心医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12\"},\"bairong_v2\":{\"cpusereva_insA1\":\"36\",\"cpusereva_insA2\":\"25\",\"cpusereva_insA3\":\"0.00\",\"cpusereva_insA4\":\"0.00\",\"cpusereva_insA5\":\"7266\",\"cpusereva_insA6\":\"121\",\"cpusereva_insA7\":\"0\",\"cpusereva_insA8\":\"0\",\"cpusereva_insA9\":\"144\",\"id_check_result\":\"1\",\"cpusereva_insA10\":\"0\",\"cpusereva_insA11\":\"178084020\",\"cpusereva_insA12\":\"\",\"cpusereva_insA13\":\"74\",\"cpusereva_insA14\":\"4356\",\"cpusereva_insA15\":\"9.00\",\"cpusereva_insA16\":\"9\",\"cpusereva_insA17\":\"4\",\"cpusereva_insA18\":\"16\",\"cpusereva_insA19\":\"36\",\"cpusereva_insA20\":\"36\",\"cpusereva_insA21\":\"25\",\"bfscoreintegrated\":\"0\",\"Flag_custportrait_fz\":\"1\"}}";

        String syr = "{\"leyue_v2\":{\"hospitalIcdScore\":\"|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"中国人民解放军联勤保障部队第九〇〇医院仓山院区\",\"hospitalFrequencyScore\":\"0/1/1/1/1/1/1/1/1/1\",\"outpatientIcdScore\":\"|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientHospitalScore\":\"福州鼓楼瑞来春堂中医门诊部\",\"outpatientFrequencyScore\":\"0/7/7/7/7/7/7/7/7/7\",\"DsDetail\":[{\"clinicDate\":\"2023-08-26\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-06-10\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-02-27\",\"medicalType\":\"住院\",\"diagnosticName\":\"高血压3级\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"中国人民解放军联勤保障部队第九〇〇医院仓山院区\",\"hospitalCode\":\"aJ8syILX7Jh\",\"cost\":0.0},{\"clinicDate\":\"2023-07-20\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-07-04\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-06-01\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-08-08\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"},{\"clinicDate\":\"2023-06-20\",\"medicalType\":\"门诊\",\"diagnosticName\":\"高血压\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalName\":\"福州鼓楼瑞来春堂中医门诊部\",\"hospitalCode\":\"6sgww6S7Yv1\"}]},\"yilianzhong\":{\"hospitalIcdScore\":\"|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001|82.001\",\"hospitalCostScore\":\"0.0/7316.1/7316.1/7316.1/7316.1/7316.1/7316.1/7316.1/7316.1/7316.1\",\"hospitalHospitalScore\":\"35.00419\",\"hospitalFrequencyScore\":\"0/1/1/1/1/1/1/1/1/1\",\"outpatientIcdScore\":\"49.004/82.001|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004|82.001/49.004\",\"outpatientCostScore\":\"1717.76/5548.88/5548.88/5548.88/5548.88/5548.88/5548.88/5548.88/5548.88/5548.88\",\"outpatientHospitalScore\":\"100/35.00123/35.00043\",\"outpatientFrequencyScore\":\"8/15/15/15/15/15/15/15/15/15\",\"DsDetail\":[{\"clinicDate\":\"2023-02-27\",\"dischDate\":\"2023-03-07\",\"medicalType\":\"住院\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00419\",\"cost\":7316.1},{\"clinicDate\":\"2023-06-01\",\"dischDate\":\"2023-06-01\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":377.63},{\"clinicDate\":\"2023-06-10\",\"dischDate\":\"2023-06-10\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":440.99},{\"clinicDate\":\"2023-06-20\",\"dischDate\":\"2023-06-20\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":522.57},{\"clinicDate\":\"2023-07-04\",\"dischDate\":\"2023-07-04\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":548.72},{\"clinicDate\":\"2023-07-20\",\"dischDate\":\"2023-07-20\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":578.09},{\"clinicDate\":\"2023-08-08\",\"dischDate\":\"2023-08-08\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":653.2},{\"clinicDate\":\"2023-08-26\",\"dischDate\":\"2023-08-26\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00043\",\"cost\":709.92},{\"clinicDate\":\"2024-06-17\",\"dischDate\":\"2024-06-17\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":216.07},{\"clinicDate\":\"2024-06-20\",\"dischDate\":\"2024-06-20\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":198.1},{\"clinicDate\":\"2024-06-24\",\"dischDate\":\"2024-06-24\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":200.57},{\"clinicDate\":\"2024-07-01\",\"dischDate\":\"2024-07-01\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":199.1},{\"clinicDate\":\"2024-07-04\",\"dischDate\":\"2024-07-04\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":200.57},{\"clinicDate\":\"2024-07-08\",\"dischDate\":\"2024-07-08\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"A03\",\"diagnosticScore\":\"49.004\",\"hospitalCode\":\"100\",\"cost\":200.57},{\"clinicDate\":\"2024-08-20\",\"dischDate\":\"2024-08-20\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00123\",\"cost\":317.0},{\"clinicDate\":\"2024-08-21\",\"dischDate\":\"2024-08-21\",\"medicalType\":\"门诊\",\"diagnosticCode\":\"I10\",\"diagnosticScore\":\"82.001\",\"hospitalCode\":\"35.00123\",\"cost\":185.78}]}}";


        insuredMap  = JacksonUtil.parseObject(syr,Map.class);

        Map<String, Object> modelParam = new HashMap<>();

        //跑新模型条件:微保合作方 & 产品TCTB19、TCEB26 & 地址为北上广深

        //aegonthtf  WeChat
        modelParam.put("partnerCode", "WeChat");
        modelParam.put("productCode", "TCEB26");
        modelParam.put("insureProvince", 11);
        modelParam.put("insureCity", 44032);

        insuredMap.put("tkeParam", modelParam);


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
