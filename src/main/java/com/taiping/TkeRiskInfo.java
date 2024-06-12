package com.taiping;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.google.common.base.Objects;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeRiskInfo {

    /**
     * 就诊日期
     */
    private String clinicDate;

    /**
     * 出院日期
     */
    private String dischDate;

    /**
     * 医疗类型 门诊/住院
     */
    private String medicalType;

    /**
     * 诊断名称
     */
    private String diagnosticName;

    /**
     * 诊断编码
     */
    private String diagnosticCode;

    /**
     * 医院名称
     */
    private String hospitalName;

    /**
     * 花费
     */
    private Double cost;


    public String getClinicDate() {
        return clinicDate;
    }

    public void setClinicDate(String clinicDate) {
        this.clinicDate = clinicDate;
    }

    public String getMedicalType() {
        return medicalType;
    }

    public void setMedicalType(String medicalType) {
        this.medicalType = medicalType;
    }

    public String getDiagnosticName() {
        return diagnosticName;
    }

    public void setDiagnosticName(String diagnosticName) {
        this.diagnosticName = diagnosticName;
    }

    public String getDiagnosticCode() {
        return diagnosticCode;
    }

    public void setDiagnosticCode(String diagnosticCode) {
        this.diagnosticCode = diagnosticCode;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getDischDate() {
        return dischDate;
    }

    public void setDischDate(String dischDate) {
        this.dischDate = dischDate;
    }

    @Override
    public String toString() {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TkeRiskInfo that = (TkeRiskInfo) o;
        return Objects.equal(clinicDate, that.clinicDate) && Objects.equal(dischDate, that.dischDate) && Objects.equal(medicalType, that.medicalType) && Objects.equal(diagnosticName, that.diagnosticName) && Objects.equal(diagnosticCode, that.diagnosticCode) && Objects.equal(hospitalName, that.hospitalName) && Objects.equal(cost, that.cost);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(clinicDate, dischDate, medicalType, diagnosticName, diagnosticCode, hospitalName, cost);
    }
}
