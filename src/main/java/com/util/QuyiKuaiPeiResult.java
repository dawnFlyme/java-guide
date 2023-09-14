package com.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuyiKuaiPeiResult {

    @JsonProperty("package")
    private PackageDTO packageX;

    public PackageDTO getPackageX() {
        return packageX;
    }

    public void setPackageX(PackageDTO packageX) {
        this.packageX = packageX;
    }

    public static class PackageDTO {
        @JsonProperty("additionInfo")
        private AdditionInfoDTO additionInfo;
        @JsonProperty("body")
        private List<BodyDTO> body;
        @JsonProperty("head")
        private HeadDTO head;

        public AdditionInfoDTO getAdditionInfo() {
            return additionInfo;
        }

        public void setAdditionInfo(AdditionInfoDTO additionInfo) {
            this.additionInfo = additionInfo;
        }

        public List<BodyDTO> getBody() {
            return body;
        }

        public void setBody(List<BodyDTO> body) {
            this.body = body;
        }

        public HeadDTO getHead() {
            return head;
        }

        public void setHead(HeadDTO head) {
            this.head = head;
        }

        public static class AdditionInfoDTO {
            @JsonProperty("errorCode")
            private String errorCode;
            @JsonProperty("errorMsg")
            private String errorMsg;

            public String getErrorCode() {
                return errorCode;
            }

            public void setErrorCode(String errorCode) {
                this.errorCode = errorCode;
            }

            public String getErrorMsg() {
                return errorMsg;
            }

            public void setErrorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
            }
        }

        public static class HeadDTO {
            @JsonProperty("sendTradeNum")
            private String sendTradeNum;
            @JsonProperty("receiverCode")
            private String receiverCode;

            public String getSendTradeNum() {
                return sendTradeNum;
            }

            public void setSendTradeNum(String sendTradeNum) {
                this.sendTradeNum = sendTradeNum;
            }

            public String getReceiverCode() {
                return receiverCode;
            }

            public void setReceiverCode(String receiverCode) {
                this.receiverCode = receiverCode;
            }
        }

        public static class BodyDTO {
            @JsonProperty("bedNo")
            private String bedNo;
            @JsonProperty("phoneNumber")
            private String phoneNumber;
            @JsonProperty("billType")
            private Integer billType;
            @JsonProperty("cusHosCode")
            private String cusHosCode;
            @JsonProperty("patientName")
            private String patientName;
            @JsonProperty("hospitalizationNo")
            private String hospitalizationNo;
            @JsonProperty("businessTransaction")
            private String businessTransaction;
            @JsonProperty("hospitalizationTimes")
            private Integer hospitalizationTimes;
            @JsonProperty("receiptNo")
            private String receiptNo;
            @JsonProperty("invoiceNo")
            private String invoiceNo;
            @JsonProperty("invoiceType")
            private String invoiceType;
            @JsonProperty("uniInvoiceType")
            private String uniInvoiceType;
            @JsonProperty("admissionTime")
            private Long admissionTime;
            @JsonProperty("insurType")
            private String insurType;
            @JsonProperty("insurePay")
            private Integer insurePay;
            @JsonProperty("accountPay")
            private Integer accountPay;
            @JsonProperty("selfPay")
            private Integer selfPay;
            @JsonProperty("insureSelfPay")
            private Integer insureSelfPay;
            @JsonProperty("classSelfPay")
            private Integer classSelfPay;
            @JsonProperty("costCategory")
            private String costCategory;
            @JsonProperty("uniCostCategory")
            private String uniCostCategory;
            @JsonProperty("totalPay")
            private Integer totalPay;
            @JsonProperty("dischargeTime")
            private Long dischargeTime;
            @JsonProperty("settleTime")
            private Long settleTime;
            @JsonProperty("department")
            private String department;
            @JsonProperty("uniDepartment")
            private String uniDepartment;
            @JsonProperty("personalPay")
            private Integer personalPay;
            @JsonProperty("seriousIllnessFund")
            private Integer seriousIllnessFund;
            @JsonProperty("civilServantSubsidy")
            private Integer civilServantSubsidy;
            @JsonProperty("birthFund")
            private Integer birthFund;
            @JsonProperty("patientId")
            private String patientId;
            @JsonProperty("idCardNo")
            private String idCardNo;
            @JsonProperty("age")
            private String age;
            @JsonProperty("gender")
            private String gender;
            @JsonProperty("detailInfo")
            private List<DetailInfoDTO> detailInfo;
            @JsonProperty("diagnosisInfo")
            private List<DiagnosisInfoDTO> diagnosisInfo;
            @JsonProperty("advanceBalance")
            private Integer advanceBalance;
            @JsonProperty("advanceAmount")
            private Integer advanceAmount;
            @JsonProperty("admissionDept")
            private String admissionDept;
            @JsonProperty("familyHistory")
            private String familyHistory;
            @JsonProperty("illnessHistory")
            private String illnessHistory;
            @JsonProperty("inHospitalDay")
            private String inHospitalDay;
            @JsonProperty("maritalHistory")
            private String maritalHistory;
            @JsonProperty("medicalRecordNo")
            private String medicalRecordNo;
            @JsonProperty("personalHistory")
            private String personalHistory;
            @JsonProperty("physicalExamination")
            private String physicalExamination;
            @JsonProperty("presentIllness")
            private String presentIllness;
            @JsonProperty("selfDescription")
            private String selfDescription;
            @JsonProperty("supplementaryExamination")
            private String supplementaryExamination;
            @JsonProperty("totalRecordInfo")
            private String totalRecordInfo;
            @JsonProperty("treatmentProposal")
            private String treatmentProposal;
            @JsonProperty("uniAdmissionDept")
            private String uniAdmissionDept;
            @JsonProperty("checkResult")
            private String checkResult;
            @JsonProperty("dischargeDept")
            private String dischargeDept;
            @JsonProperty("dischargeStatus")
            private String dischargeStatus;
            @JsonProperty("treatProcedure")
            private String treatProcedure;
            @JsonProperty("uniDischargeDept")
            private String uniDischargeDept;
            @JsonProperty("operationInfo")
            private List<OperationInfoDTO> operationInfo;
            @JsonProperty("outpatientNo")
            private String outpatientNo;
            @JsonProperty("specialDisease")
            private String specialDisease;
            @JsonProperty("visitNo")
            private String visitNo;
            @JsonProperty("address")
            private String address;
            @JsonProperty("allExamDate")
            private Integer allExamDate;
            @JsonProperty("allExamDoctor")
            private String allExamDoctor;
            @JsonProperty("company")
            private String company;
            @JsonProperty("examReportNo")
            private String examReportNo;
            @JsonProperty("physicalExamConclusion")
            private List<PhysicalExamConclusionDTO> physicalExamConclusion;
            @JsonProperty("physicalExamDept")
            private List<PhysicalExamDeptDTO> physicalExamDept;
            @JsonProperty("auditTime")
            private Long auditTime;
            @JsonProperty("checkDepartment")
            private String checkDepartment;
            @JsonProperty("checkDoctor")
            private String checkDoctor;
            @JsonProperty("clinicalDiagnosis")
            private String clinicalDiagnosis;
            @JsonProperty("description")
            private String description;
            @JsonProperty("examClass")
            private String examClass;
            @JsonProperty("examNo")
            private String examNo;
            @JsonProperty("examSubClass")
            private String examSubClass;
            @JsonProperty("examTime")
            private Integer examTime;
            @JsonProperty("imageState")
            private String imageState;
            @JsonProperty("impression")
            private String impression;
            @JsonProperty("pathologicDiagnosis")
            private String pathologicDiagnosis;
            @JsonProperty("recommendation")
            private String recommendation;
            @JsonProperty("reportSource")
            private String reportSource;
            @JsonProperty("reportTime")
            private Long reportTime;
            @JsonProperty("reporter")
            private String reporter;
            @JsonProperty("requestTime")
            private Long requestTime;
            @JsonProperty("resultStatus")
            private String resultStatus;
            @JsonProperty("ward")
            private String ward;
            @JsonProperty("acquisitionTime")
            private Long acquisitionTime;
            @JsonProperty("barcodeNo")
            private String barcodeNo;
            @JsonProperty("checkName")
            private String checkName;
            @JsonProperty("labTime")
            private Long labTime;
            @JsonProperty("note")
            private String note;
            @JsonProperty("receiptTime")
            private Long receiptTime;
            @JsonProperty("sampleInfo")
            private String sampleInfo;
            @JsonProperty("sampleNo")
            private String sampleNo;
            @JsonProperty("sampleType")
            private String sampleType;
            @JsonProperty("testItemInfo")
            private List<TestItemInfoDTO> testItemInfo;
            @JsonProperty("testNo")
            private String testNo;
            @JsonProperty("tester")
            private String tester;
            @JsonProperty("amountofBleeding")
            private String amountofBleeding;
            @JsonProperty("anaesthesiaEffect")
            private String anaesthesiaEffect;
            @JsonProperty("anesthesiaFeedback")
            private String anesthesiaFeedback;
            @JsonProperty("anesthesiaMode")
            private String anesthesiaMode;
            @JsonProperty("anesthesiologist")
            private String anesthesiologist;
            @JsonProperty("biopsy")
            private String biopsy;
            @JsonProperty("biopsyResult")
            private String biopsyResult;
            @JsonProperty("bloodTransfusion")
            private String bloodTransfusion;
            @JsonProperty("disposeTissue")
            private String disposeTissue;
            @JsonProperty("doctorSign")
            private String doctorSign;
            @JsonProperty("drainage")
            private String drainage;
            @JsonProperty("firstAssistant")
            private String firstAssistant;
            @JsonProperty("implant")
            private String implant;
            @JsonProperty("intraoperativeTransfusion")
            private String intraoperativeTransfusion;
            @JsonProperty("nation")
            private String nation;
            @JsonProperty("operationCode")
            private String operationCode;
            @JsonProperty("operationDate")
            private Long operationDate;
            @JsonProperty("operationEndTime")
            private Long operationEndTime;
            @JsonProperty("operationName")
            private String operationName;
            @JsonProperty("operationStartTime")
            private Long operationStartTime;
            @JsonProperty("operativeProcedures")
            private String operativeProcedures;
            @JsonProperty("patientDirection")
            private String patientDirection;
            @JsonProperty("patientFinalStatus")
            private String patientFinalStatus;
            @JsonProperty("postoperativeDiagnosis")
            private String postoperativeDiagnosis;
            @JsonProperty("preoperativeDiagnosis")
            private String preoperativeDiagnosis;
            @JsonProperty("secondAssistant")
            private String secondAssistant;
            @JsonProperty("signTime")
            private Long signTime;
            @JsonProperty("surgeons")
            private String surgeons;
            @JsonProperty("thirdAssistant")
            private String thirdAssistant;
            @JsonProperty("visibleSurgicalSpecimen")
            private String visibleSurgicalSpecimen;
            @JsonProperty("woundGrade")
            private String woundGrade;
            @JsonProperty("medicalDistrict")
            private String medicalDistrict;
            @JsonProperty("temperatureRecordInfo")
            private List<TemperatureRecordInfoDTO> temperatureRecordInfo;
            @JsonProperty("uniCostCategoryCode")
            private String uniCostCategoryCode;

            public String getBedNo() {
                return bedNo;
            }

            public void setBedNo(String bedNo) {
                this.bedNo = bedNo;
            }

            public String getPhoneNumber() {
                return phoneNumber;
            }

            public void setPhoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
            }

            public Integer getBillType() {
                return billType;
            }

            public void setBillType(Integer billType) {
                this.billType = billType;
            }

            public String getCusHosCode() {
                return cusHosCode;
            }

            public void setCusHosCode(String cusHosCode) {
                this.cusHosCode = cusHosCode;
            }

            public String getPatientName() {
                return patientName;
            }

            public void setPatientName(String patientName) {
                this.patientName = patientName;
            }

            public String getHospitalizationNo() {
                return hospitalizationNo;
            }

            public void setHospitalizationNo(String hospitalizationNo) {
                this.hospitalizationNo = hospitalizationNo;
            }

            public String getBusinessTransaction() {
                return businessTransaction;
            }

            public void setBusinessTransaction(String businessTransaction) {
                this.businessTransaction = businessTransaction;
            }

            public Integer getHospitalizationTimes() {
                return hospitalizationTimes;
            }

            public void setHospitalizationTimes(Integer hospitalizationTimes) {
                this.hospitalizationTimes = hospitalizationTimes;
            }

            public String getReceiptNo() {
                return receiptNo;
            }

            public void setReceiptNo(String receiptNo) {
                this.receiptNo = receiptNo;
            }

            public String getInvoiceNo() {
                return invoiceNo;
            }

            public void setInvoiceNo(String invoiceNo) {
                this.invoiceNo = invoiceNo;
            }

            public String getInvoiceType() {
                return invoiceType;
            }

            public void setInvoiceType(String invoiceType) {
                this.invoiceType = invoiceType;
            }

            public String getUniInvoiceType() {
                return uniInvoiceType;
            }

            public void setUniInvoiceType(String uniInvoiceType) {
                this.uniInvoiceType = uniInvoiceType;
            }

            public Long getAdmissionTime() {
                return admissionTime;
            }

            public void setAdmissionTime(Long admissionTime) {
                this.admissionTime = admissionTime;
            }

            public String getInsurType() {
                return insurType;
            }

            public void setInsurType(String insurType) {
                this.insurType = insurType;
            }

            public Integer getInsurePay() {
                return insurePay;
            }

            public void setInsurePay(Integer insurePay) {
                this.insurePay = insurePay;
            }

            public Integer getAccountPay() {
                return accountPay;
            }

            public void setAccountPay(Integer accountPay) {
                this.accountPay = accountPay;
            }

            public Integer getSelfPay() {
                return selfPay;
            }

            public void setSelfPay(Integer selfPay) {
                this.selfPay = selfPay;
            }

            public Integer getInsureSelfPay() {
                return insureSelfPay;
            }

            public void setInsureSelfPay(Integer insureSelfPay) {
                this.insureSelfPay = insureSelfPay;
            }

            public Integer getClassSelfPay() {
                return classSelfPay;
            }

            public void setClassSelfPay(Integer classSelfPay) {
                this.classSelfPay = classSelfPay;
            }

            public String getCostCategory() {
                return costCategory;
            }

            public void setCostCategory(String costCategory) {
                this.costCategory = costCategory;
            }

            public String getUniCostCategory() {
                return uniCostCategory;
            }

            public void setUniCostCategory(String uniCostCategory) {
                this.uniCostCategory = uniCostCategory;
            }

            public Integer getTotalPay() {
                return totalPay;
            }

            public void setTotalPay(Integer totalPay) {
                this.totalPay = totalPay;
            }

            public Long getDischargeTime() {
                return dischargeTime;
            }

            public void setDischargeTime(Long dischargeTime) {
                this.dischargeTime = dischargeTime;
            }

            public Long getSettleTime() {
                return settleTime;
            }

            public void setSettleTime(Long settleTime) {
                this.settleTime = settleTime;
            }

            public String getDepartment() {
                return department;
            }

            public void setDepartment(String department) {
                this.department = department;
            }

            public String getUniDepartment() {
                return uniDepartment;
            }

            public void setUniDepartment(String uniDepartment) {
                this.uniDepartment = uniDepartment;
            }

            public Integer getPersonalPay() {
                return personalPay;
            }

            public void setPersonalPay(Integer personalPay) {
                this.personalPay = personalPay;
            }

            public Integer getSeriousIllnessFund() {
                return seriousIllnessFund;
            }

            public void setSeriousIllnessFund(Integer seriousIllnessFund) {
                this.seriousIllnessFund = seriousIllnessFund;
            }

            public Integer getCivilServantSubsidy() {
                return civilServantSubsidy;
            }

            public void setCivilServantSubsidy(Integer civilServantSubsidy) {
                this.civilServantSubsidy = civilServantSubsidy;
            }

            public Integer getBirthFund() {
                return birthFund;
            }

            public void setBirthFund(Integer birthFund) {
                this.birthFund = birthFund;
            }

            public String getPatientId() {
                return patientId;
            }

            public void setPatientId(String patientId) {
                this.patientId = patientId;
            }

            public String getIdCardNo() {
                return idCardNo;
            }

            public void setIdCardNo(String idCardNo) {
                this.idCardNo = idCardNo;
            }

            public String getAge() {
                return age;
            }

            public void setAge(String age) {
                this.age = age;
            }

            public String getGender() {
                return gender;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public List<DetailInfoDTO> getDetailInfo() {
                return detailInfo;
            }

            public void setDetailInfo(List<DetailInfoDTO> detailInfo) {
                this.detailInfo = detailInfo;
            }

            public List<DiagnosisInfoDTO> getDiagnosisInfo() {
                return diagnosisInfo;
            }

            public void setDiagnosisInfo(List<DiagnosisInfoDTO> diagnosisInfo) {
                this.diagnosisInfo = diagnosisInfo;
            }

            public Integer getAdvanceBalance() {
                return advanceBalance;
            }

            public void setAdvanceBalance(Integer advanceBalance) {
                this.advanceBalance = advanceBalance;
            }

            public Integer getAdvanceAmount() {
                return advanceAmount;
            }

            public void setAdvanceAmount(Integer advanceAmount) {
                this.advanceAmount = advanceAmount;
            }

            public String getAdmissionDept() {
                return admissionDept;
            }

            public void setAdmissionDept(String admissionDept) {
                this.admissionDept = admissionDept;
            }

            public String getFamilyHistory() {
                return familyHistory;
            }

            public void setFamilyHistory(String familyHistory) {
                this.familyHistory = familyHistory;
            }

            public String getIllnessHistory() {
                return illnessHistory;
            }

            public void setIllnessHistory(String illnessHistory) {
                this.illnessHistory = illnessHistory;
            }

            public String getInHospitalDay() {
                return inHospitalDay;
            }

            public void setInHospitalDay(String inHospitalDay) {
                this.inHospitalDay = inHospitalDay;
            }

            public String getMaritalHistory() {
                return maritalHistory;
            }

            public void setMaritalHistory(String maritalHistory) {
                this.maritalHistory = maritalHistory;
            }

            public String getMedicalRecordNo() {
                return medicalRecordNo;
            }

            public void setMedicalRecordNo(String medicalRecordNo) {
                this.medicalRecordNo = medicalRecordNo;
            }

            public String getPersonalHistory() {
                return personalHistory;
            }

            public void setPersonalHistory(String personalHistory) {
                this.personalHistory = personalHistory;
            }

            public String getPhysicalExamination() {
                return physicalExamination;
            }

            public void setPhysicalExamination(String physicalExamination) {
                this.physicalExamination = physicalExamination;
            }

            public String getPresentIllness() {
                return presentIllness;
            }

            public void setPresentIllness(String presentIllness) {
                this.presentIllness = presentIllness;
            }

            public String getSelfDescription() {
                return selfDescription;
            }

            public void setSelfDescription(String selfDescription) {
                this.selfDescription = selfDescription;
            }

            public String getSupplementaryExamination() {
                return supplementaryExamination;
            }

            public void setSupplementaryExamination(String supplementaryExamination) {
                this.supplementaryExamination = supplementaryExamination;
            }

            public String getTotalRecordInfo() {
                return totalRecordInfo;
            }

            public void setTotalRecordInfo(String totalRecordInfo) {
                this.totalRecordInfo = totalRecordInfo;
            }

            public String getTreatmentProposal() {
                return treatmentProposal;
            }

            public void setTreatmentProposal(String treatmentProposal) {
                this.treatmentProposal = treatmentProposal;
            }

            public String getUniAdmissionDept() {
                return uniAdmissionDept;
            }

            public void setUniAdmissionDept(String uniAdmissionDept) {
                this.uniAdmissionDept = uniAdmissionDept;
            }

            public String getCheckResult() {
                return checkResult;
            }

            public void setCheckResult(String checkResult) {
                this.checkResult = checkResult;
            }

            public String getDischargeDept() {
                return dischargeDept;
            }

            public void setDischargeDept(String dischargeDept) {
                this.dischargeDept = dischargeDept;
            }

            public String getDischargeStatus() {
                return dischargeStatus;
            }

            public void setDischargeStatus(String dischargeStatus) {
                this.dischargeStatus = dischargeStatus;
            }

            public String getTreatProcedure() {
                return treatProcedure;
            }

            public void setTreatProcedure(String treatProcedure) {
                this.treatProcedure = treatProcedure;
            }

            public String getUniDischargeDept() {
                return uniDischargeDept;
            }

            public void setUniDischargeDept(String uniDischargeDept) {
                this.uniDischargeDept = uniDischargeDept;
            }

            public List<OperationInfoDTO> getOperationInfo() {
                return operationInfo;
            }

            public void setOperationInfo(List<OperationInfoDTO> operationInfo) {
                this.operationInfo = operationInfo;
            }

            public String getOutpatientNo() {
                return outpatientNo;
            }

            public void setOutpatientNo(String outpatientNo) {
                this.outpatientNo = outpatientNo;
            }

            public String getSpecialDisease() {
                return specialDisease;
            }

            public void setSpecialDisease(String specialDisease) {
                this.specialDisease = specialDisease;
            }

            public String getVisitNo() {
                return visitNo;
            }

            public void setVisitNo(String visitNo) {
                this.visitNo = visitNo;
            }

            public String getAddress() {
                return address;
            }

            public void setAddress(String address) {
                this.address = address;
            }

            public Integer getAllExamDate() {
                return allExamDate;
            }

            public void setAllExamDate(Integer allExamDate) {
                this.allExamDate = allExamDate;
            }

            public String getAllExamDoctor() {
                return allExamDoctor;
            }

            public void setAllExamDoctor(String allExamDoctor) {
                this.allExamDoctor = allExamDoctor;
            }

            public String getCompany() {
                return company;
            }

            public void setCompany(String company) {
                this.company = company;
            }

            public String getExamReportNo() {
                return examReportNo;
            }

            public void setExamReportNo(String examReportNo) {
                this.examReportNo = examReportNo;
            }

            public List<PhysicalExamConclusionDTO> getPhysicalExamConclusion() {
                return physicalExamConclusion;
            }

            public void setPhysicalExamConclusion(List<PhysicalExamConclusionDTO> physicalExamConclusion) {
                this.physicalExamConclusion = physicalExamConclusion;
            }

            public List<PhysicalExamDeptDTO> getPhysicalExamDept() {
                return physicalExamDept;
            }

            public void setPhysicalExamDept(List<PhysicalExamDeptDTO> physicalExamDept) {
                this.physicalExamDept = physicalExamDept;
            }

            public Long getAuditTime() {
                return auditTime;
            }

            public void setAuditTime(Long auditTime) {
                this.auditTime = auditTime;
            }

            public String getCheckDepartment() {
                return checkDepartment;
            }

            public void setCheckDepartment(String checkDepartment) {
                this.checkDepartment = checkDepartment;
            }

            public String getCheckDoctor() {
                return checkDoctor;
            }

            public void setCheckDoctor(String checkDoctor) {
                this.checkDoctor = checkDoctor;
            }

            public String getClinicalDiagnosis() {
                return clinicalDiagnosis;
            }

            public void setClinicalDiagnosis(String clinicalDiagnosis) {
                this.clinicalDiagnosis = clinicalDiagnosis;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public String getExamClass() {
                return examClass;
            }

            public void setExamClass(String examClass) {
                this.examClass = examClass;
            }

            public String getExamNo() {
                return examNo;
            }

            public void setExamNo(String examNo) {
                this.examNo = examNo;
            }

            public String getExamSubClass() {
                return examSubClass;
            }

            public void setExamSubClass(String examSubClass) {
                this.examSubClass = examSubClass;
            }

            public Integer getExamTime() {
                return examTime;
            }

            public void setExamTime(Integer examTime) {
                this.examTime = examTime;
            }

            public String getImageState() {
                return imageState;
            }

            public void setImageState(String imageState) {
                this.imageState = imageState;
            }

            public String getImpression() {
                return impression;
            }

            public void setImpression(String impression) {
                this.impression = impression;
            }

            public String getPathologicDiagnosis() {
                return pathologicDiagnosis;
            }

            public void setPathologicDiagnosis(String pathologicDiagnosis) {
                this.pathologicDiagnosis = pathologicDiagnosis;
            }

            public String getRecommendation() {
                return recommendation;
            }

            public void setRecommendation(String recommendation) {
                this.recommendation = recommendation;
            }

            public String getReportSource() {
                return reportSource;
            }

            public void setReportSource(String reportSource) {
                this.reportSource = reportSource;
            }

            public Long getReportTime() {
                return reportTime;
            }

            public void setReportTime(Long reportTime) {
                this.reportTime = reportTime;
            }

            public String getReporter() {
                return reporter;
            }

            public void setReporter(String reporter) {
                this.reporter = reporter;
            }

            public Long getRequestTime() {
                return requestTime;
            }

            public void setRequestTime(Long requestTime) {
                this.requestTime = requestTime;
            }

            public String getResultStatus() {
                return resultStatus;
            }

            public void setResultStatus(String resultStatus) {
                this.resultStatus = resultStatus;
            }

            public String getWard() {
                return ward;
            }

            public void setWard(String ward) {
                this.ward = ward;
            }

            public Long getAcquisitionTime() {
                return acquisitionTime;
            }

            public void setAcquisitionTime(Long acquisitionTime) {
                this.acquisitionTime = acquisitionTime;
            }

            public String getBarcodeNo() {
                return barcodeNo;
            }

            public void setBarcodeNo(String barcodeNo) {
                this.barcodeNo = barcodeNo;
            }

            public String getCheckName() {
                return checkName;
            }

            public void setCheckName(String checkName) {
                this.checkName = checkName;
            }

            public Long getLabTime() {
                return labTime;
            }

            public void setLabTime(Long labTime) {
                this.labTime = labTime;
            }

            public String getNote() {
                return note;
            }

            public void setNote(String note) {
                this.note = note;
            }

            public Long getReceiptTime() {
                return receiptTime;
            }

            public void setReceiptTime(Long receiptTime) {
                this.receiptTime = receiptTime;
            }

            public String getSampleInfo() {
                return sampleInfo;
            }

            public void setSampleInfo(String sampleInfo) {
                this.sampleInfo = sampleInfo;
            }

            public String getSampleNo() {
                return sampleNo;
            }

            public void setSampleNo(String sampleNo) {
                this.sampleNo = sampleNo;
            }

            public String getSampleType() {
                return sampleType;
            }

            public void setSampleType(String sampleType) {
                this.sampleType = sampleType;
            }

            public List<TestItemInfoDTO> getTestItemInfo() {
                return testItemInfo;
            }

            public void setTestItemInfo(List<TestItemInfoDTO> testItemInfo) {
                this.testItemInfo = testItemInfo;
            }

            public String getTestNo() {
                return testNo;
            }

            public void setTestNo(String testNo) {
                this.testNo = testNo;
            }

            public String getTester() {
                return tester;
            }

            public void setTester(String tester) {
                this.tester = tester;
            }

            public String getAmountofBleeding() {
                return amountofBleeding;
            }

            public void setAmountofBleeding(String amountofBleeding) {
                this.amountofBleeding = amountofBleeding;
            }

            public String getAnaesthesiaEffect() {
                return anaesthesiaEffect;
            }

            public void setAnaesthesiaEffect(String anaesthesiaEffect) {
                this.anaesthesiaEffect = anaesthesiaEffect;
            }

            public String getAnesthesiaFeedback() {
                return anesthesiaFeedback;
            }

            public void setAnesthesiaFeedback(String anesthesiaFeedback) {
                this.anesthesiaFeedback = anesthesiaFeedback;
            }

            public String getAnesthesiaMode() {
                return anesthesiaMode;
            }

            public void setAnesthesiaMode(String anesthesiaMode) {
                this.anesthesiaMode = anesthesiaMode;
            }

            public String getAnesthesiologist() {
                return anesthesiologist;
            }

            public void setAnesthesiologist(String anesthesiologist) {
                this.anesthesiologist = anesthesiologist;
            }

            public String getBiopsy() {
                return biopsy;
            }

            public void setBiopsy(String biopsy) {
                this.biopsy = biopsy;
            }

            public String getBiopsyResult() {
                return biopsyResult;
            }

            public void setBiopsyResult(String biopsyResult) {
                this.biopsyResult = biopsyResult;
            }

            public String getBloodTransfusion() {
                return bloodTransfusion;
            }

            public void setBloodTransfusion(String bloodTransfusion) {
                this.bloodTransfusion = bloodTransfusion;
            }

            public String getDisposeTissue() {
                return disposeTissue;
            }

            public void setDisposeTissue(String disposeTissue) {
                this.disposeTissue = disposeTissue;
            }

            public String getDoctorSign() {
                return doctorSign;
            }

            public void setDoctorSign(String doctorSign) {
                this.doctorSign = doctorSign;
            }

            public String getDrainage() {
                return drainage;
            }

            public void setDrainage(String drainage) {
                this.drainage = drainage;
            }

            public String getFirstAssistant() {
                return firstAssistant;
            }

            public void setFirstAssistant(String firstAssistant) {
                this.firstAssistant = firstAssistant;
            }

            public String getImplant() {
                return implant;
            }

            public void setImplant(String implant) {
                this.implant = implant;
            }

            public String getIntraoperativeTransfusion() {
                return intraoperativeTransfusion;
            }

            public void setIntraoperativeTransfusion(String intraoperativeTransfusion) {
                this.intraoperativeTransfusion = intraoperativeTransfusion;
            }

            public String getNation() {
                return nation;
            }

            public void setNation(String nation) {
                this.nation = nation;
            }

            public String getOperationCode() {
                return operationCode;
            }

            public void setOperationCode(String operationCode) {
                this.operationCode = operationCode;
            }

            public Long getOperationDate() {
                return operationDate;
            }

            public void setOperationDate(Long operationDate) {
                this.operationDate = operationDate;
            }

            public Long getOperationEndTime() {
                return operationEndTime;
            }

            public void setOperationEndTime(Long operationEndTime) {
                this.operationEndTime = operationEndTime;
            }

            public String getOperationName() {
                return operationName;
            }

            public void setOperationName(String operationName) {
                this.operationName = operationName;
            }

            public Long getOperationStartTime() {
                return operationStartTime;
            }

            public void setOperationStartTime(Long operationStartTime) {
                this.operationStartTime = operationStartTime;
            }

            public String getOperativeProcedures() {
                return operativeProcedures;
            }

            public void setOperativeProcedures(String operativeProcedures) {
                this.operativeProcedures = operativeProcedures;
            }

            public String getPatientDirection() {
                return patientDirection;
            }

            public void setPatientDirection(String patientDirection) {
                this.patientDirection = patientDirection;
            }

            public String getPatientFinalStatus() {
                return patientFinalStatus;
            }

            public void setPatientFinalStatus(String patientFinalStatus) {
                this.patientFinalStatus = patientFinalStatus;
            }

            public String getPostoperativeDiagnosis() {
                return postoperativeDiagnosis;
            }

            public void setPostoperativeDiagnosis(String postoperativeDiagnosis) {
                this.postoperativeDiagnosis = postoperativeDiagnosis;
            }

            public String getPreoperativeDiagnosis() {
                return preoperativeDiagnosis;
            }

            public void setPreoperativeDiagnosis(String preoperativeDiagnosis) {
                this.preoperativeDiagnosis = preoperativeDiagnosis;
            }

            public String getSecondAssistant() {
                return secondAssistant;
            }

            public void setSecondAssistant(String secondAssistant) {
                this.secondAssistant = secondAssistant;
            }

            public Long getSignTime() {
                return signTime;
            }

            public void setSignTime(Long signTime) {
                this.signTime = signTime;
            }

            public String getSurgeons() {
                return surgeons;
            }

            public void setSurgeons(String surgeons) {
                this.surgeons = surgeons;
            }

            public String getThirdAssistant() {
                return thirdAssistant;
            }

            public void setThirdAssistant(String thirdAssistant) {
                this.thirdAssistant = thirdAssistant;
            }

            public String getVisibleSurgicalSpecimen() {
                return visibleSurgicalSpecimen;
            }

            public void setVisibleSurgicalSpecimen(String visibleSurgicalSpecimen) {
                this.visibleSurgicalSpecimen = visibleSurgicalSpecimen;
            }

            public String getWoundGrade() {
                return woundGrade;
            }

            public void setWoundGrade(String woundGrade) {
                this.woundGrade = woundGrade;
            }

            public String getMedicalDistrict() {
                return medicalDistrict;
            }

            public void setMedicalDistrict(String medicalDistrict) {
                this.medicalDistrict = medicalDistrict;
            }

            public List<TemperatureRecordInfoDTO> getTemperatureRecordInfo() {
                return temperatureRecordInfo;
            }

            public void setTemperatureRecordInfo(List<TemperatureRecordInfoDTO> temperatureRecordInfo) {
                this.temperatureRecordInfo = temperatureRecordInfo;
            }

            public String getUniCostCategoryCode() {
                return uniCostCategoryCode;
            }

            public void setUniCostCategoryCode(String uniCostCategoryCode) {
                this.uniCostCategoryCode = uniCostCategoryCode;
            }

            public static class DetailInfoDTO {
                @JsonProperty("itemNo")
                private String itemNo;
                @JsonProperty("uniItemName")
                private String uniItemName;
                @JsonProperty("oriItemName")
                private String oriItemName;
                @JsonProperty("itemAmount")
                private Integer itemAmount;
                @JsonProperty("itemUnit")
                private String itemUnit;
                @JsonProperty("itemPrice")
                private Integer itemPrice;
                @JsonProperty("itemCost")
                private Integer itemCost;
                @JsonProperty("itemSpec")
                private String itemSpec;
                @JsonProperty("itemDosageForm")
                private String itemDosageForm;
                @JsonProperty("oriItemCode")
                private String oriItemCode;
                @JsonProperty("insureClass")
                private String insureClass;
                @JsonProperty("myselfScale")
                private String myselfScale;
                @JsonProperty("oriItemClassName")
                private String oriItemClassName;
                @JsonProperty("uniItemClassName")
                private String uniItemClassName;
                @JsonProperty("billingTime")
                private Long billingTime;
                @JsonProperty("executeDepartment")
                private String executeDepartment;
                @JsonProperty("insureItemNo")
                private String insureItemNo;
                @JsonProperty("insureItemName")
                private String insureItemName;
                @JsonProperty("uniItemClassNameCode")
                private String uniItemClassNameCode;

                public String getItemNo() {
                    return itemNo;
                }

                public void setItemNo(String itemNo) {
                    this.itemNo = itemNo;
                }

                public String getUniItemName() {
                    return uniItemName;
                }

                public void setUniItemName(String uniItemName) {
                    this.uniItemName = uniItemName;
                }

                public String getOriItemName() {
                    return oriItemName;
                }

                public void setOriItemName(String oriItemName) {
                    this.oriItemName = oriItemName;
                }

                public Integer getItemAmount() {
                    return itemAmount;
                }

                public void setItemAmount(Integer itemAmount) {
                    this.itemAmount = itemAmount;
                }

                public String getItemUnit() {
                    return itemUnit;
                }

                public void setItemUnit(String itemUnit) {
                    this.itemUnit = itemUnit;
                }

                public Integer getItemPrice() {
                    return itemPrice;
                }

                public void setItemPrice(Integer itemPrice) {
                    this.itemPrice = itemPrice;
                }

                public Integer getItemCost() {
                    return itemCost;
                }

                public void setItemCost(Integer itemCost) {
                    this.itemCost = itemCost;
                }

                public String getItemSpec() {
                    return itemSpec;
                }

                public void setItemSpec(String itemSpec) {
                    this.itemSpec = itemSpec;
                }

                public String getItemDosageForm() {
                    return itemDosageForm;
                }

                public void setItemDosageForm(String itemDosageForm) {
                    this.itemDosageForm = itemDosageForm;
                }

                public String getOriItemCode() {
                    return oriItemCode;
                }

                public void setOriItemCode(String oriItemCode) {
                    this.oriItemCode = oriItemCode;
                }

                public String getInsureClass() {
                    return insureClass;
                }

                public void setInsureClass(String insureClass) {
                    this.insureClass = insureClass;
                }

                public String getMyselfScale() {
                    return myselfScale;
                }

                public void setMyselfScale(String myselfScale) {
                    this.myselfScale = myselfScale;
                }

                public String getOriItemClassName() {
                    return oriItemClassName;
                }

                public void setOriItemClassName(String oriItemClassName) {
                    this.oriItemClassName = oriItemClassName;
                }

                public String getUniItemClassName() {
                    return uniItemClassName;
                }

                public void setUniItemClassName(String uniItemClassName) {
                    this.uniItemClassName = uniItemClassName;
                }

                public Long getBillingTime() {
                    return billingTime;
                }

                public void setBillingTime(Long billingTime) {
                    this.billingTime = billingTime;
                }

                public String getExecuteDepartment() {
                    return executeDepartment;
                }

                public void setExecuteDepartment(String executeDepartment) {
                    this.executeDepartment = executeDepartment;
                }

                public String getInsureItemNo() {
                    return insureItemNo;
                }

                public void setInsureItemNo(String insureItemNo) {
                    this.insureItemNo = insureItemNo;
                }

                public String getInsureItemName() {
                    return insureItemName;
                }

                public void setInsureItemName(String insureItemName) {
                    this.insureItemName = insureItemName;
                }

                public String getUniItemClassNameCode() {
                    return uniItemClassNameCode;
                }

                public void setUniItemClassNameCode(String uniItemClassNameCode) {
                    this.uniItemClassNameCode = uniItemClassNameCode;
                }
            }

            public static class DiagnosisInfoDTO {
                @JsonProperty("diagnosisType")
                private String diagnosisType;
                @JsonProperty("uniDiagnosisType")
                private String uniDiagnosisType;
                @JsonProperty("diagnosisNo")
                private String diagnosisNo;
                @JsonProperty("uniDiagnosisCode")
                private String uniDiagnosisCode;
                @JsonProperty("diagnosisName")
                private String diagnosisName;
                @JsonProperty("uniDiagnosisName")
                private String uniDiagnosisName;
                @JsonProperty("insureDiagnosisCode")
                private String insureDiagnosisCode;
                @JsonProperty("uniInsureDiagnosisCode")
                private String uniInsureDiagnosisCode;
                @JsonProperty("insureDiagnosisName")
                private String insureDiagnosisName;
                @JsonProperty("uniInsureDiagnosisName")
                private String uniInsureDiagnosisName;
                @JsonProperty("diagnosisLevel")
                private Integer diagnosisLevel;
                @JsonProperty("treatResult")
                private String treatResult;

                public String getDiagnosisType() {
                    return diagnosisType;
                }

                public void setDiagnosisType(String diagnosisType) {
                    this.diagnosisType = diagnosisType;
                }

                public String getUniDiagnosisType() {
                    return uniDiagnosisType;
                }

                public void setUniDiagnosisType(String uniDiagnosisType) {
                    this.uniDiagnosisType = uniDiagnosisType;
                }

                public String getDiagnosisNo() {
                    return diagnosisNo;
                }

                public void setDiagnosisNo(String diagnosisNo) {
                    this.diagnosisNo = diagnosisNo;
                }

                public String getUniDiagnosisCode() {
                    return uniDiagnosisCode;
                }

                public void setUniDiagnosisCode(String uniDiagnosisCode) {
                    this.uniDiagnosisCode = uniDiagnosisCode;
                }

                public String getDiagnosisName() {
                    return diagnosisName;
                }

                public void setDiagnosisName(String diagnosisName) {
                    this.diagnosisName = diagnosisName;
                }

                public String getUniDiagnosisName() {
                    return uniDiagnosisName;
                }

                public void setUniDiagnosisName(String uniDiagnosisName) {
                    this.uniDiagnosisName = uniDiagnosisName;
                }

                public String getInsureDiagnosisCode() {
                    return insureDiagnosisCode;
                }

                public void setInsureDiagnosisCode(String insureDiagnosisCode) {
                    this.insureDiagnosisCode = insureDiagnosisCode;
                }

                public String getUniInsureDiagnosisCode() {
                    return uniInsureDiagnosisCode;
                }

                public void setUniInsureDiagnosisCode(String uniInsureDiagnosisCode) {
                    this.uniInsureDiagnosisCode = uniInsureDiagnosisCode;
                }

                public String getInsureDiagnosisName() {
                    return insureDiagnosisName;
                }

                public void setInsureDiagnosisName(String insureDiagnosisName) {
                    this.insureDiagnosisName = insureDiagnosisName;
                }

                public String getUniInsureDiagnosisName() {
                    return uniInsureDiagnosisName;
                }

                public void setUniInsureDiagnosisName(String uniInsureDiagnosisName) {
                    this.uniInsureDiagnosisName = uniInsureDiagnosisName;
                }

                public Integer getDiagnosisLevel() {
                    return diagnosisLevel;
                }

                public void setDiagnosisLevel(Integer diagnosisLevel) {
                    this.diagnosisLevel = diagnosisLevel;
                }

                public String getTreatResult() {
                    return treatResult;
                }

                public void setTreatResult(String treatResult) {
                    this.treatResult = treatResult;
                }
            }

            public static class OperationInfoDTO {
                @JsonProperty("anesthesiaWay")
                private String anesthesiaWay;
                @JsonProperty("operationCode")
                private String operationCode;
                @JsonProperty("operationLevel")
                private String operationLevel;
                @JsonProperty("operationName")
                private String operationName;
                @JsonProperty("operationTime")
                private Long operationTime;
                @JsonProperty("woundGrade")
                private String woundGrade;
                @JsonProperty("woundHealCondition")
                private String woundHealCondition;

                public String getAnesthesiaWay() {
                    return anesthesiaWay;
                }

                public void setAnesthesiaWay(String anesthesiaWay) {
                    this.anesthesiaWay = anesthesiaWay;
                }

                public String getOperationCode() {
                    return operationCode;
                }

                public void setOperationCode(String operationCode) {
                    this.operationCode = operationCode;
                }

                public String getOperationLevel() {
                    return operationLevel;
                }

                public void setOperationLevel(String operationLevel) {
                    this.operationLevel = operationLevel;
                }

                public String getOperationName() {
                    return operationName;
                }

                public void setOperationName(String operationName) {
                    this.operationName = operationName;
                }

                public Long getOperationTime() {
                    return operationTime;
                }

                public void setOperationTime(Long operationTime) {
                    this.operationTime = operationTime;
                }

                public String getWoundGrade() {
                    return woundGrade;
                }

                public void setWoundGrade(String woundGrade) {
                    this.woundGrade = woundGrade;
                }

                public String getWoundHealCondition() {
                    return woundHealCondition;
                }

                public void setWoundHealCondition(String woundHealCondition) {
                    this.woundHealCondition = woundHealCondition;
                }
            }

            public static class PhysicalExamConclusionDTO {
                @JsonProperty("conclusionDescription")
                private String conclusionDescription;
                @JsonProperty("conclusionTitle")
                private String conclusionTitle;
                @JsonProperty("conclusionType")
                private String conclusionType;

                public String getConclusionDescription() {
                    return conclusionDescription;
                }

                public void setConclusionDescription(String conclusionDescription) {
                    this.conclusionDescription = conclusionDescription;
                }

                public String getConclusionTitle() {
                    return conclusionTitle;
                }

                public void setConclusionTitle(String conclusionTitle) {
                    this.conclusionTitle = conclusionTitle;
                }

                public String getConclusionType() {
                    return conclusionType;
                }

                public void setConclusionType(String conclusionType) {
                    this.conclusionType = conclusionType;
                }
            }

            public static class PhysicalExamDeptDTO {
                @JsonProperty("examDeptCode")
                private String examDeptCode;
                @JsonProperty("examDeptName")
                private String examDeptName;
                @JsonProperty("physicalExamItem")
                private List<PhysicalExamItemDTO> physicalExamItem;
                @JsonProperty("summary")
                private String summary;

                public String getExamDeptCode() {
                    return examDeptCode;
                }

                public void setExamDeptCode(String examDeptCode) {
                    this.examDeptCode = examDeptCode;
                }

                public String getExamDeptName() {
                    return examDeptName;
                }

                public void setExamDeptName(String examDeptName) {
                    this.examDeptName = examDeptName;
                }

                public List<PhysicalExamItemDTO> getPhysicalExamItem() {
                    return physicalExamItem;
                }

                public void setPhysicalExamItem(List<PhysicalExamItemDTO> physicalExamItem) {
                    this.physicalExamItem = physicalExamItem;
                }

                public String getSummary() {
                    return summary;
                }

                public void setSummary(String summary) {
                    this.summary = summary;
                }

                public static class PhysicalExamItemDTO {
                    @JsonProperty("abbreviation")
                    private String abbreviation;
                    @JsonProperty("examDate")
                    private Long examDate;
                    @JsonProperty("examDesc")
                    private String examDesc;
                    @JsonProperty("examItemName")
                    private String examItemName;
                    @JsonProperty("examItemNo")
                    private String examItemNo;
                    @JsonProperty("examItemType")
                    private String examItemType;
                    @JsonProperty("examItemTypeNo")
                    private String examItemTypeNo;
                    @JsonProperty("examResult")
                    private String examResult;
                    @JsonProperty("examDoctor")
                    private String examDoctor;
                    @JsonProperty("itemUnit")
                    private String itemUnit;
                    @JsonProperty("referenceValue")
                    private String referenceValue;
                    @JsonProperty("resultFlag")
                    private String resultFlag;
                    @JsonProperty("sampleType")
                    private String sampleType;

                    public String getAbbreviation() {
                        return abbreviation;
                    }

                    public void setAbbreviation(String abbreviation) {
                        this.abbreviation = abbreviation;
                    }

                    public Long getExamDate() {
                        return examDate;
                    }

                    public void setExamDate(Long examDate) {
                        this.examDate = examDate;
                    }

                    public String getExamDesc() {
                        return examDesc;
                    }

                    public void setExamDesc(String examDesc) {
                        this.examDesc = examDesc;
                    }

                    public String getExamItemName() {
                        return examItemName;
                    }

                    public void setExamItemName(String examItemName) {
                        this.examItemName = examItemName;
                    }

                    public String getExamItemNo() {
                        return examItemNo;
                    }

                    public void setExamItemNo(String examItemNo) {
                        this.examItemNo = examItemNo;
                    }

                    public String getExamItemType() {
                        return examItemType;
                    }

                    public void setExamItemType(String examItemType) {
                        this.examItemType = examItemType;
                    }

                    public String getExamItemTypeNo() {
                        return examItemTypeNo;
                    }

                    public void setExamItemTypeNo(String examItemTypeNo) {
                        this.examItemTypeNo = examItemTypeNo;
                    }

                    public String getExamResult() {
                        return examResult;
                    }

                    public void setExamResult(String examResult) {
                        this.examResult = examResult;
                    }

                    public String getExamDoctor() {
                        return examDoctor;
                    }

                    public void setExamDoctor(String examDoctor) {
                        this.examDoctor = examDoctor;
                    }

                    public String getItemUnit() {
                        return itemUnit;
                    }

                    public void setItemUnit(String itemUnit) {
                        this.itemUnit = itemUnit;
                    }

                    public String getReferenceValue() {
                        return referenceValue;
                    }

                    public void setReferenceValue(String referenceValue) {
                        this.referenceValue = referenceValue;
                    }

                    public String getResultFlag() {
                        return resultFlag;
                    }

                    public void setResultFlag(String resultFlag) {
                        this.resultFlag = resultFlag;
                    }

                    public String getSampleType() {
                        return sampleType;
                    }

                    public void setSampleType(String sampleType) {
                        this.sampleType = sampleType;
                    }
                }
            }

            public static class TestItemInfoDTO {
                @JsonProperty("abbreviation")
                private String abbreviation;
                @JsonProperty("abnormalMark")
                private String abnormalMark;
                @JsonProperty("itemName")
                private String itemName;
                @JsonProperty("referenceRange")
                private String referenceRange;
                @JsonProperty("result")
                private String result;
                @JsonProperty("units")
                private String units;

                public String getAbbreviation() {
                    return abbreviation;
                }

                public void setAbbreviation(String abbreviation) {
                    this.abbreviation = abbreviation;
                }

                public String getAbnormalMark() {
                    return abnormalMark;
                }

                public void setAbnormalMark(String abnormalMark) {
                    this.abnormalMark = abnormalMark;
                }

                public String getItemName() {
                    return itemName;
                }

                public void setItemName(String itemName) {
                    this.itemName = itemName;
                }

                public String getReferenceRange() {
                    return referenceRange;
                }

                public void setReferenceRange(String referenceRange) {
                    this.referenceRange = referenceRange;
                }

                public String getResult() {
                    return result;
                }

                public void setResult(String result) {
                    this.result = result;
                }

                public String getUnits() {
                    return units;
                }

                public void setUnits(String units) {
                    this.units = units;
                }
            }

            public static class TemperatureRecordInfoDTO {
                @JsonProperty("recordTime")
                private Integer recordTime;
                @JsonProperty("vitalSignName")
                private String vitalSignName;
                @JsonProperty("vitalSignValue")
                private String vitalSignValue;

                public Integer getRecordTime() {
                    return recordTime;
                }

                public void setRecordTime(Integer recordTime) {
                    this.recordTime = recordTime;
                }

                public String getVitalSignName() {
                    return vitalSignName;
                }

                public void setVitalSignName(String vitalSignName) {
                    this.vitalSignName = vitalSignName;
                }

                public String getVitalSignValue() {
                    return vitalSignValue;
                }

                public void setVitalSignValue(String vitalSignValue) {
                    this.vitalSignValue = vitalSignValue;
                }
            }
        }
    }
}
