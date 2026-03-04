package com.aviator.V008001;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.aviator.V003002.TkeRiskDetailInfo;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class V008001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/djbx_life_v008001_v1.av";


        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"yinshu\": {\"error\": \"未查询到记录\"}, \"tkeParam\": {\"insurePolicy\": null}, \"jindou_v3\": {\"DsDetail\": [{\"cost\": 4374.02, \"dischDate\": \"2019-08-14\", \"clinicDate\": \"2019-08-07\", \"medicalType\": \"住院\", \"hospitalName\": \"宜良县第一人民医院\", \"diagnosticCode\": \"K51.900y001\", \"diagnosticName\": \"溃疡性结肠炎\", \"diagnosticScore\": \"47.002\"}, {\"cost\": 9415.62, \"dischDate\": \"2019-08-19\", \"clinicDate\": \"2019-08-14\", \"medicalType\": \"住院\", \"hospitalName\": \"昆明医科大学第一附属医院\", \"diagnosticCode\": \"K51.903\", \"diagnosticName\": \"溃疡性结肠炎，重度\", \"diagnosticScore\": \"47.002\"}], \"hospitals\": [\"宜良县第一人民医院\", \"昆明医科大学第一附属医院\"], \"departments\": [], \"hospitalIcd\": \"||||||K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"K51.900y001\", \"K51.903\"], \"diagnosticNames\": [\"溃疡性结肠炎\", \"溃疡性结肠炎，重度\"], \"hospitalIcdScore\": \"||||||47.002|47.002|47.002|47.002|47.002|47.002|47.002|47.002|47.002\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"宜良县第一人民医院/昆明医科大学第一附属医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/2/2/2/2/2/2/2/2/2\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"lingtu_v2\": {\"DsDetail\": [], \"hospitals\": [], \"departments\": [], \"hospitalIcd\": \"||||||||||||||\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [], \"diagnosticNames\": [], \"hospitalIcdScore\": \"||||||||||||||\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2\": {\"IdTwo_z\": null, \"BehavioRisk_fz\": null, \"id_check_result\": \"1\", \"bfscoreintegrated\": \"0\"}, \"medicalSummary\": {\"DsDetail\": [{\"cost\": 4374.02, \"dischDate\": \"2019-08-14\", \"clinicDate\": \"2019-08-07\", \"medicalType\": \"住院\", \"hospitalName\": \"宜良县第一人民医院\", \"diagnosticCode\": \"K51.900y001\", \"diagnosticName\": \"溃疡性结肠炎\", \"diagnosticScore\": \"47.002\"}, {\"cost\": 9415.62, \"dischDate\": \"2019-08-19\", \"clinicDate\": \"2019-08-14\", \"medicalType\": \"住院\", \"hospitalName\": \"昆明医科大学第一附属医院\", \"diagnosticCode\": \"K51.903\", \"diagnosticName\": \"溃疡性结肠炎，重度\", \"diagnosticScore\": \"47.002\"}], \"hospitals\": [\"宜良县第一人民医院\", \"昆明医科大学第一附属医院\"], \"departments\": [], \"hospitalIcd\": \"||||||K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903|K51.900y001/K51.903\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"K51.900y001\", \"K51.903\"], \"diagnosticNames\": [\"溃疡性结肠炎\", \"溃疡性结肠炎，重度\"], \"hospitalIcdScore\": \"||||||47.002|47.002|47.002|47.002|47.002|47.002|47.002|47.002|47.002\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001/13789.640000000001\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"宜良县第一人民医院/昆明医科大学第一附属医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/2/2/2/2/2/2/2/2/2\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2_insurance\": {\"OccupationalRiskGradation\": {\"bus_type\": \"6851\", \"ind_cate1\": \"J\", \"ind_cate2\": \"68\", \"industryriskgrade\": \"1\", \"occupationalriskgrade\": \"A\"}}}";


         syr = syr.replaceAll("'","\"");

        insuredMap  = JacksonUtil.parseObject(syr,Map.class);

        System.out.println(JacksonUtil.toJsonStr(insuredMap));


        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        System.out.println(JacksonUtil.toJsonStr(execute1));
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }




}
