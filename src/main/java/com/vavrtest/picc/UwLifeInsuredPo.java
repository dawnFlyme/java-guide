package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;

public class UwLifeInsuredPo {
    private Integer id;
   
    private String insuredCertNo;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate insertDate;

    private Integer insuredVolDeclineAllLife;
    private Integer insuredVolSurrenderAnnLife;
    private Integer insuredVolClaimNotAnnLife;
    private Integer insuredVolDecclaimNotAnnLife;
    private Integer insuredAsHolderVolClmAllLife;
    private Integer insuredAsHolderVolDecclmAllLife;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getInsuredCertNo() {
        return insuredCertNo;
    }

    public void setInsuredCertNo(String insuredCertNo) {
        this.insuredCertNo = insuredCertNo;
    }

    public LocalDate getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(LocalDate insertDate) {
        this.insertDate = insertDate;
    }

    @ColumnName("insured_vol_decline_all_life")
    public Integer getInsuredVolDeclineAllLife() {
        return insuredVolDeclineAllLife;
    }

    @ColumnName("insured_vol_surrender_ann_life")
    public Integer getInsuredVolSurrenderAnnLife() {
        return insuredVolSurrenderAnnLife;
    }

    @ColumnName("insured_vol_claim_not_ann_life")
    public Integer getInsuredVolClaimNotAnnLife() {
        return insuredVolClaimNotAnnLife;
    }

    @ColumnName("insured_vol_decclaim_not_ann_life")
    public Integer getInsuredVolDecclaimNotAnnLife() {
        return insuredVolDecclaimNotAnnLife;
    }

    @ColumnName("insured_as_holder_vol_clm_all_life")
    public Integer getInsuredAsHolderVolClmAllLife() {
        return insuredAsHolderVolClmAllLife;
    }

    @ColumnName("insured_as_holder_vol_decclm_all_life")
    public Integer getInsuredAsHolderVolDecclmAllLife() {
        return insuredAsHolderVolDecclmAllLife;
    }

    public void setInsuredVolDeclineAllLife(Integer insuredVolDeclineAllLife) {
        this.insuredVolDeclineAllLife = insuredVolDeclineAllLife;
    }

    public void setInsuredVolSurrenderAnnLife(Integer insuredVolSurrenderAnnLife) {
        this.insuredVolSurrenderAnnLife = insuredVolSurrenderAnnLife;
    }

    public void setInsuredVolClaimNotAnnLife(Integer insuredVolClaimNotAnnLife) {
        this.insuredVolClaimNotAnnLife = insuredVolClaimNotAnnLife;
    }

    public void setInsuredVolDecclaimNotAnnLife(Integer insuredVolDecclaimNotAnnLife) {
        this.insuredVolDecclaimNotAnnLife = insuredVolDecclaimNotAnnLife;
    }

    public void setInsuredAsHolderVolClmAllLife(Integer insuredAsHolderVolClmAllLife) {
        this.insuredAsHolderVolClmAllLife = insuredAsHolderVolClmAllLife;
    }

    public void setInsuredAsHolderVolDecclmAllLife(Integer insuredAsHolderVolDecclmAllLife) {
        this.insuredAsHolderVolDecclmAllLife = insuredAsHolderVolDecclmAllLife;
    }
}
