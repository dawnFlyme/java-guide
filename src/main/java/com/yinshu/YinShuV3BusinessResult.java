package com.yinshu;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.util.JacksonUtil;

import java.util.List;

public class YinShuV3BusinessResult {

    @JsonProperty("treatment_time_range")
    private String treatmentTimeRange;
    @JsonProperty("visit_type")
    private String visitType;
    @JsonProperty("treatment_time")
    private String treatmentTime;
    @JsonProperty("discharge_date")
    private String dischargeDate;
    @JsonProperty("exitems_result")
    private List<ExitemsResultDTO> exitemsResult;
    @JsonProperty("diagnosis_result")
    private List<DiagnosisResultDTO> diagnosisResult;
    @JsonProperty("total_fee")
    private String totalFee;
    @JsonProperty("department")
    private String department;
    @JsonProperty("hospital_name")
    private String hospitalName;
    @JsonProperty("pp_fee")
    private String ppFee;

    public String getTreatmentTimeRange() {
        return treatmentTimeRange;
    }

    public void setTreatmentTimeRange(String treatmentTimeRange) {
        this.treatmentTimeRange = treatmentTimeRange;
    }

    public String getVisitType() {
        return visitType;
    }

    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }

    public String getTreatmentTime() {
        return treatmentTime;
    }

    public void setTreatmentTime(String treatmentTime) {
        this.treatmentTime = treatmentTime;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public List<ExitemsResultDTO> getExitemsResult() {
        return exitemsResult;
    }

    public void setExitemsResult(List<ExitemsResultDTO> exitemsResult) {
        this.exitemsResult = exitemsResult;
    }

    public List<DiagnosisResultDTO> getDiagnosisResult() {
        return diagnosisResult;
    }

    public void setDiagnosisResult(List<DiagnosisResultDTO> diagnosisResult) {
        this.diagnosisResult = diagnosisResult;
    }

    public String getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(String totalFee) {
        this.totalFee = totalFee;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getPpFee() {
        return ppFee;
    }

    public void setPpFee(String ppFee) {
        this.ppFee = ppFee;
    }

    public static class ExitemsResultDTO {
        @JsonProperty("document_type")
        private String documentType;
        @JsonProperty("detail_fee")
        private String detailFee;
        @JsonProperty("fee_type")
        private String feeType;

        public String getDocumentType() {
            return documentType;
        }

        public void setDocumentType(String documentType) {
            this.documentType = documentType;
        }

        public String getDetailFee() {
            return detailFee;
        }

        public void setDetailFee(String detailFee) {
            this.detailFee = detailFee;
        }

        public String getFeeType() {
            return feeType;
        }

        public void setFeeType(String feeType) {
            this.feeType = feeType;
        }
    }

    public static class DiagnosisResultDTO {
        @JsonProperty("useful_features")
        private List<String> usefulFeatures;
        @JsonProperty("risk_level")
        private String riskLevel;
        @JsonProperty("disease")
        private String disease;

        public List<String> getUsefulFeatures() {
            return usefulFeatures;
        }

        public void setUsefulFeatures(List<String> usefulFeatures) {
            this.usefulFeatures = usefulFeatures;
        }

        public String getRiskLevel() {
            return riskLevel;
        }

        public void setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
        }

        public String getDisease() {
            return disease;
        }

        public void setDisease(String disease) {
            this.disease = disease;
        }
    }


    public static void main(String[] args) {
        String json = "{\"model_result\":[{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"63.50\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-16\",\"department\":\"综合门诊\",\"hospital_name\":\"王淑梅\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"147.31\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-13\",\"department\":\"便民门诊(北院)\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"8.95\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-11-08\",\"department\":\"便民门诊(北院)\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"10.00\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-07\",\"department\":\"口腔内科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"2100.33\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-05-02\",\"department\":\"消化内科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"237.71\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-05-13\",\"department\":\"内分泌与代谢性疾病科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"1064.12\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-09-24\",\"department\":\"妇科宫颈病门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"24.53\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-19\",\"department\":\"综合门诊\",\"hospital_name\":\"王淑梅\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"24.53\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-17\",\"department\":\"综合门诊\",\"hospital_name\":\"王淑梅\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"16.95\",\"treatment_time_range\":\"0-3\",\"treatment_time\":\"2025-01-20\",\"department\":\"神经内科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"24.53\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-18\",\"department\":\"综合门诊\",\"hospital_name\":\"王淑梅\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"15.95\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-09-04\",\"department\":\"内分泌与代谢性疾病科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"1568.00\",\"treatment_time_range\":\"12-24\",\"treatment_time\":\"2023-07-02\",\"department\":\"骨外一科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"199.72\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-09-19\",\"department\":\"内分泌与代谢性疾病科专家门诊（北院）\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"17.00\",\"treatment_time_range\":\"12-24\",\"treatment_time\":\"2023-12-07\",\"department\":\"内分泌与代谢性疾病科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"内分泌、营养和代谢疾病\",\"useful_features\":[\"二甲双胍\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"352.21\",\"treatment_time_range\":\"12-24\",\"treatment_time\":\"2023-11-02\",\"department\":\"内分泌与代谢性疾病科门诊\",\"hospital_name\":\"大庆市人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"循环系统疾病\",\"useful_features\":[\"血栓心脉宁片\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"1433.90\",\"treatment_time_range\":\"6-12\",\"treatment_time\":\"2024-08-13\",\"department\":\"心内科(冠心病高血压)\",\"hospital_name\":\"哈尔滨医科大学附属第二医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"35.48\",\"treatment_time_range\":\"3-6\",\"treatment_time\":\"2024-12-16\",\"department\":\"急诊科\",\"hospital_name\":\"景洪市嘎洒卫生院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"\",\"useful_features\":[\"\"],\"risk_level\":\"低\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"252.95\",\"treatment_time_range\":\"12-24\",\"treatment_time\":\"2024-02-11\",\"department\":\"急诊科急诊门诊\",\"hospital_name\":\"西双版纳傣族自治州人民医院\"},{\"exitems_result\":[{\"fee_type\":\"\",\"detail_fee\":\"\",\"document_type\":\"\"}],\"diagnosis_result\":[{\"disease\":\"神经系统疾病|循环系统疾病\",\"useful_features\":[\"消栓通络颗粒\"],\"risk_level\":\"高\"}],\"discharge_date\":\"\",\"visit_type\":\"门诊\",\"pp_fee\":\"\",\"total_fee\":\"2280.36\",\"treatment_time_range\":\"0-3\",\"treatment_time\":\"2025-01-09\",\"department\":\"神经内科门诊\",\"hospital_name\":\"大庆市人民医院\"}],\"id\":\"1DD3401FEE1BD6847243E0DBB0FFB26F\",\"rule_result\":[{\"dept\":[{\"is_high_risk_dept\":\"否\",\"is_except_dept\":\"是\"}],\"visit_freq\":[{\"adverse_inhos\":\"否\",\"clinic\":[{\"tb_24mon_clinic\":0,\"tb_3mon_clinic\":2,\"tb_12_24mon_clinic\":4,\"tb_3_6mon_clinic\":8,\"tb_6_12mon_clinic\":6}],\"inhos\":[{\"tb_6_12mon_inhos\":0,\"tb_3_6mon_inhos\":0,\"tb_24mon_inhos\":0,\"tb_12_24mon_inhos\":0,\"tb_3mon_inhos\":0}]}],\"visit_fee\":[{\"clinic\":[{\"sum_clinic_fee\":9878,\"clinic_count\":20,\"max_clinic_fee\":2280,\"avg_clinic_fee\":493}],\"inhos\":[{\"max_inhos_fee\":0,\"sum_inhos_fee\":0,\"inhos_count\":0,\"avg_inhos_fee\":0}]}]}]}";


        YinShuV3BusinessResult yinShuV3BusinessResult = JacksonUtil.parseObject(json, YinShuV3BusinessResult.class);

        System.out.println(yinShuV3BusinessResult);
    }
}
