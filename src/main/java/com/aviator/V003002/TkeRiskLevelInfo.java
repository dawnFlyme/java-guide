package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;


/**
 * 众惠返回结果
 *
 * @author xiaofei
 * @date 2023/10/09
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeRiskLevelInfo extends TkeScoreInfo{


    /**
     *
     */
    private String medicalRiskLevel;
    private String financialRiskLevel;
    private String behaviorRiskLevel;


    public String getMedicalRiskLevel() {
        return medicalRiskLevel;
    }

    public void setMedicalRiskLevel(String medicalRiskLevel) {
        this.medicalRiskLevel = medicalRiskLevel;
    }

    public String getFinancialRiskLevel() {
        return financialRiskLevel;
    }

    public void setFinancialRiskLevel(String financialRiskLevel) {
        this.financialRiskLevel = financialRiskLevel;
    }

    public String getBehaviorRiskLevel() {
        return behaviorRiskLevel;
    }

    public void setBehaviorRiskLevel(String behaviorRiskLevel) {
        this.behaviorRiskLevel = behaviorRiskLevel;
    }

    public String toString() {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (Exception e) {
            return null;
        }
    }
}
