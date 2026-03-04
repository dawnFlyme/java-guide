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


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/apa_zh_v007002.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr ="{\"tkeParam\":{},\"lingtu_v3\":{\"DsDetail\":[],\"hospitals\":[],\"departments\":[],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[],\"diagnosticNames\":[],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"\",\"hospitalFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"},\"bairong_v2\":{\"id_check_result\":\"1\",\"bfscoreintegrated\":\"0\",\"bftl_id_eletail_num\":\"5\",\"bftl_id_eletail_org\":\"2\",\"bftl_id_eletail_lasttime\":\"2025-10-20\",\"bftl_id_eletail_lasttype\":\"a\",\"bftl_id_m6_nbank_passnum\":\"3\",\"bftl_id_m6_nbank_passorg\":\"3\",\"bftl_id_m6_nbank_passlendamt\":\"61\"},\"medicalSummary\":{\"DsDetail\":[{\"cost\":9566.78,\"clinicDate\":\"2025-10-30\",\"department\":\"\",\"medicalType\":\"住院\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":55,\"clinicDate\":\"2025-11-14\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":132.16,\"clinicDate\":\"2025-11-24\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":89.7,\"clinicDate\":\"2025-10-22\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":129.6,\"clinicDate\":\"2025-11-11\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":8,\"clinicDate\":\"2025-10-28\",\"department\":\"普通外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"iWDazwVba7G\",\"hospitalName\":\"西安交通大学第一附属医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":34,\"clinicDate\":\"2025-10-28\",\"department\":\"泌尿外科\",\"medicalType\":\"门诊\",\"hospitalCode\":\"8SZ0djBFYs7\",\"hospitalName\":\"三原县医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":117.64,\"clinicDate\":\"2025-10-30\",\"department\":\"心血管病医院门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":15,\"clinicDate\":\"2025-10-29\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":109.4,\"clinicDate\":\"2025-10-24\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":183.6,\"clinicDate\":\"2025-11-17\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":55,\"clinicDate\":\"2025-11-21\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":50,\"clinicDate\":\"2025-10-27\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"}],\"hospitals\":[\"西安市中医医院\",\"北京大学首钢医院\",\"西安交通大学第一附属医院\",\"三原县医院\"],\"departments\":[\"肛肠病医院一病区门诊\",\"胃肠外科门诊\",\"普通外科门诊\",\"泌尿外科\",\"心血管病医院门诊\"],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[],\"diagnosticNames\":[],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999/979.0999999999999\",\"hospitalHospitalScore\":\"西安市中医医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"西安市中医医院/北京大学首钢医院/西安交通大学第一附属医院/三原县医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12/12/12/12/12/12\"},\"leyue_v2_national\":{\"DsDetail\":[{\"cost\":9566.78,\"clinicDate\":\"2025-10-30\",\"department\":\"\",\"medicalType\":\"住院\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":132.16,\"clinicDate\":\"2025-11-24\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":109.4,\"clinicDate\":\"2025-10-24\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":129.6,\"clinicDate\":\"2025-11-11\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":34,\"clinicDate\":\"2025-10-28\",\"department\":\"泌尿外科\",\"medicalType\":\"门诊\",\"hospitalCode\":\"8SZ0djBFYs7\",\"hospitalName\":\"三原县医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":8,\"clinicDate\":\"2025-10-28\",\"department\":\"普通外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"iWDazwVba7G\",\"hospitalName\":\"西安交通大学第一附属医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":50,\"clinicDate\":\"2025-10-27\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":183.6,\"clinicDate\":\"2025-11-17\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":117.64,\"clinicDate\":\"2025-10-30\",\"department\":\"心血管病医院门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":89.7,\"clinicDate\":\"2025-10-22\",\"department\":\"胃肠外科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5aJUalC7u60\",\"hospitalName\":\"北京大学首钢医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":55,\"clinicDate\":\"2025-11-14\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":15,\"clinicDate\":\"2025-10-29\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":55,\"clinicDate\":\"2025-11-21\",\"department\":\"肛肠病医院一病区门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"kCZTsYxV5lR\",\"hospitalName\":\"西安市中医医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"}],\"hospitals\":[\"西安市中医医院\",\"北京大学首钢医院\",\"三原县医院\",\"西安交通大学第一附属医院\"],\"departments\":[\"肛肠病医院一病区门诊\",\"胃肠外科门诊\",\"泌尿外科\",\"普通外科门诊\",\"心血管病医院门诊\"],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"||||||||||||||\",\"diagnosticCodes\":[],\"diagnosticNames\":[],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78/9566.78\",\"outpatientIcdScore\":\"||||||||||||||\",\"outpatientCostScore\":\"979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1/979.1\",\"hospitalHospitalScore\":\"西安市中医医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"西安市中医医院/北京大学首钢医院/三原县医院/西安交通大学第一附属医院\",\"outpatientFrequencyScore\":\"12/12/12/12/12/12/12/12/12/12/12/12/12/12/12\"},\"bairong_v2_portrait\":{\"FraudRelation_g\":{\"group_num\":\"a\",\"list_level\":\"6\"}},\"bairong_v2_insurance\":{\"error\":\"100002\"}}";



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
