package com.aviator.CL001001;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeClaimScore {

    private String healthIcdName;
    private String healthFrequency;
    private String healthCost;
    private String healthHospital;

    private Integer financialLendAcctCnt;
    private Integer financialLendOrgCnt;
    private String financialBlackList;
    private String financialConsumLmt;
    private String financialExecuted;


    public String getHealthIcdName() {
        return healthIcdName;
    }

    public void setHealthIcdName(String healthIcdName) {
        this.healthIcdName = healthIcdName;
    }

    public String getHealthFrequency() {
        return healthFrequency;
    }

    public void setHealthFrequency(String healthFrequency) {
        this.healthFrequency = healthFrequency;
    }

    public String getHealthCost() {
        return healthCost;
    }

    public void setHealthCost(String healthCost) {
        this.healthCost = healthCost;
    }

    public String getHealthHospital() {
        return healthHospital;
    }

    public void setHealthHospital(String healthHospital) {
        this.healthHospital = healthHospital;
    }

    public Integer getFinancialLendAcctCnt() {
        return financialLendAcctCnt;
    }

    public void setFinancialLendAcctCnt(Integer financialLendAcctCnt) {
        this.financialLendAcctCnt = financialLendAcctCnt;
    }

    public Integer getFinancialLendOrgCnt() {
        return financialLendOrgCnt;
    }

    public void setFinancialLendOrgCnt(Integer financialLendOrgCnt) {
        this.financialLendOrgCnt = financialLendOrgCnt;
    }

    public String getFinancialBlackList() {
        return financialBlackList;
    }

    public void setFinancialBlackList(String financialBlackList) {
        this.financialBlackList = financialBlackList;
    }

    public String getFinancialConsumLmt() {
        return financialConsumLmt;
    }

    public void setFinancialConsumLmt(String financialConsumLmt) {
        this.financialConsumLmt = financialConsumLmt;
    }

    public String getFinancialExecuted() {
        return financialExecuted;
    }

    public void setFinancialExecuted(String financialExecuted) {
        this.financialExecuted = financialExecuted;
    }

    @Override
    public String toString() {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (Exception e) {
            return null;
        }
    }
}
