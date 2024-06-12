package com.dsjson;

import org.apache.commons.lang3.StringUtils;

public enum DataSourceCode {

    YBCY_LIFE_PA("yibaoLife", "medex", "亿保寿险意外", "M1017", "api_service.log_ds_yibao", 0),

    YBCY_CI("yibaoCi", "medex", "亿保重疾", "M3011", "api_service.log_ds_yibao", 0),

    YBCY_MEDEX("yibaoMedex", "medex", "亿保医疗", "M3004", "api_service.log_ds_yibao", 0),

    YBCY("yibao", "medex", "亿保", "亿保", "api_service.log_ds_yibao", 0),

    SLYK("yikang", "medex", "数联易康", "/zlxx/v19", "api_service.log_ds_yikang", 0),

    CQHS("haisheng", "medex", "重庆海盛", "/treatment/score/r", "api_service.log_ds_haisheng", "200", "95"),
    CQHS_V2("haisheng_v2", "medex", "重庆海盛V2", "/treatment/score/r", "api_service.log_ds_haisheng", "200", "95"),
    CQHS_V3("haisheng_v3", "medex", "重庆海盛V3", "/treatment/underwrite/r/fz", "api_service.log_ds_haisheng", "200", "95"),

    BR("bairong", "finance", "百融", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BR_V2("bairong_v2", "finance", "百融V2", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BR_V2_IdTwo_z("bairong_v2_idtwo_z", "finance", "百融V2二要素", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_BehavioRisk_fz("bairong_v2_behaviorisk_fz", "finance", "百融V2行为", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_InsurancEva_fz("bairong_v2_insuranceva_fz", "finance", "百融V2保险意向", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_Custportrait_fz("bairong_v2_custportrait_fz", "finance", "百融V2画像", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BH("baihang", "finance", "百行", "/antifraudPrd", "api_service.log_ds_baihang", "000"),

    YLZ("yilianzhong", "medex", "易联众", "/ylzbigdata/rs/data", "api_service.log_ds_yilianzhong", "0"),

    TD("tongdun", "finance", "同盾", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),

    TD_V2("tongdun_v2", "finance", "同盾V2", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_QHYFK("tongdun_v2_qhyfk", "finance", "同盾V2全行业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_FJRYFK("tongdun_v2_fjryfk", "finance", "同盾V2非金融业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_JRYFK("tongdun_v2_jryfk", "finance", "同盾V2金融业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),


    JD("jindou", "medex", "金豆", "/commercial-insurance/score", "api_service.log_ds_jindou_sb", 200, "96"),

    JD_V2("jindou_v2", "medex", "金豆V2", "/score/V2", "api_service.log_ds_jindou_sb", 200, "96"),
    JD_V3("jindou_v3", "medex", "金豆V3", "/score/V2", "api_service.log_ds_jindou_sb", 200, "96"),

    BHA("baihang_alpha", "finance", "百行alpha", "Alpha", "api_service.log_ds_baihang_alpha", "0000"),

    LT("lingtu", "medex", "零图", "/insure_risk", "api_service.log_ds_lingtu", 200, "93"),
    LT_V2("lingtu_v2", "medex", "零图V2", "/insure_risk/V2", "api_service.log_ds_lingtu", 200, "93"),

    LEYUE("leyue", "medex", "乐约健康", "CL204", "api_service.log_ds_leyue", "1", "92"),

    LEYUE_V2("leyue_v2", "medex", "乐约健康V2", "CL200", "api_service.log_ds_leyue", "1", "92"),

    HAINA("haina", "finance", "海纳", "AF", "api_service.log_ds_haina", "0"),
    HAINA_CI("haina_ci", "finance", "海纳综合指数", "AF", "api_service.log_ds_haina", "0"),
    HAINA_AF("haina_af", "finance", "海纳反欺诈", "AF", "api_service.log_ds_haina", "0"),

    SLYK_V2("yikang_v2", "medex", "数联易康V2", "iask", "api_service.log_ds_yikang", "10001", "98"),

    QUYi("quyi", "medex", "趣医", "quyiApi", "api_service.log_ds_quyi", "SUCCESS"),
    YINSHU("yinshu", "medex", "因数", "yinshu/v1", "api_service.log_ds_yinshu", "0"),
    YINSHU_V2("yinshu_v2", "medex", "因数V2", "yinshu/v2", "api_service.log_ds_yinshu", "0"),
    BEE("bee", "medex", "beetech内部", "bee", "api_service.inner_medical_data", "0"),
    BEE_V2("bee_v2", "medex", "beetech内部", "bee_v2", "api_service.ds_medical_data", "0"),
    ;


    private String type;
    private String code;
    private String info;
    private String sourceApiNo;
    private String tableName;
    private Object responseCode;
    private String dataCode = "";

    DataSourceCode(String code, String info) {
        this.code = code;
        this.info = info;
    }

    DataSourceCode(String code, String type, String info, String sourceApiNo, String tableName, Object responseCode) {
        this.type = type;
        this.code = code;
        this.info = info;
        this.sourceApiNo = sourceApiNo;
        this.tableName = tableName;
        this.responseCode = responseCode;
    }

    DataSourceCode(String code, String type, String info, String sourceApiNo, String tableName, Object responseCode, String dataCode) {
        this.code = code;
        this.type = type;

        this.info = info;
        this.sourceApiNo = sourceApiNo;
        this.tableName = tableName;
        this.responseCode = responseCode;
        this.dataCode = dataCode;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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


    public String getSourceApiNo() {
        return sourceApiNo;
    }

    public void setSourceApiNo(String sourceApiNo) {
        this.sourceApiNo = sourceApiNo;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getDataCode() {
        return dataCode;
    }

    public void setDataCode(String dataCode) {
        this.dataCode = dataCode;
    }

    public Object getResponseCode() {
        return responseCode;
    }

    public DataSourceCode setResponseCode(Object responseCode) {
        this.responseCode = responseCode;
        return this;
    }

    public static DataSourceCode getDataSourceEnum(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        for (DataSourceCode result : DataSourceCode.values()) {
            if (result.code.equals(code)) {
                return result;
            }
        }
        return null;
    }

}
