package com.datasource.util;

import cn.hutool.core.util.StrUtil;
import com.datasource.DsUnifiedDetail;
import com.google.common.base.Throwables;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class DsDetailDealUtil {

    private static final Logger log = LoggerFactory.getLogger(DsDetailDealUtil.class);

    private static final List<String> SPECIAL_ICD_LIST = Lists.newArrayList("Z51", "M00", "M80");


    public static DsV3UnifiedRuleParam buildUnifiedRuleParam(List<DsUnifiedDetail> unifiedDetailList) {

        //数据去重
        unifiedDetailList = unifiedDetailList.stream().distinct().collect(Collectors.toList());

        //组装五年内数据
        final LocalDate now = LocalDate.now();

        //处理特殊ICD 以及特殊疾病
        dealSpecialIcd(unifiedDetailList);

        List<String> icdCodeAll = new ArrayList<>();
        List<String> icdsAll = new ArrayList<>();
        List<String> costsAll = new ArrayList<>();
        List<String> hospitalsAll = new ArrayList<>();
        List<String> hospitalFrequency = new ArrayList<>();

        List<String> outpatientIcdCodeAll = new ArrayList<>();
        List<String> outpatientIcdsAll = new ArrayList<>();
        List<String> outpatientCostsAll = new ArrayList<>();
        List<String> outpatientHospitalsAll = new ArrayList<>();
        List<String> outpatientFrequency = new ArrayList<>();


        for (int year = 1; year <= 15; year++) {
            int finalYear = year;
            List<Double> costs = new ArrayList<>();
            List<String> icds = new ArrayList<>();
            List<String> icdCodeList = new ArrayList<>();

            List<Double> outpatientCosts = new ArrayList<>();
            List<String> outpatientIcds = new ArrayList<>();
            List<String> outpatientIcdCodeList = new ArrayList<>();
            final List<DsUnifiedDetail> yearDetails = unifiedDetailList.stream()
                    .filter(s -> isCurrentYear(now, finalYear, s.getClinicDate()))
                    .collect(Collectors.toList());

            yearDetails.forEach(s -> {
                if ("住院".equals(s.getMedicalType())) {
                    icds.add(s.getDiagnosticScore());
                    icdCodeList.add(s.getDiagnosticCode());
                    hospitalsAll.add(StringUtils.isNotBlank(s.getHospitalName()) ? s.getHospitalName() : s.getHospitalCode());
                } else if ("门诊".equals(s.getMedicalType())) {
                    outpatientIcdCodeList.add(s.getDiagnosticCode());
                    outpatientIcds.add(s.getDiagnosticScore());
                    outpatientCosts.add(s.getCost());
                    outpatientHospitalsAll.add(StringUtils.isNotBlank(s.getHospitalName()) ? s.getHospitalName() : s.getHospitalCode());
                }
            });

            //住院 对于费用和频次评分，对于不同数据来源或同一数据来源，同一入院日期有多条记录的，取值为一条，费用选择最高的那一条
            List<DsUnifiedDetail> resultList = yearDetails.stream()
                    .filter(x -> "住院".equals(x.getMedicalType()))
                    .peek(x -> {
                        if (x.getCost() == null) {
                            x.setCost(0.0);
                        }
                        //group by 时value不能为null
                        if (x.getClinicDate() == null) {
                            x.setClinicDate("");
                        }
                    })
                    .collect(Collectors.groupingBy(DsUnifiedDetail::getClinicDate))
                    .values()
                    .stream()
                    .map(recordsWithSameDate -> recordsWithSameDate.stream()
                            .max(Comparator.comparingDouble(DsUnifiedDetail::getCost))
                            .orElse(null))
                    .collect(Collectors.toList());

            //住院次数
            hospitalFrequency.add(resultList.size() + "");

            //住院金额
            resultList.forEach(s -> costs.add(s.getCost()));

            //门诊次数
            final long count = yearDetails.stream().filter(x -> "门诊".equals(x.getMedicalType())).count();
            outpatientFrequency.add(count + "");


            final String icd = icds.stream().filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));
            final String icdCode = icdCodeList.stream().filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));

            final double sumHospitalCost = costs.stream().filter(Objects::nonNull).mapToDouble(x -> x).sum();

            final String cost = String.valueOf(sumHospitalCost);

            final String outpatientIcdCode = outpatientIcdCodeList.stream().filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));
            final String outpatientIcd = outpatientIcds.stream().filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));

            final double sumOutpatientCost = outpatientCosts.stream().filter(Objects::nonNull).mapToDouble(x -> x).sum();

            final String outpatientCost = String.valueOf(sumOutpatientCost);

            icdCodeAll.add(icdCode);
            icdsAll.add(icd);
            costsAll.add(cost);

            outpatientIcdCodeAll.add(outpatientIcdCode);
            outpatientIcdsAll.add(outpatientIcd);
            outpatientCostsAll.add(outpatientCost);
        }

        DsV3UnifiedRuleParam unifiedRuleParam = new DsV3UnifiedRuleParam();
        unifiedRuleParam.setHospitalIcd(String.join("|", icdCodeAll));
        unifiedRuleParam.setHospitalIcdScore(String.join("|", icdsAll));
        unifiedRuleParam.setHospitalCostScore(String.join("/", costsAll));
        unifiedRuleParam.setHospitalHospitalScore(hospitalsAll.stream().distinct().collect(Collectors.joining("/")));
        unifiedRuleParam.setHospitalFrequencyScore(String.join("/", hospitalFrequency));
        unifiedRuleParam.setOutpatientIcd(String.join("|", outpatientIcdCodeAll));
        unifiedRuleParam.setOutpatientIcdScore(String.join("|", outpatientIcdsAll));
        unifiedRuleParam.setOutpatientCostScore(String.join("/", outpatientCostsAll));
        unifiedRuleParam.setOutpatientHospitalScore(outpatientHospitalsAll.stream().distinct().collect(Collectors.joining("/")));
        unifiedRuleParam.setOutpatientFrequencyScore(String.join("/", outpatientFrequency));

        //汇总疾病名称以及诊断编码
        List<String> diagnosticCodes = unifiedDetailList.stream().map(DsUnifiedDetail::getDiagnosticCode).filter(StringUtils::isNotBlank)
                .flatMap(x -> Arrays.stream(x.split("/"))).distinct().collect(Collectors.toList());
        unifiedRuleParam.setDiagnosticCodes(diagnosticCodes);

        List<String> diagnosticNames = unifiedDetailList.stream().map(DsUnifiedDetail::getDiagnosticName).filter(StringUtils::isNotBlank)
                .flatMap(x -> Arrays.stream(x.split("/"))).distinct().collect(Collectors.toList());

        unifiedRuleParam.setDiagnosticNames(diagnosticNames);

        List<String> hospitals = unifiedDetailList.stream().map(DsUnifiedDetail::getHospitalName).filter(StringUtils::isNotBlank)
                .flatMap(x -> Arrays.stream(x.split("/"))).distinct().collect(Collectors.toList());
        unifiedRuleParam.setHospitals(hospitals);

        List<String> departments = unifiedDetailList.stream().map(DsUnifiedDetail::getDepartment).filter(StringUtils::isNotBlank)
                .flatMap(x -> Arrays.stream(x.split("/"))).distinct().collect(Collectors.toList());
        unifiedRuleParam.setDepartments(departments);

        return unifiedRuleParam;

    }

    public static void dealSpecialIcd(List<DsUnifiedDetail> dsUnifiedDetailList) {
        try {
            for (DsUnifiedDetail dsUnifiedDetail : dsUnifiedDetailList) {
                //特别处理的地方：当ICD为Z51或者M00 M80时，需要查看疾病名称是否包含“恶性肿瘤” 放射治疗字样，如果包含则对应分数（3年内、5年内）都改为90
                if (StringUtils.isNotBlank(dsUnifiedDetail.getDiagnosticCode()) && StringUtils.isNotBlank(dsUnifiedDetail.getDiagnosticName()) && StringUtils.isNotBlank(dsUnifiedDetail.getDiagnosticScore())) {
                    String diagnosticCode = dsUnifiedDetail.getDiagnosticCode();
                    String diagnosticName = dsUnifiedDetail.getDiagnosticName();
                    String diagnosticScore = dsUnifiedDetail.getDiagnosticScore();

                    if (diagnosticName.contains("恶性肿瘤") || diagnosticName.contains("放射治疗")) {
                        final String[] codeSplit = diagnosticCode.split("/");
                        final String[] scoreSplit = diagnosticScore.split("/");
                        for (int i = 0; i < codeSplit.length; i++) {
                            String code = codeSplit[i];
                            if (StringUtils.isBlank(code)) {
                                continue;
                            }
                            String simpleCode = code.length() > 3 ? code.substring(0, 3) : code;
                            if (SPECIAL_ICD_LIST.contains(simpleCode)) {
                                if (codeSplit.length == scoreSplit.length) {
                                    scoreSplit[i] = "90";
                                } else {
                                    scoreSplit[0] = "90";
                                }
                            }
                        }
                        dsUnifiedDetail.setDiagnosticScore(String.join("/", scoreSplit));
                    }
                }
            }
        } catch (Exception e) {
            log.error("[dealSpecialIcd] error is {}", Throwables.getStackTraceAsString(e));
        }
    }

    private static boolean isCurrentYear(LocalDate now, Integer year, String startDateStr) {

        //如果没有就诊日期 则按三年内返回true 否者返回false
        if (StringUtils.isBlank(startDateStr)) {
            return year >= 3;
        }

        //就诊日期
        final LocalDate clinicDate = LocalDate.parse(startDateStr);

        //判断是否为 year内
        final LocalDate yearDate = now.minusYears(year);

        return clinicDate.isAfter(yearDate);
    }


    public static class DsV3UnifiedRuleParam {
        private String hospitalIcd;
        private String hospitalIcdScore;
        private String hospitalCostScore;
        private String hospitalHospitalScore;
        private String hospitalFrequencyScore;

        private String outpatientIcd;
        private String outpatientIcdScore;
        private String outpatientCostScore;
        private String outpatientHospitalScore;
        private String outpatientFrequencyScore;

        private List<String> diagnosticCodes;
        private List<String> diagnosticNames;
        private List<String> hospitals;
        private List<String> departments;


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

        public String getHospitalFrequencyScore() {
            return hospitalFrequencyScore;
        }

        public void setHospitalFrequencyScore(String hospitalFrequencyScore) {
            this.hospitalFrequencyScore = hospitalFrequencyScore;
        }

        public String getOutpatientFrequencyScore() {
            return outpatientFrequencyScore;
        }

        public void setOutpatientFrequencyScore(String outpatientFrequencyScore) {
            this.outpatientFrequencyScore = outpatientFrequencyScore;
        }

        public String getOutpatientIcd() {
            return outpatientIcd;
        }

        public void setOutpatientIcd(String outpatientIcd) {
            this.outpatientIcd = outpatientIcd;
        }

        public String getHospitalIcd() {
            return hospitalIcd;
        }

        public void setHospitalIcd(String hospitalIcd) {
            this.hospitalIcd = hospitalIcd;
        }

        public List<String> getDiagnosticNames() {
            return diagnosticNames;
        }

        public void setDiagnosticNames(List<String> diagnosticNames) {
            this.diagnosticNames = diagnosticNames;
        }

        public List<String> getDiagnosticCodes() {
            return diagnosticCodes;
        }

        public void setDiagnosticCodes(List<String> diagnosticCodes) {
            this.diagnosticCodes = diagnosticCodes;
        }


        public List<String> getHospitals() {
            return hospitals;
        }

        public void setHospitals(List<String> hospitals) {
            this.hospitals = hospitals;
        }

        public List<String> getDepartments() {
            return departments;
        }

        public void setDepartments(List<String> departments) {
            this.departments = departments;
        }
    }

    public static void main(String[] args) {

        String dsDetailStr = "[{\"clinicDate\":\"2025-08-19\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":121.32},{\"clinicDate\":\"2025-12-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":2035.6},{\"clinicDate\":\"2024-03-02\",\"dischDate\":\"2024-03-07\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":5747.91},{\"clinicDate\":\"2024-07-17\",\"dischDate\":\"2024-07-21\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":5251.11},{\"clinicDate\":\"2024-05-02\",\"dischDate\":\"2024-05-03\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":2293.55},{\"clinicDate\":\"2024-08-20\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2025-05-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-04-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":75.79},{\"clinicDate\":\"2024-08-17\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2024-09-30\",\"dischDate\":\"2024-10-04\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":5343.27},{\"clinicDate\":\"2025-11-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":482.0},{\"clinicDate\":\"2025-07-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":25.0},{\"clinicDate\":\"2024-12-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-09-11\",\"dischDate\":\"2025-11-21\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":265374.88},{\"clinicDate\":\"2025-01-14\",\"dischDate\":\"2025-01-15\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":966.57},{\"clinicDate\":\"2024-10-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2025-04-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-11-10\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2025-05-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-05-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":566.0},{\"clinicDate\":\"2024-11-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2024-02-27\",\"dischDate\":\"2024-02-28\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":957.53},{\"clinicDate\":\"2024-06-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":493.12},{\"clinicDate\":\"2024-05-10\",\"dischDate\":\"2024-05-15\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":3544.99},{\"clinicDate\":\"2024-07-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2024-07-10\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":341.47},{\"clinicDate\":\"2024-03-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":33.36},{\"clinicDate\":\"2025-02-14\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-05-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":62.25},{\"clinicDate\":\"2024-01-25\",\"dischDate\":\"2024-02-24\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":48717.94},{\"clinicDate\":\"2025-04-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-12-18\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":40.0},{\"clinicDate\":\"2024-07-12\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":177.47},{\"clinicDate\":\"2024-06-12\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-10-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-02-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-09-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2024-12-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-11-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2024-02-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2025-08-21\",\"dischDate\":\"2025-08-21\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":8025.69},{\"clinicDate\":\"2025-01-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-03-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-10-30\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":34.16},{\"clinicDate\":\"2024-07-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":133.81},{\"clinicDate\":\"2025-11-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":400.63},{\"clinicDate\":\"2024-12-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-12-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-07-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":50.0},{\"clinicDate\":\"2025-07-10\",\"dischDate\":\"2025-08-16\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":109351.7},{\"clinicDate\":\"2025-01-30\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":131.28},{\"clinicDate\":\"2024-05-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-12-16\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":56.51},{\"clinicDate\":\"2025-03-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-05-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":341.5},{\"clinicDate\":\"2025-04-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-09-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2024-10-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":75.9},{\"clinicDate\":\"2025-12-10\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":207.15},{\"clinicDate\":\"2025-05-07\",\"dischDate\":\"2025-05-08\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":1375.65},{\"clinicDate\":\"2024-11-04\",\"dischDate\":\"2024-11-08\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":5436.46},{\"clinicDate\":\"2025-02-16\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":35.0},{\"clinicDate\":\"2024-06-29\",\"dischDate\":\"2024-07-06\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":3981.48},{\"clinicDate\":\"2024-12-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-08-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":538.43},{\"clinicDate\":\"2024-03-14\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":69.09},{\"clinicDate\":\"2024-07-14\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-12-19\",\"dischDate\":\"2025-12-19\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":2079.1},{\"clinicDate\":\"2024-06-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-10-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2024-11-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":44.0},{\"clinicDate\":\"2024-05-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":90.31},{\"clinicDate\":\"2025-04-16\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-06-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-07-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":128.0},{\"clinicDate\":\"2024-09-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":148.0},{\"clinicDate\":\"2024-03-15\",\"dischDate\":\"2024-03-30\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8294.48},{\"clinicDate\":\"2025-06-02\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":25.0},{\"clinicDate\":\"2024-09-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-04-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":93.9},{\"clinicDate\":\"2025-04-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":32.0},{\"clinicDate\":\"2024-11-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-08-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":538.43},{\"clinicDate\":\"2025-03-26\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-09-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":121.32},{\"clinicDate\":\"2025-05-14\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":128.0},{\"clinicDate\":\"2024-07-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":32.0},{\"clinicDate\":\"2025-12-26\",\"dischDate\":\"2025-12-26\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":12115.89},{\"clinicDate\":\"2024-05-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2024-09-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-04-16\",\"dischDate\":\"2024-05-01\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":8859.17},{\"clinicDate\":\"2024-07-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2024-07-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-08-26\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":59.66},{\"clinicDate\":\"2024-05-18\",\"dischDate\":\"2024-05-24\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":3005.01},{\"clinicDate\":\"2025-05-01\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-04-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":45.0},{\"clinicDate\":\"2024-01-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":688.15},{\"clinicDate\":\"2025-02-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":35.0},{\"clinicDate\":\"2024-04-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":75.9},{\"clinicDate\":\"2024-01-24\",\"dischDate\":\"\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":48717.94},{\"clinicDate\":\"2025-04-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2024-10-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-05-30\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-06-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-10-12\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-03-30\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-06-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2025-03-17\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-03-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":32.37},{\"clinicDate\":\"2025-01-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-08-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":89.31},{\"clinicDate\":\"2024-02-26\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2025-12-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":164.7},{\"clinicDate\":\"2025-06-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":25.0},{\"clinicDate\":\"2025-03-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-02-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":346.92},{\"clinicDate\":\"2024-06-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-01-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-05-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-12-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":104.7},{\"clinicDate\":\"2024-07-26\",\"dischDate\":\"2024-07-27\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":2944.61},{\"clinicDate\":\"2024-04-08\",\"dischDate\":\"2024-04-09\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":1169.85},{\"clinicDate\":\"2024-06-26\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":493.12},{\"clinicDate\":\"2025-06-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":50.0},{\"clinicDate\":\"2024-05-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-06-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2025-03-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-08-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":6.0},{\"clinicDate\":\"2025-01-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-01-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-07-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":160.79},{\"clinicDate\":\"2024-08-16\",\"dischDate\":\"2024-08-17\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":3030.84},{\"clinicDate\":\"2025-05-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-02-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-02-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":65.0},{\"clinicDate\":\"2025-12-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":1076.85},{\"clinicDate\":\"2025-12-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":40.0},{\"clinicDate\":\"2025-01-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-04-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":374.36},{\"clinicDate\":\"2024-02-28\",\"dischDate\":\"\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":957.53},{\"clinicDate\":\"2024-07-28\",\"dischDate\":\"2024-08-04\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":8343.72},{\"clinicDate\":\"2024-12-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2025-01-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-04-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":93.9},{\"clinicDate\":\"2025-05-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2025-12-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":836.21},{\"clinicDate\":\"2025-12-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":56.51},{\"clinicDate\":\"2024-03-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":75.9},{\"clinicDate\":\"2025-06-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":9259.67},{\"clinicDate\":\"2024-09-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":229.77},{\"clinicDate\":\"2025-08-30\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":56.12},{\"clinicDate\":\"2024-02-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2024-09-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":10.0},{\"clinicDate\":\"2025-02-11\",\"dischDate\":\"2025-02-12\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":679.0},{\"clinicDate\":\"2025-03-11\",\"dischDate\":\"2025-03-12\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":1012.17},{\"clinicDate\":\"2024-08-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":493.12},{\"clinicDate\":\"2025-04-18\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":296.53},{\"clinicDate\":\"2024-11-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-03-18\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-05-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-05-18\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-08-14\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":52.6},{\"clinicDate\":\"2024-06-01\",\"dischDate\":\"2024-06-07\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":3667.65},{\"clinicDate\":\"2024-04-01\",\"dischDate\":\"2024-04-02\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":2289.45},{\"clinicDate\":\"2024-03-01\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":267.16},{\"clinicDate\":\"2024-11-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":226.0},{\"clinicDate\":\"2024-08-31\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":189.1},{\"clinicDate\":\"2024-05-01\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":27.76},{\"clinicDate\":\"2025-06-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":25.0},{\"clinicDate\":\"2024-12-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-11-09\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2024-05-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-11-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-02-10\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-07-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":36.0},{\"clinicDate\":\"2025-06-10\",\"dischDate\":\"2025-06-27\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":75711.77},{\"clinicDate\":\"2025-02-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2024-10-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-05-16\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-09-29\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2024-04-05\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2025-05-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":15.0},{\"clinicDate\":\"2024-11-19\",\"dischDate\":\"2024-11-20\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":1425.51},{\"clinicDate\":\"2025-04-20\",\"dischDate\":\"2025-04-27\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":5362.39},{\"clinicDate\":\"2024-06-15\",\"dischDate\":\"2024-06-21\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":3440.71},{\"clinicDate\":\"2024-12-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-06-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":538.43},{\"clinicDate\":\"2024-08-28\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-03-22\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":65.0},{\"clinicDate\":\"2024-10-14\",\"dischDate\":\"2024-10-30\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":11066.82},{\"clinicDate\":\"2025-04-10\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":807.72},{\"clinicDate\":\"2025-04-08\",\"dischDate\":\"2025-04-09\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":485.43},{\"clinicDate\":\"2024-09-04\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":166.0},{\"clinicDate\":\"2024-04-15\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":75.9},{\"clinicDate\":\"2025-12-01\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":590.0},{\"clinicDate\":\"2024-11-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":183.64},{\"clinicDate\":\"2024-12-20\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":76.38},{\"clinicDate\":\"2024-12-23\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-02-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2025-04-17\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":202.53},{\"clinicDate\":\"2025-06-27\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":1123.6},{\"clinicDate\":\"2024-06-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-08-09\",\"dischDate\":\"2024-08-11\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":4541.36},{\"clinicDate\":\"2024-09-10\",\"dischDate\":\"2024-09-24\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":10375.29},{\"clinicDate\":\"2024-08-21\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":493.12},{\"clinicDate\":\"2024-08-24\",\"dischDate\":\"2024-08-27\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":\"\",\"cost\":4004.9},{\"clinicDate\":\"2025-08-18\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":45.0},{\"clinicDate\":\"2025-09-03\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"上海交通大学医学院附属上海儿童医学中心\",\"hospitalCode\":null,\"department\":null,\"cost\":85.0},{\"clinicDate\":\"2025-01-06\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-12-17\",\"dischDate\":\"2024-12-18\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":551.6},{\"clinicDate\":\"2025-01-12\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":8.0},{\"clinicDate\":\"2024-03-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":19.0},{\"clinicDate\":\"2024-05-07\",\"dischDate\":\"2024-05-08\",\"medicalType\":\"住院\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":2394.17},{\"clinicDate\":\"2024-09-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":26.0},{\"clinicDate\":\"2024-07-07\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-02-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":18.0},{\"clinicDate\":\"2024-06-24\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":71.31},{\"clinicDate\":\"2024-07-13\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"\",\"diagnosticCode\":\"\",\"diagnosticScore\":\"\",\"hospitalName\":\"西安市儿童医院\",\"hospitalCode\":null,\"department\":null,\"cost\":38.0}]";
        List<DsUnifiedDetail> unifiedDetails = JacksonUtil.parseList(dsDetailStr, DsUnifiedDetail.class);
        //获取投保时间之前的医疗数据
        unifiedDetails = unifiedDetails.stream().filter(x -> {
            final String clinicDate = x.getClinicDate();
            //没有就诊日期则纳入医疗数据
            if (StrUtil.isBlank(clinicDate)) {
                return true;
            }
            final LocalDate clinicDateDate = LocalDate.parse(clinicDate);
            return clinicDateDate.isBefore(LocalDate.parse("2022-01-12"));
        }).collect(Collectors.toList());
        System.out.println(JacksonUtil.toJsonStr(unifiedDetails));
    }
}
