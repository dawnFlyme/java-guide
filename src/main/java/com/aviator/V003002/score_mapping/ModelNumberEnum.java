package com.aviator.V003002.score_mapping;

import org.apache.commons.lang.StringUtils;

import java.util.Arrays;

public enum ModelNumberEnum {

    L("L", "L003001", "寿险风控模型","寿险"),
    LT("LT", "LT008001", "定期寿险风控模型","定期寿险"),
    LW("LW", "LW008001", "终生寿险风控模型","终生寿险"),
    LE("LE", "LE008001", "两全寿险风控模型","两全寿险"),
    LA("LA", "LA008001", "年金风控模型","年金"),

    CI("CI", "CI003001", "重疾险风控模型","重疾"),
    SUB_CI("SubCI", "SubCI006001", "次标重疾险风控模型","次标重疾"),
    CIS("CIS", "SubCI006001", "特定疾病风控模型","特定疾病"),
    CIE("CIE", "CIE008001", "免健告重疾风控模型","免健告重疾"),
    CI_L("CI_L", "CI_L008001", "长期重疾风控模型","长期重疾"),

    M("M", "M003001", "医疗险风控模型","医疗"),
    SUB_MED("SubMed", "SubMed007001", "次标医疗险风控模型","次标医疗"),
    MZ("MZ", "MZ006001", "零免赔医疗风控模型","零免赔医疗"),
    MB("MB", "MB008001", "百万医疗风控模型","百万医疗"),
    MH("MH", "MH008001", "高端医疗风控模型","高端医疗"),
    MM("MM", "MM008001", "中端医疗风控模型","中端医疗"),
    ML("ML", "ML008001", "低端医疗风控模型","低端医疗"),
    ME("ME", "ME008001", "免健告医疗风控模型","免健告医疗"),
    MA("MA", "MA008001", "津贴医疗风控模型","津贴医疗"),
    MO("MO", "MO008001", "门诊医疗风控模型","门诊医疗"),
    MPA("MPA", "MPA008001", "意外医疗风控模型","意外医疗"),

    PA("PA", "PA003001", "意外险风控模型","意外"),
    APA("APA", "APA006001", "综合意外风控模型","综合意外"),
    HPA("HPA", "HPA006001", "高频意外风控模型","高频意外"),
    PAH("PAH", "PAH008001", "高频意外风控模型","高倍意外"),
    PAM("PAM", "PAM008001", "综合意外风控模型","综合意外-M"),
    PAA("PAA", "PAA008001", "意外津贴风控模型","意外津贴"),
    GPA("GPA", "GPA008001", "团体意外风控模型","团体意外"),

    CA("CA", "CA003001", "防癌险风控模型","防癌"),
    CL("CL", "CL003001", "理赔风控模型","理赔"),
    KI("KI", "KI005001", "特定疾病风控模型,肾病","肾脏疾病"),
    LTC("LTC", "LTC007001", "长期护理险风控模型","长期护理险"),
    FIN("FIN", "FIN007001", "财务核保风控模型","财务模型"),

    OCH("O_CH", "OCH007001", "少儿门急诊风控模型","少儿门急诊"),
    MMCH("MM_CH", "MMCH008001", "少儿中高端医疗风控模型", "少儿中高端医疗"),

    SCOR_LE("Scor_LE", "Scor_LE008001", "法再两全寿险风控模型", "法再两全寿险"),
    SCOR_L("Scor_L", "Scor_L008001", "法再寿险风控模型", "法再寿险"),
    ;


    private String code;
    private String apiNo;
    private String info;
    private String apiTypeName;

    ModelNumberEnum(String code, String apiNo, String info, String apiTypeName) {
        this.code = code;
        this.apiNo = apiNo;
        this.info = info;
        this.apiTypeName = apiTypeName;
    }


    public static ModelNumberEnum buildModelEnum(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        return Arrays.stream(ModelNumberEnum.values()).filter(modelNumberEnum -> modelNumberEnum.getCode().equals(code)).findFirst().orElse(null);
    }

    public static Boolean isCHModel(String code) {
        if (StringUtils.isBlank(code)) {
            return false;
        }
        ModelNumberEnum modelNumberEnum = Arrays.stream(ModelNumberEnum.values()).filter(x -> x.getCode().equals(code)).findFirst().orElse(null);
        return modelNumberEnum != null && modelNumberEnum.getCode().endsWith("CH");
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

    public String getApiTypeName() {
        return apiTypeName;
    }

    public void setApiTypeName(String apiTypeName) {
        this.apiTypeName = apiTypeName;
    }
}
