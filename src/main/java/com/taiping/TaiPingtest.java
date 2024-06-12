package com.taiping;

import cn.hutool.json.JSONUtil;

import java.util.List;

public class TaiPingtest {
    public static void main(String[] args) {



         String scoreJson = "{L={\"healthScore\":27.9995,\"financialScore\":6.0,\"behaviorScore\":8.0,\"riskScore\":27.9995,\"riskInfo\":[{\"clinicDate\":\"2022-01-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"咳嗽待查\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":282.29},{\"clinicDate\":\"2020-04-17\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"左侧泌尿系结石\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":1684.56},{\"clinicDate\":\"2022-02-08\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"急性支气管炎\",\"diagnosticCode\":\"1304J20.901\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":63.6},{\"clinicDate\":\"2022-01-11\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"右侧第8肋骨囊肿\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":10.2},{\"clinicDate\":\"2021-04-25\",\"dischDate\":\"\",\"medicalType\":\"门诊\",\"diagnosticName\":\"胸部不适\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":49.8},{\"clinicDate\":\"2022-01-11\",\"dischDate\":\"2022-01-11\",\"medicalType\":\"门诊\",\"diagnosticName\":\"右侧第8肋骨囊肿\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":10.2},{\"clinicDate\":\"2021-04-25\",\"dischDate\":\"2021-04-25\",\"medicalType\":\"门诊\",\"diagnosticName\":\"胸部不适\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":49.8},{\"clinicDate\":\"2022-01-11\",\"dischDate\":\"2022-01-11\",\"medicalType\":\"门诊\",\"diagnosticName\":\"咳嗽待查\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":282.29},{\"clinicDate\":\"2020-04-17\",\"dischDate\":\"2020-04-17\",\"medicalType\":\"门诊\",\"diagnosticName\":\"左侧泌尿系结石\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":1684.56},{\"clinicDate\":\"2022-02-08\",\"dischDate\":\"2022-02-08\",\"medicalType\":\"门诊\",\"diagnosticName\":\"急性支气管炎\",\"diagnosticCode\":\"1304J20.901\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":63.6},{\"clinicDate\":\"2022-01-11\",\"medicalType\":\"门诊\",\"diagnosticName\":\"咳嗽待查\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":282.29},{\"clinicDate\":\"2020-04-17\",\"medicalType\":\"门诊\",\"diagnosticName\":\"左侧泌尿系结石\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":1684.56},{\"clinicDate\":\"2022-02-08\",\"medicalType\":\"门诊\",\"diagnosticName\":\"急性支气管炎\",\"diagnosticCode\":\"1304J20.901\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":63.6},{\"clinicDate\":\"2022-01-11\",\"medicalType\":\"门诊\",\"diagnosticName\":\"右侧第8肋骨囊肿\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安职业技术学院附属医院\",\"cost\":10.2},{\"clinicDate\":\"2021-04-25\",\"medicalType\":\"门诊\",\"diagnosticName\":\"胸部不适\",\"diagnosticCode\":\"000000\",\"hospitalName\":\"雅安市人民医院（雅安市人民医院互联网医院）\",\"cost\":49.8}]}}";

        scoreJson = scoreJson.replaceAll("\\{L=", "");
        scoreJson = scoreJson.substring(0, scoreJson.length() - 1);

        final List<TkeRiskInfo> riskInfo = JSONUtil.parseObj(scoreJson).getBeanList("riskInfo", TkeRiskInfo.class);

        System.out.println(riskInfo);

    }
}
