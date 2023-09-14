package com.datasource.ylz;

import com.fasterxml.jackson.annotation.JsonProperty;

public class YiLianZhongScore {

    @JsonProperty("clinic_city")
    private String clinicCity;
    @JsonProperty("clinic_cost")
    private Double clinicCost;
    @JsonProperty("clinic_date")
    private Integer clinicDate;


    @JsonProperty("diagScore")
    private String diagScore;
    @JsonProperty("hospital")
    private String hospital;
    @JsonProperty("medical_type")
    private String medicalType;



    public String getClinicCity() {
        return clinicCity;
    }

    public void setClinicCity(String clinicCity) {
        this.clinicCity = clinicCity;
    }

    public Double getClinicCost() {
        return clinicCost;
    }

    public void setClinicCost(Double clinicCost) {
        this.clinicCost = clinicCost;
    }

    public Integer getClinicDate() {
        return clinicDate;
    }

    public void setClinicDate(Integer clinicDate) {
        this.clinicDate = clinicDate;
    }


    public String getDiagScore() {
        return diagScore;
    }

    public void setDiagScore(String diagScore) {
        this.diagScore = diagScore;
    }

    public String getHospital() {
        return hospital;
    }

    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    public String getMedicalType() {
        return medicalType;
    }

    public void setMedicalType(String medicalType) {
        this.medicalType = medicalType;
    }
}
