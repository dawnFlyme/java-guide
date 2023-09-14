package com.datasource;

public class DsUnifiedDetail {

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
     * 诊断编码 多个用 / 隔开
     */
    private String diagnosticCode;

    /**
     * icd 编码对应分数 多个用 / 隔开
     */
    private String diagnosticScore;

    /**
     * 医院名称
     */
    private String hospitalName;

    /**
     * 医院编码
     */
    private String hospitalCode;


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

    public String getDiagnosticCode() {
        return diagnosticCode;
    }

    public void setDiagnosticCode(String diagnosticCode) {
        this.diagnosticCode = diagnosticCode;
    }

    public String getDiagnosticScore() {
        return diagnosticScore;
    }

    public void setDiagnosticScore(String diagnosticScore) {
        this.diagnosticScore = diagnosticScore;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalCode() {
        return hospitalCode;
    }

    public void setHospitalCode(String hospitalCode) {
        this.hospitalCode = hospitalCode;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "DsUnifiedDetail{" +
                "clinicDate='" + clinicDate + '\'' +
                ", dischDate='" + dischDate + '\'' +
                ", medicalType='" + medicalType + '\'' +
                ", diagnosticName='" + diagnosticName + '\'' +
                ", diagnosticCode='" + diagnosticCode + '\'' +
                ", diagnosticScore='" + diagnosticScore + '\'' +
                ", hospitalName='" + hospitalName + '\'' +
                ", hospitalCode='" + hospitalCode + '\'' +
                ", cost=" + cost +
                '}';
    }
}
