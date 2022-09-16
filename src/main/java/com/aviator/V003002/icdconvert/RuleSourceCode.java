package com.aviator.V003002.icdconvert;

public enum RuleSourceCode {

    LIFE("life", "寿险规则"),
    PA("pa", "意外险规则"),
    CI("ci", "重疾险规则"),
    MEDEX("medex", "医疗险规则"),
    CANCER("ca", "防癌险规则");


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
