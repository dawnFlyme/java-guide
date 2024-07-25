package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

public class UwModelPALogPo {
    private String insuredCertNo;

    private String agentCode;

    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime createDate;

    private String tOrgPa;
    private String fOrgPa;
    private Integer ifDiseasePa;
    private Integer ifMultUwPa;
    private Integer ifCiClaimHstPa;
    private Integer ifDisabilityHstPa;
    private Double riskScorePa;
    private Integer insuredVolDeclineAllPa;
    private Integer insuredVolUnstdAllPa;
    private Integer insuredVolClaimNotAnnPa;
    private Integer insuredVolDecclaimNotAnnPa;
    private Integer insuredVolUnnormNotAnnPa;
    private Integer insuredMedexamDeclineCntPa;
    private Integer insuredMedexamUnstdCntPa;
    private Integer insuredAsHolderVolClmAllPa;
    private Integer insuredAsHolderVolDecclmAllPa;
    private Integer insuredAsHolderVolUnnormClmAllPa;
    private Double agentVolDeclineCiRatePa;
    private Double agentVolDeclineMedRatePa;
    private Double agentVolDeclineLifeRatePa;
    private Double agentVolDeclinePaRatePa;
    private Double agentVolDeclineAllRatePa;
    private Double agentVolCancelCiRatePa;
    private Double agentVolCancelMedRatePa;
    private Double agentVolCancelLifeRatePa;
    private Double agentVolCancelPaRatePa;
    private Double agentVolCancelAllRatePa;
    private Double agentVol12mClaimMedRatePa;
    private Double agentVolDecclaimCiRatePa;
    private Double agentVolDecclaimMedRatePa;
    private Double agentVolDecclaimLifeRatePa;
    private Double agentVolDecclaimPaRatePa;
    private Double agentVolDecclaimNotAnnRatePa;
    private Double agentClmInsuredToHospitalPa;
    private Double agentClmInsuredToDiseasePa;
    private Double agentClmInsuredToHospitalAndDiseasePa;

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

    public String gettOrgPa() {
        return tOrgPa;
    }

    public void settOrgPa(String tOrgPa) {
        this.tOrgPa = tOrgPa;
    }

    public String getfOrgPa() {
        return fOrgPa;
    }

    public void setfOrgPa(String fOrgPa) {
        this.fOrgPa = fOrgPa;
    }

    public Integer getIfDiseasePa() {
        return ifDiseasePa;
    }

    public void setIfDiseasePa(Integer ifDiseasePa) {
        this.ifDiseasePa = ifDiseasePa;
    }

    public Integer getIfMultUwPa() {
        return ifMultUwPa;
    }

    public void setIfMultUwPa(Integer ifMultUwPa) {
        this.ifMultUwPa = ifMultUwPa;
    }

    public Integer getIfCiClaimHstPa() {
        return ifCiClaimHstPa;
    }

    public void setIfCiClaimHstPa(Integer ifCiClaimHstPa) {
        this.ifCiClaimHstPa = ifCiClaimHstPa;
    }

    public Integer getIfDisabilityHstPa() {
        return ifDisabilityHstPa;
    }

    public void setIfDisabilityHstPa(Integer ifDisabilityHstPa) {
        this.ifDisabilityHstPa = ifDisabilityHstPa;
    }

    public Double getRiskScorePa() {
        return riskScorePa;
    }

    public void setRiskScorePa(Double riskScorePa) {
        this.riskScorePa = riskScorePa;
    }

    public Integer getInsuredVolDeclineAllPa() {
        return insuredVolDeclineAllPa;
    }

    public void setInsuredVolDeclineAllPa(Integer insuredVolDeclineAllPa) {
        this.insuredVolDeclineAllPa = insuredVolDeclineAllPa;
    }

    public Integer getInsuredVolUnstdAllPa() {
        return insuredVolUnstdAllPa;
    }

    public void setInsuredVolUnstdAllPa(Integer insuredVolUnstdAllPa) {
        this.insuredVolUnstdAllPa = insuredVolUnstdAllPa;
    }

    public Integer getInsuredVolClaimNotAnnPa() {
        return insuredVolClaimNotAnnPa;
    }

    public void setInsuredVolClaimNotAnnPa(Integer insuredVolClaimNotAnnPa) {
        this.insuredVolClaimNotAnnPa = insuredVolClaimNotAnnPa;
    }

    public Integer getInsuredVolDecclaimNotAnnPa() {
        return insuredVolDecclaimNotAnnPa;
    }

    public void setInsuredVolDecclaimNotAnnPa(Integer insuredVolDecclaimNotAnnPa) {
        this.insuredVolDecclaimNotAnnPa = insuredVolDecclaimNotAnnPa;
    }

    public Integer getInsuredVolUnnormNotAnnPa() {
        return insuredVolUnnormNotAnnPa;
    }

    public void setInsuredVolUnnormNotAnnPa(Integer insuredVolUnnormNotAnnPa) {
        this.insuredVolUnnormNotAnnPa = insuredVolUnnormNotAnnPa;
    }

    public Integer getInsuredMedexamDeclineCntPa() {
        return insuredMedexamDeclineCntPa;
    }

    public void setInsuredMedexamDeclineCntPa(Integer insuredMedexamDeclineCntPa) {
        this.insuredMedexamDeclineCntPa = insuredMedexamDeclineCntPa;
    }

    public Integer getInsuredMedexamUnstdCntPa() {
        return insuredMedexamUnstdCntPa;
    }

    public void setInsuredMedexamUnstdCntPa(Integer insuredMedexamUnstdCntPa) {
        this.insuredMedexamUnstdCntPa = insuredMedexamUnstdCntPa;
    }

    public Double getAgentVolDeclineCiRatePa() {
        return agentVolDeclineCiRatePa;
    }

    public void setAgentVolDeclineCiRatePa(Double agentVolDeclineCiRatePa) {
        this.agentVolDeclineCiRatePa = agentVolDeclineCiRatePa;
    }

    public Double getAgentVolDeclineMedRatePa() {
        return agentVolDeclineMedRatePa;
    }

    public void setAgentVolDeclineMedRatePa(Double agentVolDeclineMedRatePa) {
        this.agentVolDeclineMedRatePa = agentVolDeclineMedRatePa;
    }

    public Double getAgentVolDeclineLifeRatePa() {
        return agentVolDeclineLifeRatePa;
    }

    public void setAgentVolDeclineLifeRatePa(Double agentVolDeclineLifeRatePa) {
        this.agentVolDeclineLifeRatePa = agentVolDeclineLifeRatePa;
    }

    public Double getAgentVolDeclinePaRatePa() {
        return agentVolDeclinePaRatePa;
    }

    public void setAgentVolDeclinePaRatePa(Double agentVolDeclinePaRatePa) {
        this.agentVolDeclinePaRatePa = agentVolDeclinePaRatePa;
    }

    public Double getAgentVolDeclineAllRatePa() {
        return agentVolDeclineAllRatePa;
    }

    public void setAgentVolDeclineAllRatePa(Double agentVolDeclineAllRatePa) {
        this.agentVolDeclineAllRatePa = agentVolDeclineAllRatePa;
    }

    public Double getAgentVolCancelCiRatePa() {
        return agentVolCancelCiRatePa;
    }

    public void setAgentVolCancelCiRatePa(Double agentVolCancelCiRatePa) {
        this.agentVolCancelCiRatePa = agentVolCancelCiRatePa;
    }

    public Double getAgentVolCancelMedRatePa() {
        return agentVolCancelMedRatePa;
    }

    public void setAgentVolCancelMedRatePa(Double agentVolCancelMedRatePa) {
        this.agentVolCancelMedRatePa = agentVolCancelMedRatePa;
    }

    public Double getAgentVolCancelLifeRatePa() {
        return agentVolCancelLifeRatePa;
    }

    public void setAgentVolCancelLifeRatePa(Double agentVolCancelLifeRatePa) {
        this.agentVolCancelLifeRatePa = agentVolCancelLifeRatePa;
    }

    public Double getAgentVolCancelPaRatePa() {
        return agentVolCancelPaRatePa;
    }

    public void setAgentVolCancelPaRatePa(Double agentVolCancelPaRatePa) {
        this.agentVolCancelPaRatePa = agentVolCancelPaRatePa;
    }

    public Double getAgentVolCancelAllRatePa() {
        return agentVolCancelAllRatePa;
    }

    public void setAgentVolCancelAllRatePa(Double agentVolCancelAllRatePa) {
        this.agentVolCancelAllRatePa = agentVolCancelAllRatePa;
    }

    public Double getAgentVol12mClaimMedRatePa() {
        return agentVol12mClaimMedRatePa;
    }

    public void setAgentVol12mClaimMedRatePa(Double agentVol12mClaimMedRatePa) {
        this.agentVol12mClaimMedRatePa = agentVol12mClaimMedRatePa;
    }

    public Double getAgentVolDecclaimCiRatePa() {
        return agentVolDecclaimCiRatePa;
    }

    public void setAgentVolDecclaimCiRatePa(Double agentVolDecclaimCiRatePa) {
        this.agentVolDecclaimCiRatePa = agentVolDecclaimCiRatePa;
    }

    public Double getAgentVolDecclaimMedRatePa() {
        return agentVolDecclaimMedRatePa;
    }

    public void setAgentVolDecclaimMedRatePa(Double agentVolDecclaimMedRatePa) {
        this.agentVolDecclaimMedRatePa = agentVolDecclaimMedRatePa;
    }

    public Double getAgentVolDecclaimLifeRatePa() {
        return agentVolDecclaimLifeRatePa;
    }

    public void setAgentVolDecclaimLifeRatePa(Double agentVolDecclaimLifeRatePa) {
        this.agentVolDecclaimLifeRatePa = agentVolDecclaimLifeRatePa;
    }

    public Double getAgentVolDecclaimPaRatePa() {
        return agentVolDecclaimPaRatePa;
    }

    public void setAgentVolDecclaimPaRatePa(Double agentVolDecclaimPaRatePa) {
        this.agentVolDecclaimPaRatePa = agentVolDecclaimPaRatePa;
    }

    public Double getAgentVolDecclaimNotAnnRatePa() {
        return agentVolDecclaimNotAnnRatePa;
    }

    public void setAgentVolDecclaimNotAnnRatePa(Double agentVolDecclaimNotAnnRatePa) {
        this.agentVolDecclaimNotAnnRatePa = agentVolDecclaimNotAnnRatePa;
    }

    public Double getAgentClmInsuredToHospitalPa() {
        return agentClmInsuredToHospitalPa;
    }

    public void setAgentClmInsuredToHospitalPa(Double agentClmInsuredToHospitalPa) {
        this.agentClmInsuredToHospitalPa = agentClmInsuredToHospitalPa;
    }

    public Double getAgentClmInsuredToDiseasePa() {
        return agentClmInsuredToDiseasePa;
    }

    public void setAgentClmInsuredToDiseasePa(Double agentClmInsuredToDiseasePa) {
        this.agentClmInsuredToDiseasePa = agentClmInsuredToDiseasePa;
    }

    public Double getAgentClmInsuredToHospitalAndDiseasePa() {
        return agentClmInsuredToHospitalAndDiseasePa;
    }

    public void setAgentClmInsuredToHospitalAndDiseasePa(Double agentClmInsuredToHospitalAndDiseasePa) {
        this.agentClmInsuredToHospitalAndDiseasePa = agentClmInsuredToHospitalAndDiseasePa;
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

    public Integer getInsuredAsHolderVolClmAllPa() {
        return insuredAsHolderVolClmAllPa;
    }

    public void setInsuredAsHolderVolClmAllPa(Integer insuredAsHolderVolClmAllPa) {
        this.insuredAsHolderVolClmAllPa = insuredAsHolderVolClmAllPa;
    }

    public Integer getInsuredAsHolderVolDecclmAllPa() {
        return insuredAsHolderVolDecclmAllPa;
    }

    public void setInsuredAsHolderVolDecclmAllPa(Integer insuredAsHolderVolDecclmAllPa) {
        this.insuredAsHolderVolDecclmAllPa = insuredAsHolderVolDecclmAllPa;
    }

    public Integer getInsuredAsHolderVolUnnormClmAllPa() {
        return insuredAsHolderVolUnnormClmAllPa;
    }

    public void setInsuredAsHolderVolUnnormClmAllPa(Integer insuredAsHolderVolUnnormClmAllPa) {
        this.insuredAsHolderVolUnnormClmAllPa = insuredAsHolderVolUnnormClmAllPa;
    }
}
