package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

public class UwModelLifeLogPo {
    private String insuredCertNo;

    private String agentCode;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime createDate;

    private String tOrgLife;
    private String fOrgLife;
    private Integer ifDiseaseLife;
    private Integer ifFamilyHstLife;
    private Integer ifClaimDenialLife;
    private Double premiumInstallmentLife;
    private Double insuredAmtLife;
    private Double riskScoreLife;

    private Integer insuredVolDeclineAllLife;
    private Integer insuredVolSurrenderAnnLife;
    private Integer insuredVolClaimNotAnnLife;
    private Integer insuredVolDecclaimNotAnnLife;
    private Integer insuredAsHolderVolClmAllLife;
    private Integer insuredAsHolderVolDecclmAllLife;

    private Double agentVolDeclineCiRateLife;
    private Double agentVolDeclineMedRateLife;
    private Double agentVolDeclineLifeRateLife;
    private Double agentVolDeclineRateLife;
    private Double agentVolCancelCiRateLife;
    private Double agentVol12mClaimMedRateLife;
    private Double agentVol12mClaimLifeRateLife;
    private Double agentVol12mClaimNotAnnRateLife;
    private Double agentVol24mClaimCiRateLife;
    private Double agentVol24mClaimMedRateLife;
    private Double agentVol24mClaimLifeRateLife;
    private Double agentVol24mClaimNotAnnRateLife;
    private Double agentVol36mClaimMedRateLife;
    private Double agentVolDecclaimMedRateLife;
    private Double agentVolDecclaimLifeRateLife;
    private Double agentVolDecclaimNotAnnRateLife;
    private Double agentInsuredAddCiPolRateLife;
    private Double agentInsuredAddMedPolRateLife;
    private Double agentInsuredAddLiifePolRateLife;
    private Double agentInsuredAddPolRateLife;
    private Double agentClmInsuredToHospitalLife;
    private Double agentClmInsuredToDiseaseLife;
    private Double agentClmInsuredToHospitalAndDiseaseLife;


    private String requestId;
    private String requestParam;
    private String responseCode;
    private String responseMessage;
    private Double riskRatio;
    private String riskQuantile;
    private String riskFactor;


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

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public String gettOrgLife() {
        return tOrgLife;
    }

    public void settOrgLife(String tOrgLife) {
        this.tOrgLife = tOrgLife;
    }

    public String getfOrgLife() {
        return fOrgLife;
    }

    public void setfOrgLife(String fOrgLife) {
        this.fOrgLife = fOrgLife;
    }

    public Integer getIfDiseaseLife() {
        return ifDiseaseLife;
    }

    public void setIfDiseaseLife(Integer ifDiseaseLife) {
        this.ifDiseaseLife = ifDiseaseLife;
    }

    public Integer getIfFamilyHstLife() {
        return ifFamilyHstLife;
    }

    public void setIfFamilyHstLife(Integer ifFamilyHstLife) {
        this.ifFamilyHstLife = ifFamilyHstLife;
    }

    public Integer getIfClaimDenialLife() {
        return ifClaimDenialLife;
    }

    public void setIfClaimDenialLife(Integer ifClaimDenialLife) {
        this.ifClaimDenialLife = ifClaimDenialLife;
    }

    public Double getPremiumInstallmentLife() {
        return premiumInstallmentLife;
    }

    public void setPremiumInstallmentLife(Double premiumInstallmentLife) {
        this.premiumInstallmentLife = premiumInstallmentLife;
    }

    public Double getInsuredAmtLife() {
        return insuredAmtLife;
    }

    public void setInsuredAmtLife(Double insuredAmtLife) {
        this.insuredAmtLife = insuredAmtLife;
    }

    public Double getRiskScoreLife() {
        return riskScoreLife;
    }

    public void setRiskScoreLife(Double riskScoreLife) {
        this.riskScoreLife = riskScoreLife;
    }

    public Integer getInsuredVolDeclineAllLife() {
        return insuredVolDeclineAllLife;
    }

    public void setInsuredVolDeclineAllLife(Integer insuredVolDeclineAllLife) {
        this.insuredVolDeclineAllLife = insuredVolDeclineAllLife;
    }

    public Integer getInsuredVolSurrenderAnnLife() {
        return insuredVolSurrenderAnnLife;
    }

    public void setInsuredVolSurrenderAnnLife(Integer insuredVolSurrenderAnnLife) {
        this.insuredVolSurrenderAnnLife = insuredVolSurrenderAnnLife;
    }

    public Integer getInsuredVolClaimNotAnnLife() {
        return insuredVolClaimNotAnnLife;
    }

    public void setInsuredVolClaimNotAnnLife(Integer insuredVolClaimNotAnnLife) {
        this.insuredVolClaimNotAnnLife = insuredVolClaimNotAnnLife;
    }

    public Integer getInsuredVolDecclaimNotAnnLife() {
        return insuredVolDecclaimNotAnnLife;
    }

    public void setInsuredVolDecclaimNotAnnLife(Integer insuredVolDecclaimNotAnnLife) {
        this.insuredVolDecclaimNotAnnLife = insuredVolDecclaimNotAnnLife;
    }

    public Integer getInsuredAsHolderVolClmAllLife() {
        return insuredAsHolderVolClmAllLife;
    }

    public void setInsuredAsHolderVolClmAllLife(Integer insuredAsHolderVolClmAllLife) {
        this.insuredAsHolderVolClmAllLife = insuredAsHolderVolClmAllLife;
    }

    public Integer getInsuredAsHolderVolDecclmAllLife() {
        return insuredAsHolderVolDecclmAllLife;
    }

    public void setInsuredAsHolderVolDecclmAllLife(Integer insuredAsHolderVolDecclmAllLife) {
        this.insuredAsHolderVolDecclmAllLife = insuredAsHolderVolDecclmAllLife;
    }

    public Double getAgentVolDeclineCiRateLife() {
        return agentVolDeclineCiRateLife;
    }

    public void setAgentVolDeclineCiRateLife(Double agentVolDeclineCiRateLife) {
        this.agentVolDeclineCiRateLife = agentVolDeclineCiRateLife;
    }

    public Double getAgentVolDeclineMedRateLife() {
        return agentVolDeclineMedRateLife;
    }

    public void setAgentVolDeclineMedRateLife(Double agentVolDeclineMedRateLife) {
        this.agentVolDeclineMedRateLife = agentVolDeclineMedRateLife;
    }

    public Double getAgentVolDeclineLifeRateLife() {
        return agentVolDeclineLifeRateLife;
    }

    public void setAgentVolDeclineLifeRateLife(Double agentVolDeclineLifeRateLife) {
        this.agentVolDeclineLifeRateLife = agentVolDeclineLifeRateLife;
    }

    public Double getAgentVolDeclineRateLife() {
        return agentVolDeclineRateLife;
    }

    public void setAgentVolDeclineRateLife(Double agentVolDeclineRateLife) {
        this.agentVolDeclineRateLife = agentVolDeclineRateLife;
    }

    public Double getAgentVolCancelCiRateLife() {
        return agentVolCancelCiRateLife;
    }

    public void setAgentVolCancelCiRateLife(Double agentVolCancelCiRateLife) {
        this.agentVolCancelCiRateLife = agentVolCancelCiRateLife;
    }

    public Double getAgentVol12mClaimMedRateLife() {
        return agentVol12mClaimMedRateLife;
    }

    public void setAgentVol12mClaimMedRateLife(Double agentVol12mClaimMedRateLife) {
        this.agentVol12mClaimMedRateLife = agentVol12mClaimMedRateLife;
    }

    public Double getAgentVol12mClaimLifeRateLife() {
        return agentVol12mClaimLifeRateLife;
    }

    public void setAgentVol12mClaimLifeRateLife(Double agentVol12mClaimLifeRateLife) {
        this.agentVol12mClaimLifeRateLife = agentVol12mClaimLifeRateLife;
    }

    public Double getAgentVol12mClaimNotAnnRateLife() {
        return agentVol12mClaimNotAnnRateLife;
    }

    public void setAgentVol12mClaimNotAnnRateLife(Double agentVol12mClaimNotAnnRateLife) {
        this.agentVol12mClaimNotAnnRateLife = agentVol12mClaimNotAnnRateLife;
    }

    public Double getAgentVol24mClaimCiRateLife() {
        return agentVol24mClaimCiRateLife;
    }

    public void setAgentVol24mClaimCiRateLife(Double agentVol24mClaimCiRateLife) {
        this.agentVol24mClaimCiRateLife = agentVol24mClaimCiRateLife;
    }

    public Double getAgentVol24mClaimMedRateLife() {
        return agentVol24mClaimMedRateLife;
    }

    public void setAgentVol24mClaimMedRateLife(Double agentVol24mClaimMedRateLife) {
        this.agentVol24mClaimMedRateLife = agentVol24mClaimMedRateLife;
    }

    public Double getAgentVol24mClaimLifeRateLife() {
        return agentVol24mClaimLifeRateLife;
    }

    public void setAgentVol24mClaimLifeRateLife(Double agentVol24mClaimLifeRateLife) {
        this.agentVol24mClaimLifeRateLife = agentVol24mClaimLifeRateLife;
    }

    public Double getAgentVol24mClaimNotAnnRateLife() {
        return agentVol24mClaimNotAnnRateLife;
    }

    public void setAgentVol24mClaimNotAnnRateLife(Double agentVol24mClaimNotAnnRateLife) {
        this.agentVol24mClaimNotAnnRateLife = agentVol24mClaimNotAnnRateLife;
    }

    public Double getAgentVol36mClaimMedRateLife() {
        return agentVol36mClaimMedRateLife;
    }

    public void setAgentVol36mClaimMedRateLife(Double agentVol36mClaimMedRateLife) {
        this.agentVol36mClaimMedRateLife = agentVol36mClaimMedRateLife;
    }

    public Double getAgentVolDecclaimMedRateLife() {
        return agentVolDecclaimMedRateLife;
    }

    public void setAgentVolDecclaimMedRateLife(Double agentVolDecclaimMedRateLife) {
        this.agentVolDecclaimMedRateLife = agentVolDecclaimMedRateLife;
    }

    public Double getAgentVolDecclaimLifeRateLife() {
        return agentVolDecclaimLifeRateLife;
    }

    public void setAgentVolDecclaimLifeRateLife(Double agentVolDecclaimLifeRateLife) {
        this.agentVolDecclaimLifeRateLife = agentVolDecclaimLifeRateLife;
    }

    public Double getAgentVolDecclaimNotAnnRateLife() {
        return agentVolDecclaimNotAnnRateLife;
    }

    public void setAgentVolDecclaimNotAnnRateLife(Double agentVolDecclaimNotAnnRateLife) {
        this.agentVolDecclaimNotAnnRateLife = agentVolDecclaimNotAnnRateLife;
    }

    public Double getAgentInsuredAddCiPolRateLife() {
        return agentInsuredAddCiPolRateLife;
    }

    public void setAgentInsuredAddCiPolRateLife(Double agentInsuredAddCiPolRateLife) {
        this.agentInsuredAddCiPolRateLife = agentInsuredAddCiPolRateLife;
    }

    public Double getAgentInsuredAddMedPolRateLife() {
        return agentInsuredAddMedPolRateLife;
    }

    public void setAgentInsuredAddMedPolRateLife(Double agentInsuredAddMedPolRateLife) {
        this.agentInsuredAddMedPolRateLife = agentInsuredAddMedPolRateLife;
    }

    public Double getAgentInsuredAddLiifePolRateLife() {
        return agentInsuredAddLiifePolRateLife;
    }

    public void setAgentInsuredAddLiifePolRateLife(Double agentInsuredAddLiifePolRateLife) {
        this.agentInsuredAddLiifePolRateLife = agentInsuredAddLiifePolRateLife;
    }

    public Double getAgentInsuredAddPolRateLife() {
        return agentInsuredAddPolRateLife;
    }

    public void setAgentInsuredAddPolRateLife(Double agentInsuredAddPolRateLife) {
        this.agentInsuredAddPolRateLife = agentInsuredAddPolRateLife;
    }

    public Double getAgentClmInsuredToHospitalLife() {
        return agentClmInsuredToHospitalLife;
    }

    public void setAgentClmInsuredToHospitalLife(Double agentClmInsuredToHospitalLife) {
        this.agentClmInsuredToHospitalLife = agentClmInsuredToHospitalLife;
    }

    public Double getAgentClmInsuredToDiseaseLife() {
        return agentClmInsuredToDiseaseLife;
    }

    public void setAgentClmInsuredToDiseaseLife(Double agentClmInsuredToDiseaseLife) {
        this.agentClmInsuredToDiseaseLife = agentClmInsuredToDiseaseLife;
    }

    public Double getAgentClmInsuredToHospitalAndDiseaseLife() {
        return agentClmInsuredToHospitalAndDiseaseLife;
    }

    public void setAgentClmInsuredToHospitalAndDiseaseLife(Double agentClmInsuredToHospitalAndDiseaseLife) {
        this.agentClmInsuredToHospitalAndDiseaseLife = agentClmInsuredToHospitalAndDiseaseLife;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public Double getRiskRatio() {
        return riskRatio;
    }

    public void setRiskRatio(Double riskRatio) {
        this.riskRatio = riskRatio;
    }

    public String getRiskQuantile() {
        return riskQuantile;
    }

    public void setRiskQuantile(String riskQuantile) {
        this.riskQuantile = riskQuantile;
    }

    public String getRiskFactor() {
        return riskFactor;
    }

    public void setRiskFactor(String riskFactor) {
        this.riskFactor = riskFactor;
    }
}
