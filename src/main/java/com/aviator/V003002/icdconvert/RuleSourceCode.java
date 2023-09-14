package com.aviator.V003002.icdconvert;

public enum RuleSourceCode {

    LIFE("life", "寿险规则"),
    LIFE_THREE("life_three", "寿险3年icd规则"),
    LIFE_FIVE("life_five", "寿险5年icd规则"),
    PA("pa", "意外险规则"),
    CI("ci", "重疾险规则"),
    CI_THREE("ci_three", "重疾3年icd规则"),
    CI_FIVE("ci_five", "重疾5年icd规则"),
    POLICY_CI("policy_ci", "投保人重疾险规则"),
    MEDEX("medex", "医疗险规则"),
    MEDEX_THREE("medex_three", "医疗险3年规则"),
    MEDEX_FIVE("medex_five", "医疗险5年规则"),
    CANCER("ca", "防癌险规则"),
    CANCER_V2("ca_v2", "防癌险规则"),
    CANCER_THREE("ca_three", "防癌3年icd规则"),
    CANCER_FIVE("ca_five", "防癌5年icd规则");


    private String code;
    private String info;

    RuleSourceCode(String code, String info) {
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

