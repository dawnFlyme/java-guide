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
        avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/ci_v008001_v2_detail.av";


        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();

        String syr = "{\"yinshu\": {\"error\": \"未查询到记录\"}, \"tkeParam\": {\"insurePolicy\": null}, \"jindou_v3\": {\"DsDetail\": [], \"hospitals\": [], \"departments\": [], \"hospitalIcd\": \"||||||||||||||\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [], \"diagnosticNames\": [], \"hospitalIcdScore\": \"||||||||||||||\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"lingtu_v2\": {\"DsDetail\": [{\"cost\": 3800.95, \"dischDate\": \"2017-04-24\", \"clinicDate\": \"2017-04-14\", \"medicalType\": \"住院\", \"hospitalName\": \"绥棱县人民医院\", \"diagnosticCode\": \"I63\", \"diagnosticName\": \"脑梗死/高血压病3级\", \"diagnosticScore\": \"92.004\"}], \"hospitals\": [\"绥棱县人民医院\"], \"departments\": [], \"hospitalIcd\": \"||||||||I63|I63|I63|I63|I63|I63|I63\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"I63\"], \"diagnosticNames\": [\"脑梗死\", \"高血压病3级\"], \"hospitalIcdScore\": \"||||||||92.004|92.004|92.004|92.004|92.004|92.004|92.004\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"绥棱县人民医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/1/1/1/1/1/1/1\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2\": {\"IdTwo_z\": null, \"BehavioRisk_fz\": null, \"id_check_result\": \"1\", \"bfscoreintegrated\": \"0\"}, \"medicalSummary\": {\"DsDetail\": [{\"cost\": 3800.95, \"dischDate\": \"2017-04-24\", \"clinicDate\": \"2017-04-14\", \"medicalType\": \"住院\", \"hospitalName\": \"绥棱县人民医院\", \"diagnosticCode\": \"I63\", \"diagnosticName\": \"脑梗死/高血压病3级\", \"diagnosticScore\": \"92.004\"}], \"hospitals\": [\"绥棱县人民医院\"], \"departments\": [], \"hospitalIcd\": \"||||||||I63|I63|I63|I63|I63|I63|I63\", \"outpatientIcd\": \"||||||||||||||\", \"diagnosticCodes\": [\"I63\"], \"diagnosticNames\": [\"脑梗死\", \"高血压病3级\"], \"hospitalIcdScore\": \"||||||||92.004|92.004|92.004|92.004|92.004|92.004|92.004\", \"hospitalCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95/3800.95\", \"outpatientIcdScore\": \"||||||||||||||\", \"outpatientCostScore\": \"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\", \"hospitalHospitalScore\": \"绥棱县人民医院\", \"hospitalFrequencyScore\": \"0/0/0/0/0/0/0/0/1/1/1/1/1/1/1\", \"outpatientHospitalScore\": \"\", \"outpatientFrequencyScore\": \"0/0/0/0/0/0/0/0/0/0/0/0/0/0/0\"}, \"bairong_v2_insurance\": {\"error\": \"100002\"}}";

        syr= "{\"tkeParam\":{\"insurePolicy\":1000000},\"yifangjs\":{\"DsDetail\":[{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"department\":\"\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"N39.9/N13.3/Z96.0\",\"diagnosticName\":\"泌尿系统未特指的疾患/其他和未特指的肾盂积水/具有泌尿生殖器植入物\",\"diagnosticScore\":\"61.009/69.004/90.049\"},{\"cost\":1000,\"dischDate\":\"\",\"clinicDate\":\"2024-08-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"仁怀市盐津街道社区卫生服务中心\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"30\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"N13.3\",\"diagnosticName\":\"其他和未特指的肾盂积水\",\"diagnosticScore\":\"69.004\"},{\"cost\":0,\"dischDate\":\"\",\"clinicDate\":\"2025-12-18\",\"medicalType\":\"门诊\",\"hospitalName\":\"贵州茅台医院\",\"diagnosticCode\":\"K52.9\",\"diagnosticName\":\"未特指的非感染性胃肠炎和结肠炎\",\"diagnosticScore\":\"47.003\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"Z96.0\",\"diagnosticName\":\"具有泌尿生殖器植入物\",\"diagnosticScore\":\"90.049\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"Z96.0\",\"diagnosticName\":\"具有泌尿生殖器植入物\",\"diagnosticScore\":\"90.049\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"N13.3\",\"diagnosticName\":\"其他和未特指的肾盂积水\",\"diagnosticScore\":\"69.004\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"N39.9\",\"diagnosticName\":\"泌尿系统未特指的疾患\",\"diagnosticScore\":\"61.009\"}],\"hospitals\":[\"遵义医科大学附属医院\",\"仁怀市盐津街道社区卫生服务中心\",\"贵州茅台医院\"],\"departments\":[],\"hospitalIcd\":\"|||N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0\",\"outpatientIcd\":\"K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9\",\"diagnosticCodes\":[\"N39.9\",\"N13.3\",\"K52.9\",\"Z96.0\"],\"diagnosticNames\":[\"泌尿系统未特指的疾患\",\"其他和未特指的肾盂积水\",\"未特指的非感染性胃肠炎和结肠炎\",\"具有泌尿生殖器植入物\"],\"hospitalIcdScore\":\"|||61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003|30/47.003\",\"outpatientCostScore\":\"0.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0\",\"hospitalHospitalScore\":\"遵义医科大学附属医院\",\"hospitalFrequencyScore\":\"0/0/0/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"贵州茅台医院/仁怀市盐津街道社区卫生服务中心\",\"outpatientFrequencyScore\":\"1/2/2/2/2/2/2/2/2/2/2/2/2/2/2\"},\"medicalSummary\":{\"DsDetail\":[{\"cost\":0,\"dischDate\":\"\",\"clinicDate\":\"2025-12-18\",\"medicalType\":\"门诊\",\"hospitalName\":\"贵州茅台医院\",\"diagnosticCode\":\"K52.9\",\"diagnosticName\":\"未特指的非感染性胃肠炎和结肠炎\",\"diagnosticScore\":\"47.003\"},{\"cost\":0,\"dischDate\":\"2022-11-01\",\"clinicDate\":\"2022-10-23\",\"department\":\"\",\"medicalType\":\"住院\",\"hospitalName\":\"遵义医科大学附属医院\",\"diagnosticCode\":\"N39.9/N13.3/Z96.0\",\"diagnosticName\":\"泌尿系统未特指的疾患/其他和未特指的肾盂积水/具有泌尿生殖器植入物\",\"diagnosticScore\":\"61.009/69.004/90.049\"},{\"cost\":1000,\"dischDate\":\"\",\"clinicDate\":\"2024-08-29\",\"medicalType\":\"门诊\",\"hospitalName\":\"仁怀市盐津街道社区卫生服务中心\",\"diagnosticCode\":\"\",\"diagnosticName\":\"\",\"diagnosticScore\":\"30\"}],\"hospitals\":[\"贵州茅台医院\",\"遵义医科大学附属医院\",\"仁怀市盐津街道社区卫生服务中心\"],\"departments\":[],\"hospitalIcd\":\"|||N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0|N39.9/N13.3/Z96.0\",\"outpatientIcd\":\"K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9|K52.9\",\"diagnosticCodes\":[\"K52.9\",\"N39.9\",\"N13.3\",\"Z96.0\"],\"diagnosticNames\":[\"未特指的非感染性胃肠炎和结肠炎\",\"泌尿系统未特指的疾患\",\"其他和未特指的肾盂积水\",\"具有泌尿生殖器植入物\"],\"hospitalIcdScore\":\"|||61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049|61.009/69.004/90.049\",\"hospitalCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"outpatientIcdScore\":\"47.003|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30|47.003/30\",\"outpatientCostScore\":\"0.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0/1000.0\",\"hospitalHospitalScore\":\"遵义医科大学附属医院\",\"hospitalFrequencyScore\":\"0/0/0/1/1/1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"贵州茅台医院/仁怀市盐津街道社区卫生服务中心\",\"outpatientFrequencyScore\":\"1/2/2/2/2/2/2/2/2/2/2/2/2/2/2\"}}";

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
