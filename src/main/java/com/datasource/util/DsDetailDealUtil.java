package com.datasource.util;

import com.datasource.DsUnifiedDetail;
import com.datasource.jindou.JindouV3ScoreDeal;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DsDetailDealUtil {


    public static DsV3UnifiedRuleParam buildUnifiedRuleParam(List<DsUnifiedDetail> unifiedDetailList) {
        //组装五年内数据
        final LocalDate now = LocalDate.now();


        List<String> icdsAll = new ArrayList<>();
        List<String> costsAll = new ArrayList<>();
        List<String> hospitalsAll = new ArrayList<>();

        List<String> outpatientIcdsAll = new ArrayList<>();
        List<String> outpatientCostsAll = new ArrayList<>();
        List<String> outpatientHospitalsAll = new ArrayList<>();

        for (int year = 1; year <= 5; year++) {
            int finalYear = year;
            List<Double> costs = new ArrayList<>();
            List<String> icds = new ArrayList<>();

            List<Double> outpatientCosts = new ArrayList<>();
            List<String> outpatientIcds = new ArrayList<>();
            unifiedDetailList.stream()
                    .filter(s -> isCurrentYear(now, finalYear, s.getClinicDate()))
                    .forEach(s -> {
                        if ("住院".equals(s.getMedicalType())) {
                            icds.add(s.getDiagnosticScore());
                            costs.add(s.getCost());
                            hospitalsAll.add(StringUtils.isNotBlank(s.getHospitalName()) ? s.getHospitalName() : s.getHospitalCode());
                        } else if ("门诊".equals(s.getMedicalType())) {
                            outpatientIcds.add(s.getDiagnosticScore());
                            outpatientCosts.add(s.getCost());
                            outpatientHospitalsAll.add(StringUtils.isNotBlank(s.getHospitalName()) ? s.getHospitalName() : s.getHospitalCode());
                        }
                    });

            final String icd = icds.stream().distinct().collect(Collectors.joining("/"));

            final double sumHospitalCost = costs.stream().mapToDouble(x -> x).sum();

            final String cost = String.valueOf(sumHospitalCost);

            final String outpatientIcd = outpatientIcds.stream().distinct().collect(Collectors.joining("/"));

            final double sumOutpatientCost = outpatientCosts.stream().mapToDouble(x -> x).sum();

            final String outpatientCost = String.valueOf(sumOutpatientCost);

            icdsAll.add(icd);
            costsAll.add(cost);

            outpatientIcdsAll.add(outpatientIcd);
            outpatientCostsAll.add(outpatientCost);
        }


        DsV3UnifiedRuleParam unifiedRuleParam = new DsV3UnifiedRuleParam();
        unifiedRuleParam.setHospitalIcdScore(String.join("|", icdsAll));
        unifiedRuleParam.setHospitalCostScore(String.join("/", costsAll));
        unifiedRuleParam.setHospitalHospitalScore(hospitalsAll.stream().distinct().collect(Collectors.joining("/")));
        unifiedRuleParam.setOutpatientIcdScore(String.join("|", outpatientIcdsAll));
        unifiedRuleParam.setOutpatientCostScore(String.join("/", outpatientCostsAll));
        unifiedRuleParam.setOutpatientHospitalScore(outpatientHospitalsAll.stream().distinct().collect(Collectors.joining("/")));

        System.out.println(JacksonUtil.toJsonStr(unifiedRuleParam));

        return unifiedRuleParam;

    }


    private static boolean isCurrentYear(LocalDate now, Integer year, String startDateStr) {
        //就诊日期
        final LocalDate clinicDate = LocalDate.parse(startDateStr);

        //判断是否为 year内
        final LocalDate yearDate = now.minusYears(year);

        return clinicDate.isAfter(yearDate);
    }


    public static class DsV3UnifiedRuleParam {
        private String hospitalIcdScore;
        private String hospitalCostScore;
        private String hospitalHospitalScore;

        private String outpatientIcdScore;
        private String outpatientCostScore;
        private String outpatientHospitalScore;

        public String getHospitalIcdScore() {
            return hospitalIcdScore;
        }

        public void setHospitalIcdScore(String hospitalIcdScore) {
            this.hospitalIcdScore = hospitalIcdScore;
        }

        public String getHospitalCostScore() {
            return hospitalCostScore;
        }

        public void setHospitalCostScore(String hospitalCostScore) {
            this.hospitalCostScore = hospitalCostScore;
        }

        public String getHospitalHospitalScore() {
            return hospitalHospitalScore;
        }

        public void setHospitalHospitalScore(String hospitalHospitalScore) {
            this.hospitalHospitalScore = hospitalHospitalScore;
        }

        public String getOutpatientIcdScore() {
            return outpatientIcdScore;
        }

        public void setOutpatientIcdScore(String outpatientIcdScore) {
            this.outpatientIcdScore = outpatientIcdScore;
        }

        public String getOutpatientCostScore() {
            return outpatientCostScore;
        }

        public void setOutpatientCostScore(String outpatientCostScore) {
            this.outpatientCostScore = outpatientCostScore;
        }

        public String getOutpatientHospitalScore() {
            return outpatientHospitalScore;
        }

        public void setOutpatientHospitalScore(String outpatientHospitalScore) {
            this.outpatientHospitalScore = outpatientHospitalScore;
        }
    }

}
