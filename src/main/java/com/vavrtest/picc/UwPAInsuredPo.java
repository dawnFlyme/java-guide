package com.vavrtest.picc;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;

public class UwPAInsuredPo {
    private Integer id;

    private String insuredCertNo;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate insertDate;

    private Integer insuredVolDeclineAllPa;
    private Integer insuredVolUnstdAllPa;
    private Integer insuredVolClaimNotAnnPa;
    private Integer insuredVolDecclaimNotAnnPa;
    private Integer insuredVolUnnormNotAnnPa;
    private Integer insuredMedexamDeclineCntPa;
    private Integer insuredMedexamUnstdCntPa;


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

    public void setInsuredVolDeclineAllPa(Integer insuredVolDeclineAllPa) {
        this.insuredVolDeclineAllPa = insuredVolDeclineAllPa;
    }

    public void setInsuredVolUnstdAllPa(Integer insuredVolUnstdAllPa) {
        this.insuredVolUnstdAllPa = insuredVolUnstdAllPa;
    }

    public void setInsuredVolClaimNotAnnPa(Integer insuredVolClaimNotAnnPa) {
        this.insuredVolClaimNotAnnPa = insuredVolClaimNotAnnPa;
    }

    public void setInsuredVolDecclaimNotAnnPa(Integer insuredVolDecclaimNotAnnPa) {
        this.insuredVolDecclaimNotAnnPa = insuredVolDecclaimNotAnnPa;
    }

    public void setInsuredVolUnnormNotAnnPa(Integer insuredVolUnnormNotAnnPa) {
        this.insuredVolUnnormNotAnnPa = insuredVolUnnormNotAnnPa;
    }

    public void setInsuredMedexamDeclineCntPa(Integer insuredMedexamDeclineCntPa) {
        this.insuredMedexamDeclineCntPa = insuredMedexamDeclineCntPa;
    }

    public void setInsuredMedexamUnstdCntPa(Integer insuredMedexamUnstdCntPa) {
        this.insuredMedexamUnstdCntPa = insuredMedexamUnstdCntPa;
    }

    @ColumnName("insured_vol_decline_all_pa")
    public Integer getInsuredVolDeclineAllPa() {
        return insuredVolDeclineAllPa;
    }

    @ColumnName("insured_vol_unstd_all_pa")
    public Integer getInsuredVolUnstdAllPa() {
        return insuredVolUnstdAllPa;
    }

    @ColumnName("insured_vol_claim_not_ann_pa")
    public Integer getInsuredVolClaimNotAnnPa() {
        return insuredVolClaimNotAnnPa;
    }

    @ColumnName("insured_vol_decclaim_not_ann_pa")
    public Integer getInsuredVolDecclaimNotAnnPa() {
        return insuredVolDecclaimNotAnnPa;
    }

    @ColumnName("insured_vol_unnorm_not_ann_pa")
    public Integer getInsuredVolUnnormNotAnnPa() {
        return insuredVolUnnormNotAnnPa;
    }

    @ColumnName("insured_medexam_decline_cnt_pa")
    public Integer getInsuredMedexamDeclineCntPa() {
        return insuredMedexamDeclineCntPa;
    }

    @ColumnName("insured_medexam_unstd_cnt_pa")
    public Integer getInsuredMedexamUnstdCntPa() {
        return insuredMedexamUnstdCntPa;
    }
}
