package com.taiping;

import com.datasource.DsUnifiedDetail;
import com.dsjson.DataSourceCode;
import com.google.common.base.Throwables;
import com.util.JacksonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MedexDetailUtil {

    private static final Logger logger = LoggerFactory.getLogger(MedexDetailUtil.class);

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

    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();

        map.put("hospitalIcdScore", "||||");
        map.put("DsDetail", JacksonUtil.parseList("[{\"clinicDate\":\"2022-05-30\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z24\",\"diagnosticScore\":\"32.027\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":128.0},{\"clinicDate\":\"2022-06-02\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z24\",\"diagnosticScore\":\"32.027\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":128.0},{\"clinicDate\":\"2022-06-06\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z24\",\"diagnosticScore\":\"32.027\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":128.0},{\"clinicDate\":\"2022-06-13\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z00\",\"diagnosticScore\":\"32.012\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":0.0},{\"clinicDate\":\"2022-06-13\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z24\",\"diagnosticScore\":\"32.027\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":128.0},{\"clinicDate\":\"2022-06-29\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"Z24\",\"diagnosticScore\":\"32.027\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":124.0},{\"clinicDate\":\"2021-07-07\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.1215\",\"cost\":111.27},{\"clinicDate\":\"2021-07-09\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.1215\",\"cost\":297.53},{\"clinicDate\":\"2021-07-29\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":126.97},{\"clinicDate\":\"2021-08-30\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":84.01},{\"clinicDate\":\"2021-09-06\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":269.99},{\"clinicDate\":\"2021-10-02\",\"dischDate\":null,\"medicalType\":\"门诊\",\"diagnosticName\":null,\"diagnosticCode\":\"\",\"diagnosticScore\":\"29\",\"hospitalName\":null,\"hospitalCode\":\"35.12148\",\"cost\":225.0}]", DsUnifiedDetail.class));
        Map<String, Map<String, Object>> outputMapScore = new HashMap<>();
        outputMapScore.put(DataSourceCode.YLZ.getCode(), map);

        System.out.println(buildMedexInfo(outputMapScore));
    }

}
