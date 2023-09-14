package com.datasource.ylz;

import cn.hutool.core.date.StopWatch;
import com.aviator.V003002.icdconvert.ClaimUtils;
import com.datasource.DsUnifiedDetail;
import com.datasource.util.DsDetailDealUtil;
import com.datasource.util.IcdCodeAndScoreConvertUtils;
import com.datasource.util.IcdNameUtils;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;
import org.intellij.lang.annotations.Language;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class YLZScoreDeal {

    public static void buildYlzScore(List<YiLianZhongScore> yiLianZhongScores) {


        final List<DsUnifiedDetail> unifiedDetailList = buildDsUnifiedDetail(yiLianZhongScores);

        System.out.println(JacksonUtil.toJsonStr(unifiedDetailList));

        final DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(unifiedDetailList);


    }


    private static List<DsUnifiedDetail> buildDsUnifiedDetail(List<YiLianZhongScore> dataDTOS) {
        List<DsUnifiedDetail> unifiedDetailList = new ArrayList<>();
        final LocalDate startDate = LocalDate.of(1900, 1, 1);

        dataDTOS.forEach(s -> {
            if (!s.getDiagScore().equals("0")) {
                DsUnifiedDetail dsUnifiedDetail = new DsUnifiedDetail();
                final String diagScore = s.getDiagScore();
                final String[] diagIcdScore = diagScore.split("/");
                final String distinctDiagScore = Arrays.stream(diagIcdScore).filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));
                final String icdCode = Arrays.stream(diagIcdScore).filter(StringUtils::isNotBlank).distinct().map(IcdCodeAndScoreConvertUtils::getIcdCodeByScore).collect(Collectors.joining("/"));
                final String icdName = Arrays.stream(diagIcdScore).filter(StringUtils::isNotBlank).distinct().map(IcdNameUtils::getIcdNameByScore).collect(Collectors.joining("/"));

                //就诊日期
                final LocalDate clinicDate = startDate.plusDays(s.getClinicDate());
                dsUnifiedDetail.setClinicDate(clinicDate.toString());

                dsUnifiedDetail.setMedicalType("1".equals(s.getMedicalType()) ? "住院" : "门诊");
                dsUnifiedDetail.setDiagnosticName(icdName);
                dsUnifiedDetail.setDiagnosticCode(icdCode);
                dsUnifiedDetail.setDiagnosticScore(distinctDiagScore);
                dsUnifiedDetail.setHospitalCode(s.getHospital());
                dsUnifiedDetail.setCost(s.getClinicCost());
                unifiedDetailList.add(dsUnifiedDetail);
            }
        });
        return unifiedDetailList;
    }

    public static void main(String[] args) {
        @Language("JSON") String str = "[{\"clinic_city\":\"3508\",\"clinic_cost\":795.07,\"clinic_date\":44813.0,\"diagScore\":\"30.01\",\"hospital\":\"35.03367\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":11334.78,\"clinic_date\":44813.0,\"diagScore\":\"56.005\",\"hospital\":\"35.03367\",\"medical_type\":\"1\"},{\"clinic_city\":\"3508\",\"clinic_cost\":0.0,\"clinic_date\":44534.0,\"diagScore\":\"90.014\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":393.68,\"clinic_date\":44534.0,\"diagScore\":\"90.014\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3504\",\"clinic_cost\":196.29,\"clinic_date\":44232.0,\"diagScore\":\"29\",\"hospital\":\"35.04925\",\"medical_type\":\"2\"},{\"clinic_city\":\"3504\",\"clinic_cost\":4893.51,\"clinic_date\":44176.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"1\"},{\"clinic_city\":\"3504\",\"clinic_cost\":4622.26,\"clinic_date\":44205.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"1\"},{\"clinic_city\":\"3508\",\"clinic_cost\":1838.62,\"clinic_date\":44352.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":682.68,\"clinic_date\":44412.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":0.0,\"clinic_date\":44445.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":11023.12,\"clinic_date\":44261.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"1\"},{\"clinic_city\":\"3508\",\"clinic_cost\":3193.8,\"clinic_date\":44306.0,\"diagScore\":\"29\",\"hospital\":\"35.13075\",\"medical_type\":\"1\"},{\"clinic_city\":\"3508\",\"clinic_cost\":0.0,\"clinic_date\":44564.0,\"diagScore\":\"90.014\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":0.0,\"clinic_date\":44564.0,\"diagScore\":\"90.014\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":817.39,\"clinic_date\":44564.0,\"diagScore\":\"90.014\",\"hospital\":\"35.13075\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":160.0,\"clinic_date\":44597.0,\"diagScore\":\"32.012\",\"hospital\":\"35.04654\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":1206.19,\"clinic_date\":44597.0,\"diagScore\":\"30.01/90.017\",\"hospital\":\"35.04654\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":3545.97,\"clinic_date\":44597.0,\"diagScore\":\"73.005/90.017/56.005/70.01/90.014/70.016/63.001\",\"hospital\":\"35.04654\",\"medical_type\":\"1\"},{\"clinic_city\":\"3508\",\"clinic_cost\":895.31,\"clinic_date\":44622.0,\"diagScore\":\"30.01\",\"hospital\":\"35.03367\",\"medical_type\":\"2\"},{\"clinic_city\":\"3508\",\"clinic_cost\":16581.07,\"clinic_date\":44622.0,\"diagScore\":\"56.005\",\"hospital\":\"35.03367\",\"medical_type\":\"1\"}]";

        List<YiLianZhongScore> yiLianZhongScores = JacksonUtil.parseList(str, YiLianZhongScore.class);


        buildYlzScore(yiLianZhongScores);


        //

        String cost = "0.0/0.0/0.0/130602.62999999999/130602.62999999999";


        final long startTime = System.currentTimeMillis();

        final String s = convertToRange(cost);


        System.out.println(s);

        final long endTime = System.currentTimeMillis();


        System.out.println((endTime-startTime));

    }

    private static String convertToRange(String hospitalCost) {
        if (StringUtils.isNotBlank(hospitalCost)) {
            final Map<String, String> costMappingMap = ClaimUtils.getCostMappingMap();
            return Arrays.stream(hospitalCost.split("/", -1)).map(cost -> {
                if (StringUtils.isNotBlank(cost)) {
                    final double costD = Double.parseDouble(cost);
                    if (costD == 0.0) {
                        return "0";
                    }

                    if (costD > 1500000) {
                        return "99";
                    }

                    final Optional<String> rangeOptional = costMappingMap.values().stream().filter(x -> x.contains("-")).filter(x -> {
                        final String[] split = x.split("-");
                        String minStr = split[0];
                        String maxStr = split[1];
                        final double minD = Double.parseDouble(minStr);
                        final double maxD = Double.parseDouble(maxStr);
                        return costD > minD && costD <= maxD;
                    }).findFirst();
                    if (rangeOptional.isPresent()) {
                        return costMappingMap.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey)).get(rangeOptional.get());
                    }
                }
                return "-1";
            }).collect(Collectors.joining("/"));
        }
        return null;
    }
}
