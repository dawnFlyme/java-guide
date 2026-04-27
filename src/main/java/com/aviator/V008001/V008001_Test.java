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


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/大家重疾v8.2CIV008002_v4.av";
        avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/lt_v008002_detail.av";


        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"yinshu\": {\"error\": \"未查询到记录\"}, \"tkeParam\": {\"insurePolicy\": null}, \"jindou_v3\": {\"DsDetail\": [], \"hospitals\": [], \"departments\": [], \"hospitalIcd\": \"||||||||||||||\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [], \"diagnosticNames\": [], \"hospitalIcdScore\": \"||||||||||||||\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"lingtu_v2\": {\"DsDetail\": [{\"cost\": 3800.95, \"dischDate\": \"2017-04-24\", \"clinicDate\": \"2017-04-14\", \"medicalType\": \"住院\", \"hospitalName\": \"绥棱县人民医院\", \"diagnosticCode\": \"I63\", \"diagnosticName\": \"脑梗死/高血压病3级\", \"diagnosticScore\": \"92.004\"}], \"hospitals\": [\"绥棱县人民医院\"], \"departments\": [], \"hospitalIcd\": \"||||||||I63|I63|I63|I63|I63|I63|I63\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"I63\"], \"diagnosticNames\": [\"脑梗死\", \"高血压病3级\"], \"hospitalIcdScore\": \"||||||||92.004|92.004|92.004|92.004|92.004|92.004|92.004\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"绥棱县人民医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/1/1/1/1/1/1/1\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2\": {\"IdTwo_z\": null, \"BehavioRisk_fz\": null, \"id_check_result\": \"1\", \"bfscoreintegrated\": \"0\"}, \"medicalSummary\": {\"DsDetail\": [{\"cost\": 3800.95, \"dischDate\": \"2017-04-24\", \"clinicDate\": \"2017-04-14\", \"medicalType\": \"住院\", \"hospitalName\": \"绥棱县人民医院\", \"diagnosticCode\": \"I63\", \"diagnosticName\": \"脑梗死/高血压病3级\", \"diagnosticScore\": \"92.004\"}], \"hospitals\": [\"绥棱县人民医院\"], \"departments\": [], \"hospitalIcd\": \"||||||||I63|I63|I63|I63|I63|I63|I63\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"I63\"], \"diagnosticNames\": [\"脑梗死\", \"高血压病3级\"], \"hospitalIcdScore\": \"||||||||92.004|92.004|92.004|92.004|92.004|92.004|92.004\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"绥棱县人民医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/1/1/1/1/1/1/1\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2_insurance\": {\"error\": \"100002\"}}";

        syr= "{\"leyue_v2\":{\"DsDetail\":[{\"cost\":0,\"clinicDate\":\"2026-04-10\",\"department\":\"乳腺癌筛查门诊（妇产院区）\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":0,\"clinicDate\":\"2026-04-15\",\"department\":\"乳腺病房门诊（妇产院区）\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"N63\",\"diagnosticName\":\"乳房结节\",\"diagnosticScore\":\"60.016\"},{\"cost\":0,\"dischDate\":\"2026-04-22\",\"clinicDate\":\"2026-04-15\",\"department\":\"乳腺病房（妇产院区）\",\"medicalType\":\"住院\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"\",\"diagnosticName\":\"乳腺结节\",\"diagnosticScore\":\"\"},{\"cost\":0,\"clinicDate\":\"2024-09-29\",\"department\":\"张前路-妇科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"6dQ3yI9r8eh\",\"hospitalName\":\"大连医科大学附属第一医院\",\"diagnosticCode\":\"N72\",\"diagnosticName\":\"(N72.x00)宫颈炎性疾病\",\"diagnosticScore\":\"60.02\"}],\"hospitals\":[\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"大连医科大学附属第一医院\"],\"departments\":[\"乳腺癌筛查门诊（妇产院区）\",\"乳腺病房门诊（妇产院区）\",\"乳腺病房（妇产院区）\",\"张前路-妇科门诊\"],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"N63|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72|N63/N72\",\"diagnosticCodes\":[\"N63\",\"N72\"],\"diagnosticNames\":[\"乳房结节\",\"乳腺结节\",\"(N72.x00)宫颈炎性疾病\"],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"60.016|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02|60.016/60.02\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"大连市妇女儿童医疗中心（集团）-FCYQ/大连医科大学附属第一医院\",\"outpatientFrequencyScore\":\"2/3/3/3/3/3/3/3/3/3/3/3/3/3/3\"},\"tkeParam\":{\"insureCity\":2102,\"partnerCode\":\"IBCMB\",\"productCode\":\"TCEB33\",\"insureProvince\":21},\"yinshu_v3\":{\"error\":\"未查询到医疗数据\"},\"bairong_v2\":{\"bfscoreintegrated\":\"0\",\"bftl_id_m6_nbank_passnum\":\"1\",\"bftl_id_m6_nbank_passorg\":\"1\",\"bftl_cell_m6_nbank_passnum\":\"1\",\"bftl_cell_m6_nbank_passorg\":\"1\",\"bftl_id_m6_nbank_passlendamt\":\"5\",\"bftl_cell_m6_nbank_passlendamt\":\"5\"},\"medicalSummary\":{\"DsDetail\":[{\"cost\":0,\"clinicDate\":\"2024-09-29\",\"department\":\"张前路-妇科门诊\",\"medicalType\":\"门诊\",\"hospitalCode\":\"6dQ3yI9r8eh\",\"hospitalName\":\"大连医科大学附属第一医院\",\"diagnosticCode\":\"N72\",\"diagnosticName\":\"(N72.x00)宫颈炎性疾病\",\"diagnosticScore\":\"60.02\"},{\"cost\":0,\"dischDate\":\"2026-04-22\",\"clinicDate\":\"2026-04-15\",\"department\":\"乳腺病房（妇产院区）\",\"medicalType\":\"住院\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"\",\"diagnosticName\":\"乳腺结节\",\"diagnosticScore\":\"\"},{\"cost\":0,\"clinicDate\":\"2026-04-10\",\"department\":\"乳腺癌筛查门诊（妇产院区）\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"\"},{\"cost\":0,\"clinicDate\":\"2026-04-15\",\"department\":\"乳腺病房门诊（妇产院区）\",\"medicalType\":\"门诊\",\"hospitalCode\":\"5gCRg7UJdjP\",\"hospitalName\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"diagnosticCode\":\"N63\",\"diagnosticName\":\"乳房结节\",\"diagnosticScore\":\"60.016\"}],\"hospitals\":[\"大连医科大学附属第一医院\",\"大连市妇女儿童医疗中心（集团）-FCYQ\"],\"departments\":[\"张前路-妇科门诊\",\"乳腺病房（妇产院区）\",\"乳腺癌筛查门诊（妇产院区）\",\"乳腺病房门诊（妇产院区）\"],\"hospitalIcd\":\"||||||||||||||\",\"outpatientIcd\":\"N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63|N72/N63\",\"diagnosticCodes\":[\"N72\",\"N63\"],\"diagnosticNames\":[\"(N72.x00)宫颈炎性疾病\",\"乳腺结节\",\"乳房结节\"],\"hospitalIcdScore\":\"||||||||||||||\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016|60.02/60.016\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"大连市妇女儿童医疗中心（集团）-FCYQ\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"大连市妇女儿童医疗中心（集团）-FCYQ/大连医科大学附属第一医院\",\"outpatientFrequencyScore\":\"2/3/3/3/3/3/3/3/3/3/3/3/3/3/3\"},\"bairong_v2_insurance\":{\"OccupationalRiskGradation\":{\"bus_type\":\"6560\",\"ind_cate1\":\"I\",\"ind_cate2\":\"65\",\"industryriskgrade\":\"1\",\"occupationalriskgrade\":\"A\"}},\"rongxin_IdCardTwoCheck\":{\"id_check_result\":1}}";

         syr = syr.replaceAll("'","\"");

        insuredMap  = JacksonUtil.parseObject(syr,Map.class);

//        insuredMap.remove("Cbit_LifeInsurance");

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
