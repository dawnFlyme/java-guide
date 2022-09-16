package com.aviator.V003002.icdconvert;

public enum ClaimConvertEnum {

    ICD("icd", "icd编码"),
    COST("cost", "医院费用");


    private String code;
    private String info;

    ClaimConvertEnum(String code, String info) {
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
