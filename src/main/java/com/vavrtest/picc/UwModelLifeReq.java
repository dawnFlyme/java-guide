package com.vavrtest.picc;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

public class UwModelLifeReq {

    @JsonProperty("insuredCertNo")
    private String insuredCertNo;

    @JsonProperty("agentCode")
    private String agentCode;

    @JsonProperty("tOrg")
    private String tOrg;

    @JsonProperty("fOrg")
    private String fOrg;

    @JsonProperty("ifDisease")
    private Integer ifDisease;

    @JsonProperty("ifFamilyHst")
    private Integer ifFamilyHst;

    @JsonProperty("ifClaimDenial")
    private Integer ifClaimDenial;

    @JsonProperty("premiumInstallment")
    private Double premiumInstallment;

    @JsonProperty("insuredAmt")
    private Double insuredAmt;

    @JsonProperty("riskScore")
    private Double riskScore;

    public String getInsuredCertNo() {
        return insuredCertNo;
    }

    public void setInsuredCertNo(String insuredCertNo) {
        this.insuredCertNo = insuredCertNo;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public String gettOrg() {
        return tOrg;
    }

    public void settOrg(String tOrg) {
        this.tOrg = tOrg;
    }

    public String getfOrg() {
        return fOrg;
    }

    public void setfOrg(String fOrg) {
        this.fOrg = fOrg;
    }

    public Integer getIfDisease() {
        return ifDisease;
    }

    public void setIfDisease(Integer ifDisease) {
        this.ifDisease = ifDisease;
    }

    public Integer getIfFamilyHst() {
        return ifFamilyHst;
    }

    public void setIfFamilyHst(Integer ifFamilyHst) {
        this.ifFamilyHst = ifFamilyHst;
    }

    public Integer getIfClaimDenial() {
        return ifClaimDenial;
    }

    public void setIfClaimDenial(Integer ifClaimDenial) {
        this.ifClaimDenial = ifClaimDenial;
    }

    public Double getPremiumInstallment() {
        return premiumInstallment;
    }

    public void setPremiumInstallment(Double premiumInstallment) {
        this.premiumInstallment = premiumInstallment;
    }

    public Double getInsuredAmt() {
        return insuredAmt;
    }

    public void setInsuredAmt(Double insuredAmt) {
        this.insuredAmt = insuredAmt;
    }

    public Double getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(Double riskScore) {
        this.riskScore = riskScore;
    }
}
