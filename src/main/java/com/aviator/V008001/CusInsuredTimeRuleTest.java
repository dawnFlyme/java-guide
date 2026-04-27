package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V003002.icdconvert.DsIcdCodeAndScoreConvert;
import com.aviator.expression.AviatorInit;
import com.datasource.DsUnifiedDetail;
import com.datasource.chechen.DataSourceCode;
import com.datasource.util.DsDetailDealUtil;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CusInsuredTimeRuleTest {

    public static String fileName = "商涌返回.xlsx";
    public static void main(String[] args) {
        CusInsuredTimeRuleTest cusInsuredTimeRuleTest = new CusInsuredTimeRuleTest();



        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Downloads/"+fileName);
        List<Map<String, Object>> items = reader.readAll();
        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/大家定寿v8.2LTV008002_v2.av";
        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        cusInsuredTimeRuleTest.processRuleExecute(items,compile1);

    }

    public void processRuleExecute(List<Map<String, Object>> item, Expression compile) {

        for (Map<String, Object> medexMap : item) {
            //获取投保时间
            String insureTime = medexMap.get("insureTime") != null ? medexMap.get("insureTime").toString() : "";
            LocalDate insureTimeDate ;
            if (StrUtil.isNotBlank(insureTime)) {
                insureTime = insureTime.substring(0, 10);
                insureTimeDate = LocalDate.parse(insureTime);
                System.out.println(insureTimeDate);
            } else {
                insureTimeDate = null;
            }
            Object execute = null;

            try {

                Map<String, Map<String, Object>> outputMapScore = new HashMap<>();

                final Object dsDetail = medexMap.get("ds_param_input");

                String dsDetailStr = StrUtil.isNotBlank(dsDetail.toString()) ? dsDetail.toString() : "[]";
                dsDetailStr = dsDetailStr.replaceAll("'", "\"");
                List<DsUnifiedDetail> unifiedDetails = JacksonUtil.parseList(dsDetailStr, DsUnifiedDetail.class);
                //获取投保时间之前的医疗数据
                if (insureTimeDate != null && unifiedDetails != null) {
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

                unifiedDetails =  unifiedDetails.stream().peek(x ->{
                    String diagnosticCode = x.getDiagnosticCode();
                    if (StrUtil.isNotBlank(diagnosticCode)){
                        String diagnosticScore= Arrays.stream(diagnosticCode.split("/")).map(DsIcdCodeAndScoreConvert::getIcdScoreByCode).collect(Collectors.joining("/"));
                        x.setDiagnosticScore( diagnosticScore);
                    }
                }).collect(Collectors.toList());

                DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(unifiedDetails);
                Map<String, Object> newMap = JacksonUtil.parseObject(unifiedRuleParam, Map.class);
                newMap.put("DsDetail", unifiedDetails);


                outputMapScore.put("lingtu_v2", newMap);

                Map<String, Map<String, Object>> finalOutputMapScore = MedexDetailUtil.flatMedexRuleParam(outputMapScore);


                //移除医疗数据源
                Map<String, Map<String, Object>> ruleParam = new HashMap<>();
                ruleParam.put("medicalSummary", finalOutputMapScore.get("medicalSummary"));

                //移除非医疗数据源
                List<DataSourceCode> noMedexDs = Arrays.stream(DataSourceCode.values()).filter(x -> !x.getType().equals("medex")).collect(Collectors.toList());
                noMedexDs.forEach(x -> {
                    if (finalOutputMapScore.containsKey(x.getCode())) {
                        ruleParam.put(x.getCode(), finalOutputMapScore.get(x.getCode()));
                    }
                });

                String ruleParamStr = JacksonUtil.toJsonStr(ruleParam);
                assert ruleParamStr != null;
                medexMap.put("ruleParam", ruleParamStr.length() > 32766 ? ruleParamStr.substring(0, 1000) : ruleParamStr);

                System.out.printf("[processRuleExecute] ruleParam: %s", ruleParamStr);

                execute = compile.execute(toEnvMap(ruleParam));
            } catch (Exception e) {
                System.out.printf("[processRuleExecute] rule execute error:%s,execute item %s", e, medexMap);
            }
            System.out.printf("[processRuleExecute] rule execute result: %s", execute);

            if (execute instanceof Map) {
                medexMap.put("newRiskScore",( (Map) execute).get("riskScore"));
            } else {
                medexMap.put("newRiskScore", "结果异常");
            }
        }

        ExcelWriter excelWriter = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/当前时间"+fileName);

        excelWriter.write(item, true);

        excelWriter.close();


    }


    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }
}
