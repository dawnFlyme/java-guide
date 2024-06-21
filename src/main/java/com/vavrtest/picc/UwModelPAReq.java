package com.vavrtest.picc;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UwModelPAReq {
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
    @JsonProperty("ifMultUw")
    private Integer ifMultUw;
    @JsonProperty("ifCiClaimHst")
    private Integer ifCiClaimHst;
    @JsonProperty("ifDisabilityHst")
    private Integer ifDisabilityHst;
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

    public Integer getIfMultUw() {
        return ifMultUw;
    }

    public void setIfMultUw(Integer ifMultUw) {
        this.ifMultUw = ifMultUw;
    }

    public Integer getIfCiClaimHst() {
        return ifCiClaimHst;
    }

    public void setIfCiClaimHst(Integer ifCiClaimHst) {
        this.ifCiClaimHst = ifCiClaimHst;
    }

    public Integer getIfDisabilityHst() {
        return ifDisabilityHst;
    }

    public void setIfDisabilityHst(Integer ifDisabilityHst) {
        this.ifDisabilityHst = ifDisabilityHst;
    }

    public Double getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(Double riskScore) {
        this.riskScore = riskScore;
    }
}
