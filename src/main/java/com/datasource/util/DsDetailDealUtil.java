package com.datasource.util;

import com.datasource.DsUnifiedDetail;
import com.google.common.base.Throwables;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class DsDetailDealUtil {

    private static final Logger log = LoggerFactory.getLogger(DsDetailDealUtil.class);

    private static final List<String> SPECIAL_ICD_LIST = Lists.newArrayList("Z51", "M00", "M80");


    public static DsV3UnifiedRuleParam buildUnifiedRuleParam(List<DsUnifiedDetail> unifiedDetailList) {
        //组装五年内数据
        final LocalDate now = LocalDate.now();

        //处理特殊ICD 以及特殊疾病
        dealSpecialIcd(unifiedDetailList);

        List<String> icdsAll = new ArrayList<>();
        List<String> costsAll = new ArrayList<>();
        List<String> hospitalsAll = new ArrayList<>();
        List<String> hospitalFrequency = new ArrayList<>();

        List<String> outpatientIcdsAll = new ArrayList<>();
        List<String> outpatientCostsAll = new ArrayList<>();
        List<String> outpatientHospitalsAll = new ArrayList<>();
        List<String> outpatientFrequency = new ArrayList<>();


        for (int year = 1; year <= 5; year++) {
            int finalYear = year;
            List<Double> costs = new ArrayList<>();
            List<String> icds = new ArrayList<>();

            List<Double> outpatientCosts = new ArrayList<>();
            List<String> outpatientIcds = new ArrayList<>();
            final List<DsUnifiedDetail> yearDetails = unifiedDetailList.stream()
                    .filter(s -> isCurrentYear(now, finalYear, s.getClinicDate()))
                    .collect(Collectors.toList());

            yearDetails.forEach(s -> {
                if ("住院".equals(s.getMedicalType())) {
                    icds.add(s.getDiagnosticScore());
                    hospitalsAll.add(StringUtils.isNotBlank(s.getHospitalName()) ? s.getHospitalName() : s.getHospitalCode());
                } else if ("门诊".equals(s.getMedicalType())) {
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

            final double sumHospitalCost = costs.stream().filter(Objects::nonNull).mapToDouble(x -> x).sum();

            final String cost = String.valueOf(sumHospitalCost);

            final String outpatientIcd = outpatientIcds.stream().filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining("/"));

            final double sumOutpatientCost = outpatientCosts.stream().filter(Objects::nonNull).mapToDouble(x -> x).sum();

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
        unifiedRuleParam.setHospitalFrequencyScore(String.join("/", hospitalFrequency));
        unifiedRuleParam.setOutpatientIcdScore(String.join("|", outpatientIcdsAll));
        unifiedRuleParam.setOutpatientCostScore(String.join("/", outpatientCostsAll));
        unifiedRuleParam.setOutpatientHospitalScore(outpatientHospitalsAll.stream().distinct().collect(Collectors.joining("/")));
        unifiedRuleParam.setOutpatientFrequencyScore(String.join("/", outpatientFrequency));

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
                            if (StringUtils.isBlank(code)){
                                continue;
                            }
                            String simpleCode = code.length() > 3 ? code.substring(0, 3) : code;
                            if (SPECIAL_ICD_LIST.contains(simpleCode)){
                                if (codeSplit.length == scoreSplit.length){
                                     scoreSplit[i] = "90";
                                }else {
                                    scoreSplit[0] = "90";
                                }
                            }
                        }
                        dsUnifiedDetail.setDiagnosticScore(String.join( "/",scoreSplit));
                    }
                }
            }
        }catch (Exception e){
            log.error("[dealSpecialIcd] error is {}", Throwables.getStackTraceAsString(e));
        }
    }

    private static boolean isCurrentYear(LocalDate now, Integer year, String startDateStr) {

        //如果没有就诊日期 则按三年内返回true 否者返回false
        if (StringUtils.isBlank(startDateStr)) {
            return year == 3;
        }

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
        private String hospitalFrequencyScore;

        private String outpatientIcdScore;
        private String outpatientCostScore;
        private String outpatientHospitalScore;
        private String outpatientFrequencyScore;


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
    }

    public static void main(String[] args) {
        String str = "[{\"cost\":7740,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-10-03\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-09-26\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":19749,\"diagnosticScore\":\"95.001\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-04-24\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-04-08\",\"diagnosticCode\":\"C50\",\"diagnosticName\":\"乳腺恶性肿瘤\"},{\"cost\":6019,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-06-23\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-06-13\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":6145,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-08-24\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-08-15\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":7476,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-08-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-07-26\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":3162,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-11-09\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-10-22\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"恶性肿瘤术后放射治疗\"},{\"cost\":6786,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-09-14\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-09-05\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":3201,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-12-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-11-19\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"恶性肿瘤术后放射治疗\"},{\"cost\":5943,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-07-19\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-07-04\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":6920,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-06-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-05-23\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":9141,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-05-14\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-05-02\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"}]";

        List<DsUnifiedDetail> list = JacksonUtil.parseList(str, DsUnifiedDetail.class);
        final DsV3UnifiedRuleParam unifiedRuleParam = buildUnifiedRuleParam(list);
        System.out.println(JacksonUtil.toJsonStr(unifiedRuleParam));
        System.out.println(list);

    }

}
