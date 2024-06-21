package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;

public class UwPAAgentPo {

    private Integer id;

    private String agentCode;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate insertDate;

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

    public LocalDate getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(LocalDate insertDate) {
        this.insertDate = insertDate;
    }

    public void setAgentVolDeclineCiRatePa(Double agentVolDeclineCiRatePa) {
        this.agentVolDeclineCiRatePa = agentVolDeclineCiRatePa;
    }

    public void setAgentVolDeclineMedRatePa(Double agentVolDeclineMedRatePa) {
        this.agentVolDeclineMedRatePa = agentVolDeclineMedRatePa;
    }

    public void setAgentVolDeclineLifeRatePa(Double agentVolDeclineLifeRatePa) {
        this.agentVolDeclineLifeRatePa = agentVolDeclineLifeRatePa;
    }

    public void setAgentVolDeclinePaRatePa(Double agentVolDeclinePaRatePa) {
        this.agentVolDeclinePaRatePa = agentVolDeclinePaRatePa;
    }

    public void setAgentVolDeclineAllRatePa(Double agentVolDeclineAllRatePa) {
        this.agentVolDeclineAllRatePa = agentVolDeclineAllRatePa;
    }

    public void setAgentVolCancelCiRatePa(Double agentVolCancelCiRatePa) {
        this.agentVolCancelCiRatePa = agentVolCancelCiRatePa;
    }

    public void setAgentVolCancelMedRatePa(Double agentVolCancelMedRatePa) {
        this.agentVolCancelMedRatePa = agentVolCancelMedRatePa;
    }

    public void setAgentVolCancelLifeRatePa(Double agentVolCancelLifeRatePa) {
        this.agentVolCancelLifeRatePa = agentVolCancelLifeRatePa;
    }

    public void setAgentVolCancelPaRatePa(Double agentVolCancelPaRatePa) {
        this.agentVolCancelPaRatePa = agentVolCancelPaRatePa;
    }

    public void setAgentVolCancelAllRatePa(Double agentVolCancelAllRatePa) {
        this.agentVolCancelAllRatePa = agentVolCancelAllRatePa;
    }

    public void setAgentVol12mClaimMedRatePa(Double agentVol12mClaimMedRatePa) {
        this.agentVol12mClaimMedRatePa = agentVol12mClaimMedRatePa;
    }

    public void setAgentVolDecclaimCiRatePa(Double agentVolDecclaimCiRatePa) {
        this.agentVolDecclaimCiRatePa = agentVolDecclaimCiRatePa;
    }

    public void setAgentVolDecclaimMedRatePa(Double agentVolDecclaimMedRatePa) {
        this.agentVolDecclaimMedRatePa = agentVolDecclaimMedRatePa;
    }

    public void setAgentVolDecclaimLifeRatePa(Double agentVolDecclaimLifeRatePa) {
        this.agentVolDecclaimLifeRatePa = agentVolDecclaimLifeRatePa;
    }

    public void setAgentVolDecclaimPaRatePa(Double agentVolDecclaimPaRatePa) {
        this.agentVolDecclaimPaRatePa = agentVolDecclaimPaRatePa;
    }

    public void setAgentVolDecclaimNotAnnRatePa(Double agentVolDecclaimNotAnnRatePa) {
        this.agentVolDecclaimNotAnnRatePa = agentVolDecclaimNotAnnRatePa;
    }

    public void setAgentClmInsuredToHospitalPa(Double agentClmInsuredToHospitalPa) {
        this.agentClmInsuredToHospitalPa = agentClmInsuredToHospitalPa;
    }

    public void setAgentClmInsuredToDiseasePa(Double agentClmInsuredToDiseasePa) {
        this.agentClmInsuredToDiseasePa = agentClmInsuredToDiseasePa;
    }

    public void setAgentClmInsuredToHospitalAndDiseasePa(Double agentClmInsuredToHospitalAndDiseasePa) {
        this.agentClmInsuredToHospitalAndDiseasePa = agentClmInsuredToHospitalAndDiseasePa;
    }

    @ColumnName("agent_vol_decline_ci_rate_pa")
    public Double getAgentVolDeclineCiRatePa() {
        return agentVolDeclineCiRatePa;
    }

    @ColumnName("agent_vol_decline_med_rate_pa")
    public Double getAgentVolDeclineMedRatePa() {
        return agentVolDeclineMedRatePa;
    }

    @ColumnName("agent_vol_decline_life_rate_pa")
    public Double getAgentVolDeclineLifeRatePa() {
        return agentVolDeclineLifeRatePa;
    }

    @ColumnName("agent_vol_decline_pa_rate_pa")
    public Double getAgentVolDeclinePaRatePa() {
        return agentVolDeclinePaRatePa;
    }

    @ColumnName("agent_vol_decline_all_rate_pa")
    public Double getAgentVolDeclineAllRatePa() {
        return agentVolDeclineAllRatePa;
    }

    @ColumnName("agent_vol_cancel_ci_rate_pa")
    public Double getAgentVolCancelCiRatePa() {
        return agentVolCancelCiRatePa;
    }

    @ColumnName("agent_vol_cancel_med_rate_pa")
    public Double getAgentVolCancelMedRatePa() {
        return agentVolCancelMedRatePa;
    }

    @ColumnName("agent_vol_cancel_life_rate_pa")
    public Double getAgentVolCancelLifeRatePa() {
        return agentVolCancelLifeRatePa;
    }

    @ColumnName("agent_vol_cancel_pa_rate_pa")
    public Double getAgentVolCancelPaRatePa() {
        return agentVolCancelPaRatePa;
    }

    @ColumnName("agent_vol_cancel_all_rate_pa")
    public Double getAgentVolCancelAllRatePa() {
        return agentVolCancelAllRatePa;
    }

    @ColumnName("agent_vol_12m_claim_med_rate_pa")
    public Double getAgentVol12mClaimMedRatePa() {
        return agentVol12mClaimMedRatePa;
    }

    @ColumnName("agent_vol_decclaim_ci_rate_pa")
    public Double getAgentVolDecclaimCiRatePa() {
        return agentVolDecclaimCiRatePa;
    }

    @ColumnName("agent_vol_decclaim_med_rate_pa")
    public Double getAgentVolDecclaimMedRatePa() {
        return agentVolDecclaimMedRatePa;
    }

    @ColumnName("agent_vol_decclaim_life_rate_pa")
    public Double getAgentVolDecclaimLifeRatePa() {
        return agentVolDecclaimLifeRatePa;
    }

    @ColumnName("agent_vol_decclaim_pa_rate_pa")
    public Double getAgentVolDecclaimPaRatePa() {
        return agentVolDecclaimPaRatePa;
    }

    @ColumnName("agent_vol_decclaim_not_ann_rate_pa")
    public Double getAgentVolDecclaimNotAnnRatePa() {
        return agentVolDecclaimNotAnnRatePa;
    }

    @ColumnName("agent_clm_insured_to_hospital_pa")
    public Double getAgentClmInsuredToHospitalPa() {
        return agentClmInsuredToHospitalPa;
    }

    @ColumnName("agent_clm_insured_to_disease_pa")
    public Double getAgentClmInsuredToDiseasePa() {
        return agentClmInsuredToDiseasePa;
    }

    @ColumnName("agent_clm_insured_to_hospital_and_disease_pa")
    public Double getAgentClmInsuredToHospitalAndDiseasePa() {
        return agentClmInsuredToHospitalAndDiseasePa;
    }

}
