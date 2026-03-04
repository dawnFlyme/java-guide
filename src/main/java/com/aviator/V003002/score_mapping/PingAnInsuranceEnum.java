package com.aviator.V003002.score_mapping;

import org.apache.commons.lang.StringUtils;

import java.util.Arrays;

public enum PingAnInsuranceEnum {


    INSURANCE1("1_A17", "LW", "LW008001", "终身寿险"),
    INSURANCE2("1_A18", "LW", "LW008001", "两全寿险"),
    INSURANCE3("1_A19", "LT", "LT008001", "定期寿险"),
    INSURANCE4("2", "CI", "CI008001", "重疾"),
    INSURANCE5("3", "CA", "CA008001", "防癌"),
    INSURANCE6("4", "MM", "MM008001", "医疗"),
    INSURANCE7("5", "PAM", "PAM008001", "意外医疗"),
    INSURANCE8("6", "PAM", "PAM008001", "意外（仅限所有等级残疾）"),
    INSURANCE9("7", "LW", "LW008001", "年金"),
    INSURANCE10("8", "LT", "LT008001", "寿险（EM≤200标体）"),
    INSURANCE11("9", "CI", "CI00801", "特定责任重疾"),
    INSURANCE12("A", "CA", "CA003001", "防癌险（考虑寿险可保性）"),
    INSURANCE13("B", "CA", "CA008001", "防癌责任医疗险"),
    INSURANCE14("C", "MM", "MM008001", "特定责任医疗险"),
    INSURANCE15("D", "PAH", "PAH008001", "意外险（仅全残责任）"),
    INSURANCE16("E", "PAH", "PAH008001", "特定责任意外险（自驾车、公共交通、航空意外）"),
    INSURANCE17("Y", "LW", "LW008001", "颐享世家"),
    ;


    private String code;
    private String model;
    private String apiNo;
    private String info;

    PingAnInsuranceEnum(String code, String model, String apiNo, String info) {
        this.code = code;
        this.model = model;
        this.apiNo = apiNo;
        this.info = info;
    }


    public static PingAnInsuranceEnum buildModelEnum(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        return Arrays.stream(PingAnInsuranceEnum.values()).filter(insuranceEnum -> insuranceEnum.getCode().equals(code)).findFirst().orElse(null);
    }

    public String getApiNo() {
        return apiNo;
    }

    public void setApiNo(String apiNo) {
        this.apiNo = apiNo;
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
