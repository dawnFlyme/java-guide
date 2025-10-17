package com.dsjson;

import org.apache.commons.lang3.StringUtils;

public enum DataSourceCode {

    YBCY_LIFE_PA("yibaoLife", "medex", "亿保寿险意外", "M1017", "api_service.log_ds_yibao", 0),

    YBCY_CI("yibaoCi", "medex", "亿保重疾", "M3011", "api_service.log_ds_yibao", 0),

    YBCY_MEDEX("yibaoMedex", "medex", "亿保医疗", "M3004", "api_service.log_ds_yibao", 0),

    YBCY("yibao", "medex", "亿保", "亿保", "api_service.log_ds_yibao", 0),

    SLYK("yikang", "region", "medex", "数联易康", "/zlxx/v19", "api_service.log_ds_yikang", 0),

    CQHS("haisheng", "region", "medex", "重庆海盛", "/treatment/score/r", "api_service.log_ds_haisheng", "200", "95"),
    CQHS_V2("haisheng_v2", "region", "medex", "重庆海盛V2", "/treatment/score/r", "api_service.log_ds_haisheng", "200", "95"),
    CQHS_V3("haisheng_v3", "region", "medex", "重庆海盛V3", "/treatment/underwrite/r/fz", "api_service.log_ds_haisheng", "200", "95"),

    BR("bairong", "finance", "百融", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BR_V2("bairong_v2", "finance", "百融V2", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BR_V2_IdTwo_z("bairong_v2_idtwo_z", "finance", "百融V2二要素", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_BehavioRisk_fz("bairong_v2_behaviorisk_fz", "finance", "百融V2行为", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_InsurancEva_fz("bairong_v2_insuranceva_fz", "behavior", "百融V2保险意向", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_Custportrait_fz("bairong_v2_custportrait_fz", "behavior", "百融V2画像", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BH("baihang", "finance", "百行", "/antifraudPrd", "api_service.log_ds_baihang", "000"),

    YLZ("yilianzhong", "region", "medex", "易联众", "/ylzbigdata/rs/data", "api_service.log_ds_yilianzhong", "0"),

    TD("tongdun", "finance", "同盾", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),

    TD_V2("tongdun_v2", "finance", "同盾V2", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_QHYFK("tongdun_v2_qhyfk", "finance", "同盾V2全行业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_FJRYFK("tongdun_v2_fjryfk", "finance", "同盾V2非金融业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),
    TD_V2_JRYFK("tongdun_v2_jryfk", "finance", "同盾V2金融业风控评分", "/bodyguard/apply", "api_service.log_ds_tongdun", "200"),


    JD("jindou", "national", "medex", "金豆", "/commercial-insurance/score", "api_service.log_ds_jindou_sb", 200, "96"),

    JD_V2("jindou_v2", "national", "medex", "金豆V2", "/score/V2", "api_service.log_ds_jindou_sb", 200, "96"),
    JD_V3("jindou_v3", "national", "medex", "金豆V3", "/score/V2", "api_service.log_ds_jindou_sb", 200, "96"),

    BHA("baihang_alpha", "finance", "百行alpha", "Alpha", "api_service.log_ds_baihang_alpha", "0000"),

    LT("lingtu", "region", "medex", "零图", "/insure_risk", "api_service.log_ds_lingtu", 200, "93"),
    LT_V2("lingtu_v2", "national", "medex", "零图V2", "/insure_risk/v2", "api_service.log_ds_lingtu", 200, "93"),
    LT_V3("lingtu_v3", "national", "medex", "零图V3", "/insure_risk/v3", "api_service.log_ds_lingtu", 200, "93"),
    LT_V3_HPL("lingtu_v3_hpl", "national", "medex", "零图V3带医院", "/insure_risk/v3/hospital", "api_service.log_ds_lingtu", 200, "93"),
    LT_V3_TICKET("lingtu_v3_ticket", "national", "medex", "零图V3电票", "/insure_risk/v3/ticket", "api_service.log_ds_lingtu", 200, "93"),
    LT_V3_TICKET_ND("lingtu_v3_ticket_nd", "national", "medex", "零图V3电票无诊断", "/insure_risk/v3/ticket/nd", "api_service.log_ds_lingtu", 200, "93"),

    LEYUE("leyue", "region", "medex", "乐约健康", "CL204", "api_service.log_ds_leyue", "1", "92"),

    LEYUE_V2("leyue_v2", "region", "medex", "乐约健康V2", "CL200", "api_service.log_ds_leyue", "1", "92"),
    LEYUE_V2_NATIONAL("leyue_v2_national", "national", "medex", "乐约健康V2全国无诊断", "CL200/National", "api_service.log_ds_leyue", "1", "92"),
    LEYUE_V3("leyue_v3", "national", "medex", "乐约健康V3", "CL200/V3", "api_service.log_ds_leyue", "1", "92"),

    HAINA("haina", "finance", "海纳", "AF", "api_service.log_ds_haina", "0"),
    HAINA_CI("haina_ci", "finance", "海纳综合指数", "AF", "api_service.log_ds_haina", "0"),
    HAINA_AF("haina_af", "finance", "海纳反欺诈", "AF", "api_service.log_ds_haina", "0"),

    SLYK_V2("yikang_v2", "region", "medex", "数联易康V2", "iask", "api_service.log_ds_yikang", "10001", "98"),
    SLYK_V3("yikang_v3", "region", "medex", "数联易康V3", "yikang/v3", "api_service.log_ds_yikang", "10001", "98"),

    QUYi("quyi", "region", "medex", "趣医", "quyiApi", "api_service.log_ds_quyi", "SUCCESS"),
    YINSHU("yinshu", "national", "medex", "因数", "yinshu/v1", "api_service.log_ds_yinshu", "0"),
    YINSHU_V2("yinshu_v2", "national", "medex", "因数V2", "yinshu/v2", "api_service.log_ds_yinshu", "0"),
    YINSHU_V3("yinshu_v3", "national", "medex", "因数V3", "yinshu/v3", "api_service.log_ds_yinshu", "0"),
    YINSHU_V3_WITH_DIS("yinshu_v3_with_dis", "national", "medex", "因数V3", "yinshu/v3", "api_service.log_ds_yinshu", "0"),
    YINSHU_V3_WITHOUT_DIS("yinshu_v3_without_dis", "national", "medex", "因数V3", "yinshu/v3", "api_service.log_ds_yinshu", "0"),
    BEE("bee", "medex", "beetech内部", "bee", "api_service.inner_medical_data", "0"),
    BEE_V2("bee_v2", "medex", "beetech内部", "bee_v2", "api_service.ds_medical_data", "0"),
    YIFANGJS("yifangjs", "region", "medex", "翼方健数", "yifangjs/v1", "api_service.log_ds_yifangjs", "200"),
    YIFANGJS_V2("yifangjs_v2", "region", "medex", "翼方健数V2", "yifangjs/v2", "api_service.log_ds_yifangjs", "200"),
    ZHONGHUSY("zhonghusy", "national", "medex", "中互数研", "zhonghusy/v1", "api_service.log_ds_zhonghuys", "2000"),
    ZHONGHUSY_V2("zhonghusy_v2", "national", "medex", "中互数研V2", "zhonghusy/v2", "api_service.log_ds_zhonghuys", "2000"),
    LEFAN("lefan", "region", "medex", "乐凡", "lefan/v1", "api_service.log_ds_lefan", "0"),


    SHUJUBAO("shujubao", "finance", "银行卡消费画像评估", "/all", "api_service.log_ds_shujubao", "10000"),
    SHUJUBAO_LABEL_TEN("shujubao_label_ten", "finance", "银行卡消费画像评估-10个标签", "/10137", "api_service.log_ds_shujubao", "10000"),
    SHUJUBAO_LABEL_FIFTY("shujubao_label_fifty", "finance", "银行卡消费画像评估-50个标签", "/10138", "api_service.log_ds_shujubao", "10000"),
    SHUJUBAO_LABEL_HUNDRED("shujubao_label_hundred", "finance", "银行卡消费画像评估-100个标签", "/10139", "api_service.log_ds_shujubao", "10000"),
    SHUJUBAO_LABEL_TWO_HUNDRED("shujubao_label_two_hundred", "finance", "银行卡消费画像评估-200个标签", "/10140", "api_service.log_ds_shujubao", "10000"),

    QiXiangYun("qixiangyun", "invoice", "发票查验", "/qixiangyun", "api_service.log_ds_qixiangyun", "20000"),

    QiXiangYun_CZPJ("qixiangyun_czpj", "invoice", "财政发票查验", "/qixiangyun", "api_service.log_ds_qixiangyun", "20000"),


    FenDanYun("fendanyun", "invoice", "发票查验", "/fendanyuan", "api_service.log_ds_fendanyuan", "200"),
    FenDanYun_checkInputNonTax("fendanyun_checkInputNonTax", "invoice", "非税票据核验", "checkInputNonTax", "api_service.log_ds_fendanyuan", "200"),
    FenDanYun_checkResultListDetail("fendanyun_checkResultListDetail", "invoice", "非税票据清单明细", "checkResultListDetail", "api_service.log_ds_fendanyuan", "200"),

    BR_CORP("brcorp", "corp", "百融企业征信", "brcorp", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizSocialInsuranceTime("brcorp_BizSocialInsuranceTime", "corp", "企业参保及公积金缴纳信息分析", "BizSocialInsuranceTime", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizAdminPenaltySea("brcorp_BizAdminPenaltySea", "corp", "企业行政处罚信息查询", "BizAdminPenaltySea", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizAnnualReport("brcorp_BizAnnualReport", "corp", "企业年报信息", "BizAnnualReport", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizApplyLoanEnterprise_Str("brcorp_BizApplyLoanEnterprise_Str", "corp", "借贷意向验证-企业增强版", "BizApplyLoanEnterprise_Str", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizBaseInfo("brcorp_BizBaseInfo", "corp", "企业工商基本信息", "BizBaseInfo", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizBreakPromiseList("brcorp_BizBreakPromiseList", "corp", "企业失信名单", "BizBreakPromiseList", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizExecutor("brcorp_BizExecutor", "corp", "企业被执行人信息", "BizExecutor", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizHxResExecutor("brcorp_BizHxResExecutor", "corp", "企业限制高消费信息", "BizHxResExecutor", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizJudicialAuctionSea("brcorp_BizJudicialAuctionSea", "corp", "企业司法拍卖信息查询", "BizJudicialAuctionSea", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizOpException("brcorp_BizOpException", "corp", "经营异常", "BizOpException", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizSeriousViolation("brcorp_BizSeriousViolation", "corp", "列入严重违法失信企业名单（黑名单）", "BizSeriousViolation", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizShellScan("brcorp_BizShellScan", "corp", "列入严重违法失信企业名单（黑名单）", "BizShellScan", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizTaxExceptionHc("brcorp_BizTaxExceptionHc", "corp", "企业纳税非正常户核查", "BizTaxExceptionHc", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizTaxSeriousViolationHc("brcorp_BizTaxSeriousViolationHc", "corp", "企业重大税收违法案件信息核查", "BizTaxSeriousViolationHc", "api_service.log_ds_bairong_corp", "20000"),
    BR_CORP_BizUncreditExecutor("brcorp_BizUncreditExecutor", "corp", "企业失信被执行人信息", "BizUncreditExecutor", "api_service.log_ds_bairong_corp", "20000"),


    BR_V2_INSURANCE("bairong_v2_insurance", "insurance", "百融V2保险", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_CustRisk("bairong_v2_insurance_CustRisk", "insurance", "客户风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_ApplyEvaluate("bairong_v2_insurance_ApplyEvaluate", "insurance", "借贷意向验证3.0", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_FinRisk_A("bairong_v2_insurance_FinRisk_A", "insurance", "财务风险筛查A", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_InsurancePrefer("bairong_v2_insurance_InsurancePrefer", "insurance", "保险偏好", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_OccupationalRiskGradation("bairong_v2_insurance_OccupationalRiskGradation", "insurance", "职业风险等级", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_PersonProperty("bairong_v2_insurance_PersonProperty", "insurance", "人口属性", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_RuleAccidentRiskScreening("bairong_v2_insurance_RuleAccidentRiskScreening", "insurance", "意外险风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_RuleGarageAnFrRisk("bairong_v2_insurance_RuleGarageAnFrRisk", "insurance", "修理厂4S店骗保风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_RuleGoodsLossPengciAnFrRisk("bairong_v2_insurance_RuleGoodsLossPengciAnFrRisk", "insurance", "物损碰瓷风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_RuleInjuredPengciAnFrRisk("bairong_v2_insurance_RuleInjuredPengciAnFrRisk", "insurance", "人伤碰瓷风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_RuleInjuredScalperAnFrRisk("bairong_v2_insurance_RuleInjuredScalperAnFrRisk", "insurance", "人伤黄牛风险筛查", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),
    BR_V2_Usereva_insA("bairong_v2_insurance_Usereva_insA", "insurance", "保险用户评估A", "/insureApi/M1000", "api_service.log_ds_bairong", "00"),

    BR_V2_PORTRAIT("bairong_v2_portrait", "portrait", "百融V2画像", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_FraudRelation_g("bairong_v2_portrait_FraudRelation_g", "portrait", "团伙欺诈排查（通用版）", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_InfoRelation("bairong_v2_portrait_InfoRelation", "portrait", "申请信息评估", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_KeyAttribution("bairong_v2_portrait_KeyAttribution", "portrait", "身份证号手机号归属地", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_LabelConPrefe("bairong_v2_portrait_LabelConPrefe", "portrait", "标签产品-消费偏好", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_SpecialList_c("bairong_v2_portrait_SpecialList_c", "portrait", "特殊名单验证", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_TotalLoan("bairong_v2_portrait_TotalLoan", "portrait", "借贷行为验证", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_WealthPortraitLabel("bairong_v2_portrait_WealthPortraitLabel", "portrait", "财富画像标签", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_scoredpurpower("bairong_v2_portrait_scoredpurpower", "portrait", "数据产品模型-消费能力等级", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_AntifraudRiskDis("bairong_v2_portrait_AntifraudRiskDis", "portrait", "涉赌涉诈风险识别", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_CarVerify("bairong_v2_portrait_CarVerify", "portrait", "车主画像评估", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_GrayList("bairong_v2_portrait_GrayList", "portrait", "灰名单", "/portrait", "api_service.log_ds_bairong", "00"),
    BR_V2_ExecutionLimite("bairong_v2_portrait_ExecutionLimite", "portrait", "法院被执行人-限高版", "/portrait", "api_service.log_ds_bairong", "00"),

    BR_V2_PopulationDerivation("bairong_v2_portrait_PopulationDerivation", "portrait", "人口衍生", "/portrait", "api_service.log_ds_bairong", "00"),


    BR_V2_INTEGRATE("bairong_v2_integrate", "integrate", "百融V2整合", "/integrate", "api_service.log_ds_bairong", "00"),
    BR_V2_IdStatusCheck("bairong_v2_integrate_IdStatusCheck", "integrate", "身份证户籍状态验证", "/integrate", "api_service.log_ds_bairong", "00"),
    BR_V2_TelCheckPro("bairong_v2_integrate_TelCheckPro", "integrate", "手机三要素详版", "/integrate", "api_service.log_ds_bairong", "00"),
    BR_V2_TelDownNum("bairong_v2_integrate_TelDownNum", "integrate", "手机3个月停机次数验证", "/integrate", "api_service.log_ds_bairong", "00"),
    BR_V2_TelPeriodPr("bairong_v2_integrate_TelPeriodPr", "integrate", "手机在网时长高级版", "/integrate", "api_service.log_ds_bairong", "00"),

    BR_V2_AirTravel_c1("bairong_v2_integrate_AirTravel_c1", "integrate", "航旅—舱位偏好评分", "/integrate", "api_service.log_ds_bairong", "00"),
    BR_V2_HIE_A_PRO("bairong_v2_integrate_HIE_A_PRO", "integrate", "人身险风险模型评分A-高级版", "/integrate", "api_service.log_ds_bairong", "00"),


    CheChen("chechen", "finance", "车宸", "/chechen", "api_service.log_ds_chechen", "0"),
    CheChen_Repayment_Index("chechen_Repayment_Index", "behavior", "偿还指数", "Repayment_Index", "api_service.log_ds_chechen", "0"),
    CheChen_Default_Risk_Index_A("chechen_Default_Risk_Index_A", "behavior", "违约风险指数(A）", "Default_Risk_Index_A", "api_service.log_ds_chechen", "0"),
    CheChen_Default_Risk_Index("chechen_Default_Risk_Index", "behavior", "违约风险指数", "Default_Risk_Index", "api_service.log_ds_chechen", "0"),
    CheChen_Identity_Profile_Model("chechen_Identity_Profile_Model", "behavior", "身份画像模型", "Identity_Profile_Model", "api_service.log_ds_chechen", "0"),
    CheChen_Multi_Behavior_Verify("chechen_Multi_Behavior_Verify", "behavior", "多头行为验证", "Multi_Behavior_Verify", "api_service.log_ds_chechen", "0"),
    CheChen_Multi_Intention_Verify("chechen_Multi_Intention_Verify", "behavior", "多头意向验证", "Multi_Intention_Verify", "api_service.log_ds_chechen", "0"),
    CheChen_Targeted_Risk_Verify("chechen_Targeted_Risk_Verify", "behavior", "靶向风险验证", "Targeted_Risk_Verify", "api_service.log_ds_chechen", "0"),
    CheChen_Id_Special_Qual_Class("chechen_Id_Special_Qual_Class", "behavior", "身份特殊资质分类", "Id_Special_Qual_Class", "api_service.log_ds_chechen", "0"),
    CheChen_Insurance_Intention("chechen_Insurance_Intention", "behavior", "保险意向", "Insurance_Intention", "api_service.log_ds_chechen", "0"),
    CheChen_Fraud_Ring_Detection("chechen_Fraud_Ring_Detection", "behavior", "欺诈团伙查验", "Fraud_Ring_Detection", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelA("chechen_YinChuang_ModelA", "behavior", "银创模型A", "YinChuang_ModelA", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelB("chechen_YinChuang_ModelB", "behavior", "银创模型B", "YinChuang_ModelB", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelC("chechen_YinChuang_ModelC", "behavior", "银创模型C", "YinChuang_ModelC", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelD("chechen_YinChuang_ModelD", "behavior", "银创模型D", "YinChuang_ModelD", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelE("chechen_YinChuang_ModelE", "behavior", "银创模型E", "YinChuang_ModelE", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelF("chechen_YinChuang_ModelF", "behavior", "银创模型F", "YinChuang_ModelF", "api_service.log_ds_chechen", "0"),
    CheChen_YinChuang_ModelG("chechen_YinChuang_ModelG", "behavior", "银创模型G", "YinChuang_ModelG", "api_service.log_ds_chechen", "0"),

    SHGSISHUO("shgsishuo", "region", "medex", "上海思朔", "shgsishuo/v1", "api_service.log_ds_shgsishuo", "200"),

    ;


    private String type;
    private String code;
    private String scopeType;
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

    DataSourceCode(String code, String scopeType, String type, String info, String sourceApiNo, String tableName, Object responseCode) {
        this.type = type;
        this.scopeType = scopeType;
        this.code = code;
        this.info = info;
        this.sourceApiNo = sourceApiNo;
        this.tableName = tableName;
        this.responseCode = responseCode;
    }

    DataSourceCode(String code, String scopeType, String type, String info, String sourceApiNo, String tableName, Object responseCode, String dataCode) {
        this.code = code;
        this.type = type;
        this.scopeType = scopeType;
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

    public String getScopeType() {
        return scopeType;
    }

    public void setScopeType(String scopeType) {
        this.scopeType = scopeType;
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
