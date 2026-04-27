package com.aviator.V003002.score_mapping;

public enum HospitalRuleCode {

    MEDEX_MM("mm", "中端医疗医院名称分数对应规则"),
    MEDEX_ME("me", "免健告医疗医院名称分数对应规则"),
    PAH("pah", "高额意外医院名称分数对应规则"),
    PAM("pam", "综合意外医院名称分数对应规则"),
    LIFE_LT("lt", "定寿医院名称分数对应规则"),
    CI("ci", "重疾医院名称分数对应规则"),
    CA("ca", "防癌医院名称分数对应规则"),
    LIFE_LW("lw", "非定寿医院名称分数对应规则"),
    MEDEX_MZ("mz", "零免赔医疗医院名称分数对应规则"),
    MEDEX_V8("medex_v8", "一般医疗v8医院名称分数对应规则"),
    PAA("paa", "意外津贴医院名称分数对应规则"),
    SCOR_LE("scor_le", "法再两全寿险医院名称分数对应规则"),
    SCOR_L("scor_l", "法再寿险医院名称分数对应规则"),
    ;

    private String code;
    private String info;

    HospitalRuleCode(String code, String info) {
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
