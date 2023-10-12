package com.datasource.util;

import com.datasource.DsUnifiedDetail;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class DsDetailDealUtil {

    public static DsV3UnifiedRuleParam buildUnifiedRuleParam(List<DsUnifiedDetail> unifiedDetailList) {
        //组装五年内数据
        final LocalDate now = LocalDate.now();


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
                        if ( x.getCost() == null){
                            x.setCost(0.0);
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
            hospitalFrequency.add(resultList.size()+"");

            //住院金额
            resultList.forEach(s -> costs.add(s.getCost()));

            //门诊次数
            final long count = yearDetails.stream().filter(x -> "门诊".equals(x.getMedicalType())).count();
            outpatientFrequency.add(count+"");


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
        String str = "[{\"clinicDate\":\"null\",\"dischDate\":\"2017-03-11\",\"medicalType\":\"住院\",\"diagnosticName\":\"低钠血症[I05228]\",\"diagnosticCode\":\"E87.101\",\"diagnosticScore\":\"70.016\",\"hospitalName\":\"扬中市人民医院\",\"cost\":2653.03},{\"clinicDate\":\"2019-03-08\",\"dischDate\":\"2017-03-11\",\"medicalType\":\"住院\",\"diagnosticName\":\"低钠血症[I05228]\",\"diagnosticCode\":\"E87.101\",\"diagnosticScore\":\"70.016\",\"hospitalName\":\"扬中市人民医院\",\"cost\":12653.03},{\"clinicDate\":\"2018-07-19\",\"dischDate\":\"2018-07-30\",\"medicalType\":\"住院\",\"diagnosticName\":\"腰椎间盘突出/腰椎间盘突出\",\"diagnosticCode\":\"M51.202/M51.202\",\"diagnosticScore\":\"66.01/66.01\",\"hospitalName\":\"扬中市中医院\",\"cost\":7227.45},{\"clinicDate\":\"2018-12-16\",\"dischDate\":\"2018-12-29\",\"medicalType\":\"住院\",\"diagnosticName\":\"颈椎间盘突出/颈椎间盘突出\",\"diagnosticCode\":\"M50.201/M50.201\",\"diagnosticScore\":\"66.009/66.009\",\"hospitalName\":\"扬中市中医院\",\"cost\":5995.11}]";


        final List<DsUnifiedDetail> unifiedDetailList = JacksonUtil.parseList(str, DsUnifiedDetail.class);

        final DsV3UnifiedRuleParam unifiedRuleParam = buildUnifiedRuleParam(unifiedDetailList);
        final Map map = JacksonUtil.parseObject(unifiedRuleParam, Map.class);
        map.put("DsDetail", unifiedDetailList);
        System.out.println(JacksonUtil.toJsonStr(map));

    }

}
