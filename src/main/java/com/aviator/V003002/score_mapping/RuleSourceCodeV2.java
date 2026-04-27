package com.aviator.V003002.score_mapping;

public enum RuleSourceCodeV2 {

    LIFE("life", "寿险规则"),
    LIFE_V6("life_v6", "寿险V6分数对应"),
    CI("ci", "重疾险规则"),
    CI_V6("ci_v6", "重疾V6分数对应"),
    PA("pa", "意外险规则"),
    APA("apa", "综合意外规则"),
    MEDEX("medex", "医疗险规则"),
    MEDEX_V6("medex_v6", "医疗险V6分数对应规则"),
    CANCER("ca", "防癌险规则"),
    CANCER_V6("ca_v6", "防癌v6版本分数规则"),
    POLICY_CI("policy_ci", "投保人重疾险规则"),
    KI("ki", "特定疾病-肾"),
    PINGANCAI_PA("pac_pa", "平安财意外分数对应"),
    CI_SUB("ci_sub", "重疾次标分数对应"),
    MEDEX_V2("medex_v2", "医疗险V2分数对应规则"),
    TAIPINGCAI_MEDEX("tpc_medex", "太平财医疗分数对应规则"),
    BH_LIFE("bh_life", "渤海寿险分数对应规则"),
    CI_SUB_V2("ci_sub_v2", "国寿重疾次标分数对应"),
    LTC("ltc", "恒安护理模型分数对应"),
    MED_SUB("med_sub", "国寿医疗次标分数对应"),
    CANCER_V7("ca_v7", "防癌v7版本分数规则"),
    FOSUN_UHI_CI("fosun_uhi_ci", "复星联合重疾分数对应规则"),
    FOSUN_UHI_MEDEX("fosun_uhi_medex", "复星联合医疗分数对应规则"),
    ICBXAXA_CI("icbcaxa_ci", "工银安盛重疾分数对应规则"),
    MEDEX_ME("medex_me", "免健告医疗分数对应表"),
    MEDEX_MM("medex_mm", "中端医疗分数对应表"),
    LIFE_LT("life_lt", "定寿分数对应表"),
    PAH("pah", "高额意外分数对应表"),
    CI_V8("ci_v8", "重疾V8分数对应"),
    PAM("pam", "综合意外分数对应表"),
    FOSUN_UHI_ME("fosun_uhi_me", "复星联合医疗分数对应规则"),
    CANCER_V8("ca_v8", "防癌v8版本分数规则"),
    LIFE_LW("life_lw", "非定寿分数对应表"),
    PAA("paa", "意外津贴分数对应表"),
    MEDEX_MZ("medex_mz", "零免赔医疗分数对应表"),
    DJBX_LIFE("djbx_life", "大家保险寿险分数对应规则"),
    MEDEX_V8("medex_v8", "一般医疗V8分数对应表"),
    SCOR_LE("scor_le", "法再两全寿险分数对应表"),
    SCOR_L("scor_l", "法再寿险分数对应表"),
    ;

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
