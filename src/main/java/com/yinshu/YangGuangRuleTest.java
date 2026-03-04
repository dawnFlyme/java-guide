package com.yinshu;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V003002.TkeRiskDetailInfo;
import com.aviator.expression.AviatorInit;
import com.datasource.DsUnifiedDetail;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;
import lombok.Data;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class YangGuangRuleTest {
    public static void main(String[] args) {
        System.out.println("hello world");

        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/tongfang_lt_v008001_v1.av";

        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        ExcelReader reader1 = ExcelUtil.getReader("/Users/xiaofei.zhang/Downloads/阳光定寿_含地区(56).xlsx", 0);

        List<OrgData> orgData = reader1.readAll(OrgData.class);



        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光合并_20260119154603.xlsx", 0);

        List<DsData> allData = reader.readAll(DsData.class);


        for (DsData allDatum : allData) {

            List<DsUnifiedDetail> unifiedDetails = JacksonUtil.parseList(allDatum.getMedicalSummary(), DsUnifiedDetail.class);


            OrgData orgDatum = orgData.stream().filter(x -> x.getIdMd5().equals(allDatum.getIdCard()) && x.getNameMd5().equals(allDatum.getName())).findFirst().orElse(null);
            if (orgDatum != null) {
                allDatum.setInsuranceDate(orgDatum.getEFF_DATE());
            }

            LocalDate insureTimeDate = allDatum.getInsuranceDate();
            if (allDatum.getInsuranceDate() != null && unifiedDetails != null) {
                unifiedDetails = unifiedDetails.stream().filter(x -> {
                    final String clinicDate = x.getClinicDate();
                    //没有就诊日期则纳入医疗数据
                    if (StrUtil.isBlank(clinicDate)) {
                        return true;
                    }
                    final LocalDate clinicDateDate = LocalDate.parse(clinicDate);
                    return clinicDateDate.isBefore(insureTimeDate);
                }).collect(Collectors.toList());
            }

            Map<String, Map<String, Object>> ruleParam = MedexDetailUtil.flatMedexRuleParam(unifiedDetails);

            allDatum.setRuleParam(JacksonUtil.toJsonStr(ruleParam));
            Object execute1 = compile1.execute(toEnvMap(ruleParam));

            TkeRiskDetailInfo tkeRiskInfo = JacksonUtil.parseObject(execute1, TkeRiskDetailInfo.class);

            String result = JacksonUtil.toJsonStr(execute1);
            System.out.println(result);
            allDatum.setResult(tkeRiskInfo.getRiskScore()+"");

        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光定寿结果_20260119154603.xlsx");
        writer.write(allData);
        writer.close();

    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


    @Data
    public static class DsData {
        private String idCard;
        private String name;
        private LocalDate insuranceDate;
        private String medicalSummary;
        private String ruleParam;
        private String result;
    }


    @Data
    public static class OrgData {
        private String idMd5;
        private String nameMd5;
        private LocalDate EFF_DATE;
    }


}
