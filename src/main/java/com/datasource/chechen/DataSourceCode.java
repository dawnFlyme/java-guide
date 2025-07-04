package com.datasource.chechen;

import cn.hutool.core.util.IdUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public enum DataSourceCode {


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


    public static void main(String[] args) {

        Arrays.stream(DataSourceCode.values()).forEach(dataSourceCode -> {
//            System.out.println(dataSourceCode.getCode());
            System.out.println(IdUtil.fastSimpleUUID());
        });
    }
}
