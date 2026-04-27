package com.taiping;

import cn.hutool.core.date.DateUtil;
import com.aviator.V003002.icdconvert.DsIcdCodeAndScoreConvert;
import com.datasource.DsUnifiedDetail;
import com.datasource.util.DsDetailDealUtil;
import com.dsjson.DataSourceCode;
import com.google.common.base.Throwables;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MedexDetailUtil {

    private static final Logger logger = LoggerFactory.getLogger(MedexDetailUtil.class);

    private static final String MEDEX_DS_SUMMARY_KEY = "medicalSummary";
    private static final String MEDEX_DS_DETAIL_KEY = "DsDetail";

    public static List<TkeRiskInfo> buildMedexInfo(Map<String, Map<String, Object>> outputMapScore) {

        List<TkeRiskInfo> riskInfoList = new ArrayList<>();

        outputMapScore.values().removeIf(Objects::isNull);

        //提取 医疗数据源
        final List<String> includeMedexDs = Arrays.stream(DataSourceCode.values()).filter(x -> "medex".equals(x.getType())).map(DataSourceCode::getCode).collect(Collectors.toList());

        outputMapScore.keySet().stream().filter(includeMedexDs::contains).forEach(dsKey -> {
            final Map<String, Object> medexMap = outputMapScore.getOrDefault(dsKey, new HashMap<>());
            if (medexMap != null) {
                List<TkeRiskInfo> riskTempList = new ArrayList<>();

                logger.info("[buildClaimMedexInfo] dsKey is {} , medex info is {}", dsKey, medexMap);
                //当存在明细数据源时,金豆V3 乐约V2 易联众 等
                if (medexMap.containsKey("DsDetail")) {
                    final List<DsUnifiedDetail> unifiedDetails =  JacksonUtil.parseList (medexMap.getOrDefault("DsDetail", null),DsUnifiedDetail.class);
                    if (unifiedDetails != null && !unifiedDetails.isEmpty()) {
                        if (dsKey.equals(DataSourceCode.YLZ.getCode())) {
                            try {
                                final List<String> hospitalCodes = unifiedDetails.stream().map(DsUnifiedDetail::getHospitalCode).distinct().collect(Collectors.toList());
                                Map<String, String> hospitalMapping = new HashMap<>(hospitalCodes.size());
                                //处理未标准化的数据
                                unifiedDetails.forEach(x -> {
                                    TkeRiskInfo tkeRiskInfo = new TkeRiskInfo();
                                    tkeRiskInfo.setDiagnosticName(MedexDsCommonUtil.queryIcdNameByScore(x.getDiagnosticScore()));
                                    tkeRiskInfo.setDiagnosticCode(x.getDiagnosticCode());

                                    tkeRiskInfo.setClinicDate(x.getClinicDate());
                                    tkeRiskInfo.setDischDate(x.getDischDate());
                                    tkeRiskInfo.setCost(x.getCost());
                                    tkeRiskInfo.setMedicalType(x.getMedicalType());
                                    tkeRiskInfo.setHospitalName(hospitalMapping.getOrDefault(x.getHospitalCode(), ""));
                                    riskTempList.add(tkeRiskInfo);
                                });
                            } catch (Exception e) {
                                logger.error("[buildClaimMedexInfo] 易联众数据源解析失败 error is {}", Throwables.getStackTraceAsString(e));
                            }
                        } else {
                            unifiedDetails.forEach(x -> {
                                TkeRiskInfo tkeRiskInfo = new TkeRiskInfo();
                                tkeRiskInfo.setClinicDate(x.getClinicDate());
                                tkeRiskInfo.setDischDate(x.getDischDate());
                                tkeRiskInfo.setMedicalType(x.getMedicalType());
                                tkeRiskInfo.setDiagnosticName(x.getDiagnosticName());
                                tkeRiskInfo.setDiagnosticCode(x.getDiagnosticCode());
                                tkeRiskInfo.setHospitalName(x.getHospitalName());
                                tkeRiskInfo.setCost(x.getCost());
                                riskTempList.add(tkeRiskInfo);
                            });
                        }
                    }
                } else {
                }
                riskInfoList.addAll(riskTempList);
            }
        });

        return riskInfoList;
    }
    public static Map<String, Map<String, Object>> flatMedexRuleParam(Map<String, Map<String, Object>> outputMapScore) {
        outputMapScore.values().removeIf(Objects::isNull);

        Map<String, Map<String, Object>> finalOutputMapScore = new HashMap<>(outputMapScore);

        //提取 医疗数据源
        final List<String> includeMedexDs = Arrays.stream(DataSourceCode.values()).filter(x -> "medex".equals(x.getType())).map(DataSourceCode::getCode).collect(Collectors.toList());

        //获取当前医疗数据源的个数
        List<String> medexDsKeys = outputMapScore.keySet().stream().filter(includeMedexDs::contains).collect(Collectors.toList());

        if (medexDsKeys.isEmpty()) {
            return finalOutputMapScore;
        }

        //多个医疗数据源合并处理
        List<DsUnifiedDetail> allMedex = new ArrayList<>();
        outputMapScore.keySet().stream().filter(includeMedexDs::contains).forEach(dsKey -> {
            final Map<String, Object> medexMap = outputMapScore.getOrDefault(dsKey, new HashMap<>());
            if (medexMap != null) {
                if (medexMap.containsKey(MEDEX_DS_DETAIL_KEY)) {
                    final List<DsUnifiedDetail> unifiedDetails = (List<DsUnifiedDetail>) medexMap.getOrDefault(MEDEX_DS_DETAIL_KEY, null);
                    List<DsUnifiedDetail> dsUnifiedDetailList= JacksonUtil.parseList(unifiedDetails, DsUnifiedDetail.class);
                    if (dsUnifiedDetailList != null && !dsUnifiedDetailList.isEmpty()) {
                        allMedex.addAll(dsUnifiedDetailList);
                    }
                }
            }
        });
        List<DsUnifiedDetail> summaryList = allMedex.stream().distinct().collect(Collectors.toList());

        //医疗数据查询后，按就诊日期，医院，类型（门诊，门诊）进行分组，对诊断ICD，疾病名称，费用取最大值
        //分组前置数据处理
        summaryList = summaryList.stream().peek(x -> {
            if (x.getClinicDate() == null) {
                x.setClinicDate("");
            }
            if (x.getMedicalType() == null) {
                x.setMedicalType("");
            }
            if (x.getDiagnosticName() == null) {
                x.setDiagnosticName("");
            }
            if (x.getCost() == null) {
                x.setCost(0.0);
            }
        }).collect(Collectors.toList());


        //门诊数据分组后 按 是否存在ICD，疾病名称，以及费用最大值 获取数据
        summaryList = summaryList.stream()
                .collect(Collectors.groupingBy(x -> x.getClinicDate() + x.getHospitalName() + x.getMedicalType()))
                .values().stream().map(x -> {
                    if (x.size() == 1){
                        return x.get(0);
                    }
                    //获取费用最大值的记录
                    Double cosMax = x.stream().map(DsUnifiedDetail::getCost).distinct().max(Comparator.comparing(k -> k)).orElse(0.0);

                    //icd 以及 疾病名称 合并处理
                    String diagnosticCode = x.stream().map(DsUnifiedDetail::getDiagnosticCode).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));
                    String diagnosticName = x.stream().map(DsUnifiedDetail::getDiagnosticName).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));

                    String diagnosticScore = x.stream().map(DsUnifiedDetail::getDiagnosticCode).filter(StringUtils::isNotBlank)
                            .flatMap(k -> Arrays.stream(k.split("/"))).map(DsIcdCodeAndScoreConvert::getIcdScoreByCode).distinct().collect(Collectors.joining("/"));

                    //出院日期取最大值
                    String dischDate = x.stream().map(DsUnifiedDetail::getDischDate).filter(StringUtils::isNotBlank).distinct().max(Comparator.comparing(DateUtil::parseDate)).orElse("");

                    //合并科室数据
                    String department = x.stream().map(DsUnifiedDetail::getDepartment).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));

                    DsUnifiedDetail dsUnifiedDetail = x.get(0);
                    dsUnifiedDetail.setDiagnosticScore(diagnosticScore);
                    dsUnifiedDetail.setDiagnosticCode(diagnosticCode);
                    dsUnifiedDetail.setDiagnosticName(diagnosticName);
                    dsUnifiedDetail.setDischDate(dischDate);
                    dsUnifiedDetail.setCost(cosMax);
                    dsUnifiedDetail.setDepartment(department);
                    return dsUnifiedDetail;
                })
                .collect(Collectors.toList());


        DsDetailDealUtil.DsV3UnifiedRuleParam dsV3UnifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(summaryList);

        Map<String, Object> medexMap = JacksonUtil.parseObject(dsV3UnifiedRuleParam, Map.class);

        medexMap.put(MEDEX_DS_DETAIL_KEY, summaryList);

        finalOutputMapScore.put(MEDEX_DS_SUMMARY_KEY, medexMap);
        outputMapScore.put(MEDEX_DS_SUMMARY_KEY, medexMap);
        outputMapScore.put("lingtu_v2", medexMap);

        return finalOutputMapScore;
    }


    public static Map<String, Map<String, Object>> flatMedexRuleParam( List<DsUnifiedDetail> allMedex) {
        Map<String, Map<String, Object>> finalOutputMapScore = new HashMap<>();

        List<DsUnifiedDetail> summaryList = allMedex.stream().distinct().collect(Collectors.toList());

        //医疗数据查询后，按就诊日期，医院，类型（住院，门诊）进行分组，对诊断ICD，疾病名称，费用取最大值
        //分组前置数据处理
        summaryList = summaryList.stream().peek(x -> {
            if (x.getClinicDate() == null) {
                x.setClinicDate("");
            }
            if (x.getMedicalType() == null) {
                x.setMedicalType("");
            }
            if (x.getDiagnosticName() == null) {
                x.setDiagnosticName("");
            }
            if (x.getCost() == null) {
                x.setCost(0.0);
            }
        }).collect(Collectors.toList());


        //住院数据分组后 按 是否存在ICD，疾病名称，以及费用最大值 获取数据
        summaryList = summaryList.stream()
                .collect(Collectors.groupingBy(x -> x.getClinicDate() + x.getHospitalName() + x.getMedicalType()))
                .values().stream().map(x -> {
                    if (x.size() == 1){
                        return x.get(0);
                    }
                    //获取费用最大值的记录
                    Double cosMax = x.stream().map(DsUnifiedDetail::getCost).distinct().max(Comparator.comparing(k -> k)).orElse(0.0);

                    //icd 以及 疾病名称 合并处理
                    String diagnosticCode = x.stream().map(DsUnifiedDetail::getDiagnosticCode).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));
                    String diagnosticName = x.stream().map(DsUnifiedDetail::getDiagnosticName).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));

                    //出院日期取最大值
                    String dischDate = x.stream().map(DsUnifiedDetail::getDischDate).filter(StringUtils::isNotBlank).distinct().max(Comparator.comparing(DateUtil::parseDate)).orElse("");

                    //合并科室数据
                    String department = x.stream().map(DsUnifiedDetail::getDepartment).filter(StringUtils::isNotBlank).flatMap(k -> Arrays.stream(k.split("/"))).distinct().collect(Collectors.joining("/"));

                    DsUnifiedDetail dsUnifiedDetail = x.get(0);
                    dsUnifiedDetail.setDiagnosticCode(diagnosticCode);
                    dsUnifiedDetail.setDiagnosticName(diagnosticName);
                    dsUnifiedDetail.setDischDate(dischDate);
                    dsUnifiedDetail.setCost(cosMax);
                    dsUnifiedDetail.setDepartment(department);
                    return dsUnifiedDetail;
                })
                .collect(Collectors.toList());


        DsDetailDealUtil.DsV3UnifiedRuleParam dsV3UnifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(summaryList);

        Map<String, Object> medexMap = JacksonUtil.parseObject(dsV3UnifiedRuleParam, Map.class);

        medexMap.put(MEDEX_DS_DETAIL_KEY, summaryList);

        finalOutputMapScore.put(MEDEX_DS_SUMMARY_KEY, medexMap);

        return finalOutputMapScore;
    }



    public static void main(String[] args) {

        Map<String, Map<String, Object>> outputMapScore = new HashMap<>();

        Map<String, Object> map1 = new HashMap<>();
        map1.put("DsDetail", JacksonUtil.parseList("[{\"clinicDate\":\"2024-03-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":100.86},{\"clinicDate\":\"2024-07-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":228.16},{\"clinicDate\":\"2024-02-26\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":30.06},{\"clinicDate\":\"2024-07-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":21.84},{\"clinicDate\":\"2024-04-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":82.0},{\"clinicDate\":\"2024-04-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":163.69},{\"clinicDate\":\"2024-04-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":54.3},{\"clinicDate\":\"2025-05-19\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":67.74},{\"clinicDate\":\"2024-02-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":103.67},{\"clinicDate\":\"2025-01-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":103.26},{\"clinicDate\":\"2025-12-16\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学校医院\",\"department\":\"雪莲山内科诊室一\",\"cost\":36.2},{\"clinicDate\":\"2024-05-19\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"眼科门诊\",\"cost\":48.44},{\"clinicDate\":\"2024-05-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"新疆医科大学第二附属医院\",\"department\":\"神经内科门诊\",\"cost\":27.7}]",
                DsUnifiedDetail.class));

        outputMapScore.put(DataSourceCode.YINSHU.getCode(), map1);


        Map<String, Map<String, Object>> stringMapMap = flatMedexRuleParam(outputMapScore);
        System.out.println(JacksonUtil.toJsonStr(stringMapMap));
    }

}
