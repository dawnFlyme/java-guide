package com.aviator.V003002.score_mapping;

public enum RuleSourceCodeV2 {

    LIFE("life", "寿险规则"),
    CI("ci", "重疾险规则"),
    PA("pa", "意外险规则"),
    MEDEX("medex", "医疗险规则"),
    CANCER("ca", "防癌险规则"),
    POLICY_CI("policy_ci", "投保人重疾险规则"),
    CI_SUB("ci_sub", "重疾次标分数对应"),
    KI("ki", "特定疾病-肾");

    private String code;
    private String info;

    RuleSourceCodeV2(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
