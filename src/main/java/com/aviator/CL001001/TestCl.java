package com.aviator.CL001001;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.datasource.DsUnifiedDetail;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestCl {
    public static void main(String[] args) {

        String str = "[{\"cost\":19749,\"diagnosticScore\":\"95.001\",\"hospitalName\":\"\",\"dischDate\":\"2018-04-24\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-04-08\",\"diagnosticCode\":\"C50\",\"diagnosticName\":\"乳腺恶性肿瘤\"},{\"cost\":6019,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-06-23\",\"medicalType\":\"门诊\",\"clinicDate\":\"\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":6145,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-08-24\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-08-15\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":7476,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-08-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-07-26\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":3162,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-11-09\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-10-22\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"恶性肿瘤术后放射治疗\"},{\"cost\":6786,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-09-14\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-09-05\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":3201,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-12-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-11-19\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"恶性肿瘤术后放射治疗\"},{\"cost\":5943,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-07-19\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-07-04\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":6920,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-06-04\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-05-23\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"},{\"cost\":9141,\"diagnosticScore\":\"32.054\",\"hospitalName\":\"新乡市第一人民院\",\"dischDate\":\"2018-05-14\",\"medicalType\":\"住院\",\"clinicDate\":\"2018-05-02\",\"diagnosticCode\":\"Z51\",\"diagnosticName\":\"手术后恶性肿瘤化学治疗\"}]";

        List<DsUnifiedDetail> riskInfos = JacksonUtil.parseList(str, DsUnifiedDetail.class);


        final List<TkeClaimResult.HealthInfo> healthInfos = riskInfos.stream().filter(x -> {
            if ("门诊".equals(x.getMedicalType())){
                return StringUtils.isNotBlank(x.getHospitalName()) && StringUtils.isNotBlank(x.getClinicDate());
            }else if ("住院".equals(x.getMedicalType())){
                return StringUtils.isNotBlank(x.getHospitalName()) && StringUtils.isNotBlank(x.getClinicDate()) && StringUtils.isNotBlank(x.getDischDate());
            }
            return false;
        }).map(tkeRiskInfo -> {
            TkeClaimResult.HealthInfo healthInfo = new TkeClaimResult.HealthInfo();
            healthInfo.setClinicDate(tkeRiskInfo.getClinicDate());
            healthInfo.setDischDate(tkeRiskInfo.getDischDate());
            healthInfo.setMedicalType(tkeRiskInfo.getMedicalType());
            healthInfo.setIcdName(tkeRiskInfo.getDiagnosticName());
            healthInfo.setHospitalName(tkeRiskInfo.getHospitalName());
            healthInfo.setCost(tkeRiskInfo.getCost() != null ? tkeRiskInfo.getCost().toString() : "");
            return healthInfo;
        }).collect(Collectors.toList());


        System.out.println(JacksonUtil.toJsonStr(healthInfos));
    }
}
