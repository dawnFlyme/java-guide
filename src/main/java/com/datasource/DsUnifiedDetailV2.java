package com.datasource;

import java.util.Objects;

public class DsUnifiedDetailV2 {

    /**
     * 就诊日期
     */
    private String clinicDate;

    /**
     * 出院日期 住院才有
     */
    private String dischDate;

    /**
     * 医疗类型 门诊/住院
     */
    private String medicalType;

    /**
     * 诊断名称 多个用 / 隔开
     */
    private String diagnosticName;


    /**
     * 医院名称
     */
    private String hospitalName;


    private String department;


    /**
     * 花费
     */
    private Double cost;


    public String getDischDate() {
        return dischDate;
    }

    public void setDischDate(String dischDate) {
        this.dischDate = dischDate;
    }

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }


    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof DsUnifiedDetailV2)) return false;

        DsUnifiedDetailV2 that = (DsUnifiedDetailV2) o;
        return Objects.equals(clinicDate, that.clinicDate) && Objects.equals(dischDate, that.dischDate) && Objects.equals(medicalType, that.medicalType) && Objects.equals(diagnosticName, that.diagnosticName) && Objects.equals(hospitalName, that.hospitalName) && Objects.equals(department, that.department) && Objects.equals(cost, that.cost);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(clinicDate);
        result = 31 * result + Objects.hashCode(dischDate);
        result = 31 * result + Objects.hashCode(medicalType);
        result = 31 * result + Objects.hashCode(diagnosticName);
        result = 31 * result + Objects.hashCode(hospitalName);
        result = 31 * result + Objects.hashCode(department);
        result = 31 * result + Objects.hashCode(cost);
        return result;
    }
}
