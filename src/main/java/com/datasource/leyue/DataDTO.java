package com.datasource.leyue;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class DataDTO {
    @JsonProperty("credentialNum")
    private String credentialNum;

    @JsonProperty("credentialType")
    private String credentialType;

    @JsonProperty("dischDate")
    private String dischDate;

    @JsonProperty("hName")
    private String hName;

    @JsonProperty("hid")
    private String hid;

    @JsonProperty("hospitalizedNum")
    private String hospitalizedNum;

    @JsonProperty("medicalNum")
    private String medicalNum;

    @JsonProperty("medicalType")
    private String medicalType;

    @JsonProperty("name")
    private String name;

    @JsonProperty("sumMoney")
    private Double sumMoney;

    @JsonProperty("normInHosDiagnosisCode")
    private String normInHosDiagnosisCode;

    @JsonProperty("normInHosDiagnosisName")
    private String normInHosDiagnosisName;

    @JsonProperty("treatDate")
    private String treatDate;

    @JsonProperty("diagnosisList")
    private List<DiagnosisListDTO> diagnosisList;

    @JsonProperty("icdScore")
    private String icdScore;


    public String getIcdScore() {
        return icdScore;
    }

    public void setIcdScore(String icdScore) {
        this.icdScore = icdScore;
    }

    public String gethName() {
        return hName;
    }

    public void sethName(String hName) {
        this.hName = hName;
    }

    public Double getSumMoney() {
        return sumMoney;
    }

    public void setSumMoney(Double sumMoney) {
        this.sumMoney = sumMoney;
    }

    public String getCredentialNum() {
        return credentialNum;
    }

    public void setCredentialNum(String credentialNum) {
        this.credentialNum = credentialNum;
    }

    public String getCredentialType() {
        return credentialType;
    }

    public void setCredentialType(String credentialType) {
        this.credentialType = credentialType;
    }

    public String getDischDate() {
        return dischDate;
    }

    public void setDischDate(String dischDate) {
        this.dischDate = dischDate;
    }

    public String getHName() {
        return hName;
    }

    public void setHName(String hName) {
        this.hName = hName;
    }

    public String getHid() {
        return hid;
    }

    public void setHid(String hid) {
        this.hid = hid;
    }

    public String getHospitalizedNum() {
        return hospitalizedNum;
    }

    public void setHospitalizedNum(String hospitalizedNum) {
        this.hospitalizedNum = hospitalizedNum;
    }

    public String getMedicalNum() {
        return medicalNum;
    }

    public void setMedicalNum(String medicalNum) {
        this.medicalNum = medicalNum;
    }

    public String getMedicalType() {
        return medicalType;
    }

    public void setMedicalType(String medicalType) {
        this.medicalType = medicalType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNormInHosDiagnosisCode() {
        return normInHosDiagnosisCode;
    }

    public void setNormInHosDiagnosisCode(String normInHosDiagnosisCode) {
        this.normInHosDiagnosisCode = normInHosDiagnosisCode;
    }

    public String getNormInHosDiagnosisName() {
        return normInHosDiagnosisName;
    }

    public void setNormInHosDiagnosisName(String normInHosDiagnosisName) {
        this.normInHosDiagnosisName = normInHosDiagnosisName;
    }

    public String getTreatDate() {
        return treatDate;
    }

    public void setTreatDate(String treatDate) {
        this.treatDate = treatDate;
    }

    public List<DiagnosisListDTO> getDiagnosisList() {
        return diagnosisList;
    }

    public void setDiagnosisList(List<DiagnosisListDTO> diagnosisList) {
        this.diagnosisList = diagnosisList;
    }

    public static class DiagnosisListDTO {
        @JsonProperty("diseaseCode")
        private String diseaseCode;
        @JsonProperty("diseaseName")
        private String diseaseName;

        public String getDiseaseCode() {
            return diseaseCode;
        }

        public void setDiseaseCode(String diseaseCode) {
            this.diseaseCode = diseaseCode;
        }

        public String getDiseaseName() {
            return diseaseName;
        }

        public void setDiseaseName(String diseaseName) {
            this.diseaseName = diseaseName;
        }
    }
}
