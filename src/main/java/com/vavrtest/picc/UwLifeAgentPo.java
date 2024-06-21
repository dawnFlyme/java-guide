package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import lombok.Getter;

import java.time.LocalDate;

public class UwLifeAgentPo {

    private Integer id;

    private String agentCode;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate insertDate;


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


    @ColumnName("agent_vol_decline_ci_rate_life")
    public Double getAgentVolDeclineCiRateLife() {
        return agentVolDeclineCiRateLife;
    }

    @ColumnName("agent_vol_decline_med_rate_life")
    public Double getAgentVolDeclineMedRateLife() {
        return agentVolDeclineMedRateLife;
    }

    @ColumnName("agent_vol_decline_life_rate_life")
    public Double getAgentVolDeclineLifeRateLife() {
        return agentVolDeclineLifeRateLife;
    }

    @ColumnName("agent_vol_decline_rate_life")
    public Double getAgentVolDeclineRateLife() {
        return agentVolDeclineRateLife;
    }

    @ColumnName("agent_vol_cancel_ci_rate_life")
    public Double getAgentVolCancelCiRateLife() {
        return agentVolCancelCiRateLife;
    }

    @ColumnName("agent_vol_12m_claim_med_rate_life")
    public Double getAgentVol12mClaimMedRateLife() {
        return agentVol12mClaimMedRateLife;
    }

    @ColumnName("agent_vol_12m_claim_life_rate_life")
    public Double getAgentVol12mClaimLifeRateLife() {
        return agentVol12mClaimLifeRateLife;
    }

    @ColumnName("agent_vol_12m_claim_not_ann_rate_life")
    public Double getAgentVol12mClaimNotAnnRateLife() {
        return agentVol12mClaimNotAnnRateLife;
    }

    @ColumnName("agent_vol_24m_claim_ci_rate_life")
    public Double getAgentVol24mClaimCiRateLife() {
        return agentVol24mClaimCiRateLife;
    }

    @ColumnName("agent_vol_24m_claim_med_rate_life")
    public Double getAgentVol24mClaimMedRateLife() {
        return agentVol24mClaimMedRateLife;
    }

    @ColumnName("agent_vol_24m_claim_life_rate_life")
    public Double getAgentVol24mClaimLifeRateLife() {
        return agentVol24mClaimLifeRateLife;
    }

    @ColumnName("agent_vol_24m_claim_not_ann_rate_life")
    public Double getAgentVol24mClaimNotAnnRateLife() {
        return agentVol24mClaimNotAnnRateLife;
    }

    @ColumnName("agent_vol_36m_claim_med_rate_life")
    public Double getAgentVol36mClaimMedRateLife() {
        return agentVol36mClaimMedRateLife;
    }

    @ColumnName("agent_vol_decclaim_med_rate_life")
    public Double getAgentVolDecclaimMedRateLife() {
        return agentVolDecclaimMedRateLife;
    }

    @ColumnName("agent_vol_decclaim_life_rate_life")
    public Double getAgentVolDecclaimLifeRateLife() {
        return agentVolDecclaimLifeRateLife;
    }

    @ColumnName("agent_vol_decclaim_not_ann_rate_life")
    public Double getAgentVolDecclaimNotAnnRateLife() {
        return agentVolDecclaimNotAnnRateLife;
    }

    @ColumnName("agent_insured_add_ci_pol_rate_life")
    public Double getAgentInsuredAddCiPolRateLife() {
        return agentInsuredAddCiPolRateLife;
    }

    @ColumnName("agent_insured_add_med_pol_rate_life")
    public Double getAgentInsuredAddMedPolRateLife() {
        return agentInsuredAddMedPolRateLife;
    }

    @ColumnName("agent_insured_add_liife_pol_rate_life")
    public Double getAgentInsuredAddLiifePolRateLife() {
        return agentInsuredAddLiifePolRateLife;
    }

    @ColumnName("agent_insured_add_pol_rate_life")
    public Double getAgentInsuredAddPolRateLife() {
        return agentInsuredAddPolRateLife;
    }

    @ColumnName("agent_clm_insured_to_hospital_life")
    public Double getAgentClmInsuredToHospitalLife() {
        return agentClmInsuredToHospitalLife;
    }

    @ColumnName("agent_clm_insured_to_disease_life")
    public Double getAgentClmInsuredToDiseaseLife() {
        return agentClmInsuredToDiseaseLife;
    }

    @ColumnName("agent_clm_insured_to_hospital_and_disease_life")
    public Double getAgentClmInsuredToHospitalAndDiseaseLife() {
        return agentClmInsuredToHospitalAndDiseaseLife;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public void setInsertDate(LocalDate insertDate) {
        this.insertDate = insertDate;
    }

    public void setAgentVolDeclineCiRateLife(Double agentVolDeclineCiRateLife) {
        this.agentVolDeclineCiRateLife = agentVolDeclineCiRateLife;
    }

    public void setAgentVolDeclineMedRateLife(Double agentVolDeclineMedRateLife) {
        this.agentVolDeclineMedRateLife = agentVolDeclineMedRateLife;
    }

    public void setAgentVolDeclineLifeRateLife(Double agentVolDeclineLifeRateLife) {
        this.agentVolDeclineLifeRateLife = agentVolDeclineLifeRateLife;
    }

    public void setAgentVolDeclineRateLife(Double agentVolDeclineRateLife) {
        this.agentVolDeclineRateLife = agentVolDeclineRateLife;
    }

    public void setAgentVolCancelCiRateLife(Double agentVolCancelCiRateLife) {
        this.agentVolCancelCiRateLife = agentVolCancelCiRateLife;
    }

    public void setAgentVol12mClaimMedRateLife(Double agentVol12mClaimMedRateLife) {
        this.agentVol12mClaimMedRateLife = agentVol12mClaimMedRateLife;
    }

    public void setAgentVol12mClaimLifeRateLife(Double agentVol12mClaimLifeRateLife) {
        this.agentVol12mClaimLifeRateLife = agentVol12mClaimLifeRateLife;
    }

    public void setAgentVol12mClaimNotAnnRateLife(Double agentVol12mClaimNotAnnRateLife) {
        this.agentVol12mClaimNotAnnRateLife = agentVol12mClaimNotAnnRateLife;
    }

    public void setAgentVol24mClaimCiRateLife(Double agentVol24mClaimCiRateLife) {
        this.agentVol24mClaimCiRateLife = agentVol24mClaimCiRateLife;
    }

    public void setAgentVol24mClaimMedRateLife(Double agentVol24mClaimMedRateLife) {
        this.agentVol24mClaimMedRateLife = agentVol24mClaimMedRateLife;
    }

    public void setAgentVol24mClaimLifeRateLife(Double agentVol24mClaimLifeRateLife) {
        this.agentVol24mClaimLifeRateLife = agentVol24mClaimLifeRateLife;
    }

    public void setAgentVol24mClaimNotAnnRateLife(Double agentVol24mClaimNotAnnRateLife) {
        this.agentVol24mClaimNotAnnRateLife = agentVol24mClaimNotAnnRateLife;
    }

    public void setAgentVol36mClaimMedRateLife(Double agentVol36mClaimMedRateLife) {
        this.agentVol36mClaimMedRateLife = agentVol36mClaimMedRateLife;
    }

    public void setAgentVolDecclaimMedRateLife(Double agentVolDecclaimMedRateLife) {
        this.agentVolDecclaimMedRateLife = agentVolDecclaimMedRateLife;
    }

    public void setAgentVolDecclaimLifeRateLife(Double agentVolDecclaimLifeRateLife) {
        this.agentVolDecclaimLifeRateLife = agentVolDecclaimLifeRateLife;
    }

    public void setAgentVolDecclaimNotAnnRateLife(Double agentVolDecclaimNotAnnRateLife) {
        this.agentVolDecclaimNotAnnRateLife = agentVolDecclaimNotAnnRateLife;
    }

    public void setAgentInsuredAddCiPolRateLife(Double agentInsuredAddCiPolRateLife) {
        this.agentInsuredAddCiPolRateLife = agentInsuredAddCiPolRateLife;
    }

    public void setAgentInsuredAddMedPolRateLife(Double agentInsuredAddMedPolRateLife) {
        this.agentInsuredAddMedPolRateLife = agentInsuredAddMedPolRateLife;
    }

    public void setAgentInsuredAddLiifePolRateLife(Double agentInsuredAddLiifePolRateLife) {
        this.agentInsuredAddLiifePolRateLife = agentInsuredAddLiifePolRateLife;
    }

    public void setAgentInsuredAddPolRateLife(Double agentInsuredAddPolRateLife) {
        this.agentInsuredAddPolRateLife = agentInsuredAddPolRateLife;
    }

    public void setAgentClmInsuredToHospitalLife(Double agentClmInsuredToHospitalLife) {
        this.agentClmInsuredToHospitalLife = agentClmInsuredToHospitalLife;
    }

    public void setAgentClmInsuredToDiseaseLife(Double agentClmInsuredToDiseaseLife) {
        this.agentClmInsuredToDiseaseLife = agentClmInsuredToDiseaseLife;
    }

    public void setAgentClmInsuredToHospitalAndDiseaseLife(Double agentClmInsuredToHospitalAndDiseaseLife) {
        this.agentClmInsuredToHospitalAndDiseaseLife = agentClmInsuredToHospitalAndDiseaseLife;
    }
}
