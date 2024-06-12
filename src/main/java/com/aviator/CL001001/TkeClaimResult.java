package com.aviator.CL001001;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeClaimResult {

    private List<HealthInfo> healthInfo = new ArrayList<>();

    private Integer financialLendAcctCnt;
    private Integer financialLendOrgCnt;
    private String financialBlackList;
    private String financialConsumLmt;
    private String financialExecuted;
    private Integer financialNBankOrgCnt;
    private Integer financialNBankLendCnt;

    public List<HealthInfo> getHealthInfo() {
        return healthInfo;
    }

    public void setHealthInfo(List<HealthInfo> healthInfo) {
        this.healthInfo = healthInfo;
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

    public Integer getFinancialNBankOrgCnt() {
        return financialNBankOrgCnt;
    }

    public void setFinancialNBankOrgCnt(Integer financialNBankOrgCnt) {
        this.financialNBankOrgCnt = financialNBankOrgCnt;
    }

    public Integer getFinancialNBankLendCnt() {
        return financialNBankLendCnt;
    }

    public void setFinancialNBankLendCnt(Integer financialNBankLendCnt) {
        this.financialNBankLendCnt = financialNBankLendCnt;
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

    public static class HealthInfo {
        private String clinicDate;
        private String dischDate;
        private String medicalType;
        private String icdName;
        private String hospitalName;
        private String cost;

        public String getClinicDate() {
            return clinicDate;
        }

        public void setClinicDate(String clinicDate) {
            this.clinicDate = clinicDate;
        }

        public String getDischDate() {
            return dischDate;
        }

        public void setDischDate(String dischDate) {
            this.dischDate = dischDate;
        }

        public String getMedicalType() {
            return medicalType;
        }

        public void setMedicalType(String medicalType) {
            this.medicalType = medicalType;
        }

        public String getIcdName() {
            return icdName;
        }

        public void setIcdName(String icdName) {
            this.icdName = icdName;
        }

        public String getHospitalName() {
            return hospitalName;
        }

        public void setHospitalName(String hospitalName) {
            this.hospitalName = hospitalName;
        }

        public String getCost() {
            return cost;
        }

        public void setCost(String cost) {
            this.cost = cost;
        }
    }
}
