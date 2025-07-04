package com.threehigh;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VitaeModelParam {

    @JsonPropertyDescription("Country Code  (Alpha-2 Code ISO 3166)  (2-letter abbreviation) [Reference](https://www.iso.org/obp/ui/#search/code/)")
    @JsonProperty("country")
    private String country="cn";


    @JsonPropertyDescription("Language code, used for displaying results, error codes (ISO 639-1) (2-letter abbreviation) [Reference](https://iso639-3.sil.org/code_tables/639/data?title=&field_iso639_cd_st_mmbrshp_639_1_tid=255291&name_3=french&field_iso639_element_scope_tid=All&field_iso639_language_type_tid=All&items_per_page=200)")
    @JsonProperty("language")
    private String language="zh";


    @JsonPropertyDescription("Applicant age - Age at last birthday")
    @JsonProperty("age")
    private Integer age;


    @JsonPropertyDescription("Applicant gender")
    @JsonProperty("gender")
    private String gender;


    @JsonPropertyDescription("Contract duration in years - In case of whole life contract, please apply 99.")
    @JsonProperty("duration")
    private Integer duration;


    @JsonPropertyDescription("Rating type as smoker/nonsmoker or aggregate. A rating type `aggregate` means that the tobacco status is not included the basic premium. A rating type `smoker_non_smoker` means that the tobacco status is included the basic premium.")
    @JsonProperty("rt")
    private String rt;


    @JsonPropertyDescription("Tobacco status - In case of consumption of cigarettes, e-cigarettes, cigars, tobacco pipe or other, please select 'smoker'. A higher price named after 'smoker_high' is applied when number of cigarettes is higher than 40 or number of cigar is higher than 3.")
    @JsonProperty("tobacco")
    private String tobacco;


    @JsonPropertyDescription("Weight in kilograms. If inputted, then the height_cm parameter is also required")
    @JsonProperty("weight_kg")
    private Float weightKg;


    @JsonPropertyDescription("Height in centimeters If inputted, then the weight_kg parameter is also required")
    @JsonProperty("height_cm")
    private Float heightCm;


    @JsonPropertyDescription("Weight in pounds. If inputted, then the height_in and height_in parameters are also required")
    @JsonProperty("weight_pd")
    private Float weightPd;


    @JsonPropertyDescription("Height in inches. If inputted, then the weight_pd and height_ft parameters are also required")
    @JsonProperty("height_in")
    private Float heightIn;


    @JsonPropertyDescription("Height in feet. If inputted, then the weight_pd and height_in parameters are also required")
    @JsonProperty("height_ft")
    private Float heightFt;


    @JsonPropertyDescription("Body Mass Index : measure of body fat based on height and weight")
    @JsonProperty("bmi")
    private Float bmi;


    @JsonPropertyDescription("Systolic blood pressure - FIRST measure. If inputted, then diastolic_bp_1 parameter is also required")
    @JsonProperty("systolic_bp_1")
    private Integer systolicBp1;


    @JsonPropertyDescription("Diastolic blood pressure - FIRST measure. If inputted, then systolic_bp_1 parameter is also required")
    @JsonProperty("diastolic_bp_1")
    private Integer diastolicBp1;


    @JsonPropertyDescription("Systolic blood pressure - SECOND measure. If inputted, then diastolic_bp_1, diastolic_bp_2 and systolic_bp_1 parameter are also required")
    @JsonProperty("systolic_bp_2")
    private Integer systolicBp2;


    @JsonPropertyDescription("Diastolic blood pressure - SECOND measure. If inputted, then diastolic_bp_1, systolic_bp_1 and systolic_bp_2 parameter are also required")
    @JsonProperty("diastolic_bp_2")
    private Integer diastolicBp2;


    @JsonPropertyDescription("Systolic blood pressure - THIRD measure. If inputted, then diastolic_bp_1, diastolic_bp_2, diastolic_bp_3, systolic_bp_1 and systolic_bp_2 parameter are also required")
    @JsonProperty("systolic_bp_3")
    private Integer systolicBp3;


    @JsonPropertyDescription("Diastolic blood pressure - THIRD measure.  If inputted, then diastolic_bp_1, diastolic_bp_2, systolic_bp_1, systolic_bp_2 and systolic_bp_3 parameter are also required")
    @JsonProperty("diastolic_bp_3")
    private Integer diastolicBp3;


    @JsonPropertyDescription("Blood pressure")
    @JsonProperty("bp")
    private String bp;


    @JsonPropertyDescription("Total Cholesterol in mg per dl.")
    @JsonProperty("chl_mg_dl")
    private Float chlMgDl;


    @JsonPropertyDescription("Total Cholesterol in g per L.")
    @JsonProperty("chl_g_l")
    private Float chlGL;


    @JsonPropertyDescription("Total Cholesterol in mmol per dl.")
    @JsonProperty("chl_mmol_l")
    private Float chlMmolL;


    @JsonPropertyDescription("HDL in mg per dl.")
    @JsonProperty("hdl_mg_dl")
    private Float hdlMgDl;


    @JsonPropertyDescription("HDL in g per L.")
    @JsonProperty("hdl_g_l")
    private Float hdlGL;


    @JsonPropertyDescription("HDL in mmol per dl.")
    @JsonProperty("hdl_mmol_l")
    private Float hdlMmolL;


    @JsonPropertyDescription("Triglycerides as mg per dl.")
    @JsonProperty("trigly_mg_dl")
    private Float triglyMgDl;


    @JsonPropertyDescription("Triglycerides as g per liter.")
    @JsonProperty("trigly_g_l")
    private Float triglyGL;


    @JsonPropertyDescription("Triglycerides as mmol per liter.")
    @JsonProperty("trigly_mmol_l")
    private Float triglyMmolL;


    @JsonPropertyDescription("Type of diabetes diagnosed - By default equal to 'no', 'gestational', 'type1', 'type2' and 'impaired_fasting_glucose' require complementary questions")
    @JsonProperty("diabetes_type")
    private String diabetesType;


    @JsonPropertyDescription("Time since diabetes diagnosis in years")
    @JsonProperty("diabetes_tsd")
    private Integer diabetesTsd;


    @JsonPropertyDescription("Time since delivery in months")
    @JsonProperty("diabetes_time_since_delivery")
    private Integer diabetesTimeSinceDelivery;


    @JsonPropertyDescription("Glycohemoglobin (HbA1C) in percentage")
    @JsonProperty("diabetes_glyco_prct")
    private Float diabetesGlycoPrct;


    @JsonPropertyDescription("Glycohemoglobin (HbA1C) in mmol/mol")
    @JsonProperty("diabetes_glyco_mmol")
    private Float diabetesGlycoMmol;


    @JsonPropertyDescription("Fasting blood glucose in grams per liter")
    @JsonProperty("diabetes_fbg_g_l")
    private Float diabetesFbgGL;


    @JsonPropertyDescription("Fasting blood glucose in milligrams per deciliter")
    @JsonProperty("diabetes_fbg_mg_dl")
    private Float diabetesFbgMgDl;


    @JsonPropertyDescription("Fasting blood glucose as mmol per liter")
    @JsonProperty("diabetes_fbg_mmol_l")
    private Float diabetesFbgMmolL;


    @JsonPropertyDescription("If the last 3 measures of HBA1C are lower than 7 % -or 53 mmol/mol- select 'true' else select 'false'.")
    @JsonProperty("diabetes_lastst3glyco")
    private Boolean diabetesLastst3glyco;


    @JsonPropertyDescription("Recent (<12 months) cardiovascular assessment (e.g. negative stress test, Doppler, coronarography, coroscan...).")
    @JsonProperty("diabetes_recent_cv")
    private Boolean diabetesRecentCv;


    @JsonPropertyDescription("Renal or cardiovascular complications due to diabetes")
    @JsonProperty("diabetes_comp1")
    private String diabetesComp1;


    @JsonPropertyDescription("Specific complications complications due to diabetes")
    @JsonProperty("diabetes_comp2")
    private String diabetesComp2;


    @JsonPropertyDescription("Nephropathy is a kydney disease characterized by degrees of proteinuria and/or microalbuminuria")
    @JsonProperty("hc_nephropathy")
    private String hcNephropathy;


    @JsonPropertyDescription("Retinopathy is a non-inflammatory disorder of the retina which often leads to a loss of visual acuity.")
    @JsonProperty("hc_retinopathy")
    private String hcRetinopathy;


    @JsonPropertyDescription("Left Ventricular (LV) Hypertrophy - State of the left ventricular hypertrophy is assessed by measuring the thickness of the ventricular wall by echocardiography")
    @JsonProperty("hc_lvh")
    private String hcLvh;


    @JsonPropertyDescription("Chronically raised blood sugar levels may cause disease of the nerve fibres of the upper and lower limbs that is known as peripheral neuropathy. It may also affect the autonomic nervous system, which controls cardiac, gastrointestinal and urogenital functions: when this happens it is called an autonomic neuropathy.")
    @JsonProperty("hc_neuropathy")
    private String hcNeuropathy;


    @JsonPropertyDescription("Ejection fraction is a measurement, expressed as a percentage, of how much blood the left ventricle pumps out with each contraction.")
    @JsonProperty("hc_ef")
    private String hcEf;


    @JsonPropertyDescription("The calcium score measures the amount of calcium in the coronary arteries. The higher the score, the higher the risk of coronary and heart diseases.")
    @JsonProperty("calcium")
    private Float calcium;


    @JsonPropertyDescription("A exercice stress test (Treadmill or Bicycle) is a technique in which ECG, heart rate and blood pressure are monitored while the individual walks on a treadmill or pedals a bicycle. The stress test is considered maximal when the person attains at least 85% of the Theoretical Maximal Heart rate on exercise. The stress test is negative when there are no electrocardiographic or clinical anomalies observed (such as: angina, pathologic ECG changes, hypertensive reaction, heart arrhythmias). If any of these abnormalities are detected, it is called a “positive (abnormal, pathologic) stress test”. The stress test is required when calcium score is higher than 100.")
    @JsonProperty("max_stress_test")
    private String maxStressTest;


    @JsonPropertyDescription("Hypotension - associated disease")
    @JsonProperty("associated_disease")
    private String associatedDisease;


    @JsonPropertyDescription("Hypotension - over treated hypertension")
    @JsonProperty("ot_hypertension")
    private Boolean otHypertension;


    @JsonPropertyDescription("Waist circumference in centimeters")
    @JsonProperty("waist_circumference_cm")
    private Integer waistCircumferenceCm;


    @JsonPropertyDescription("Waist circumference in inches")
    @JsonProperty("waist_circumference_in")
    private Integer waistCircumferenceIn;


    @JsonPropertyDescription("Obesity surgery - weight at surgery in kg")
    @JsonProperty("weight_at_surgery_kg")
    private Float weightAtSurgeryKg;


    @JsonPropertyDescription("Obesity surgery - weight at surgery in pounds")
    @JsonProperty("weight_at_surgery_pd")
    private Float weightAtSurgeryPd;


    @JsonPropertyDescription("Time since surgery in months")
    @JsonProperty("time_since_surgery")
    private Integer timeSinceSurgery;


    @JsonPropertyDescription("Average number of steps a day")
    @JsonProperty("steps")
    private Integer steps;


    @JsonPropertyDescription("Smoker - cigarettes")
    @JsonProperty("cigarette")
    private Boolean cigarette;


    @JsonPropertyDescription("Smoker - e-cigarette")
    @JsonProperty("e_cigarette")
    private Boolean eCigarette;


    @JsonPropertyDescription("Smoker - cigar")
    @JsonProperty("cigar")
    private Boolean cigar;


    @JsonPropertyDescription("Smoker - pipe")
    @JsonProperty("pipe")
    private Boolean pipe;


    @JsonPropertyDescription("Smoker - other")
    @JsonProperty("other")
    private Boolean other;


    @JsonPropertyDescription("Smoker - cigarettes - number per day")
    @JsonProperty("cigarette_nb")
    private Integer cigaretteNb;


    @JsonPropertyDescription("Smoker - cigar - number per day")
    @JsonProperty("cigar_nb")
    private Integer cigarNb;


    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getRt() {
        return rt;
    }

    public void setRt(String rt) {
        this.rt = rt;
    }

    public String getTobacco() {
        return tobacco;
    }

    public void setTobacco(String tobacco) {
        this.tobacco = tobacco;
    }

    public Float getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(Float weightKg) {
        this.weightKg = weightKg;
    }

    public Float getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(Float heightCm) {
        this.heightCm = heightCm;
    }

    public Float getWeightPd() {
        return weightPd;
    }

    public void setWeightPd(Float weightPd) {
        this.weightPd = weightPd;
    }

    public Float getHeightIn() {
        return heightIn;
    }

    public void setHeightIn(Float heightIn) {
        this.heightIn = heightIn;
    }

    public Float getHeightFt() {
        return heightFt;
    }

    public void setHeightFt(Float heightFt) {
        this.heightFt = heightFt;
    }

    public Float getBmi() {
        return bmi;
    }

    public void setBmi(Float bmi) {
        this.bmi = bmi;
    }

    public Integer getSystolicBp1() {
        return systolicBp1;
    }

    public void setSystolicBp1(Integer systolicBp1) {
        this.systolicBp1 = systolicBp1;
    }

    public Integer getDiastolicBp1() {
        return diastolicBp1;
    }

    public void setDiastolicBp1(Integer diastolicBp1) {
        this.diastolicBp1 = diastolicBp1;
    }

    public Integer getSystolicBp2() {
        return systolicBp2;
    }

    public void setSystolicBp2(Integer systolicBp2) {
        this.systolicBp2 = systolicBp2;
    }

    public Integer getDiastolicBp2() {
        return diastolicBp2;
    }

    public void setDiastolicBp2(Integer diastolicBp2) {
        this.diastolicBp2 = diastolicBp2;
    }

    public Integer getSystolicBp3() {
        return systolicBp3;
    }

    public void setSystolicBp3(Integer systolicBp3) {
        this.systolicBp3 = systolicBp3;
    }

    public Integer getDiastolicBp3() {
        return diastolicBp3;
    }

    public void setDiastolicBp3(Integer diastolicBp3) {
        this.diastolicBp3 = diastolicBp3;
    }

    public String getBp() {
        return bp;
    }

    public void setBp(String bp) {
        this.bp = bp;
    }

    public Float getChlMgDl() {
        return chlMgDl;
    }

    public void setChlMgDl(Float chlMgDl) {
        this.chlMgDl = chlMgDl;
    }

    public Float getChlGL() {
        return chlGL;
    }

    public void setChlGL(Float chlGL) {
        this.chlGL = chlGL;
    }

    public Float getChlMmolL() {
        return chlMmolL;
    }

    public void setChlMmolL(Float chlMmolL) {
        this.chlMmolL = chlMmolL;
    }

    public Float getHdlMgDl() {
        return hdlMgDl;
    }

    public void setHdlMgDl(Float hdlMgDl) {
        this.hdlMgDl = hdlMgDl;
    }

    public Float getHdlGL() {
        return hdlGL;
    }

    public void setHdlGL(Float hdlGL) {
        this.hdlGL = hdlGL;
    }

    public Float getHdlMmolL() {
        return hdlMmolL;
    }

    public void setHdlMmolL(Float hdlMmolL) {
        this.hdlMmolL = hdlMmolL;
    }

    public Float getTriglyMgDl() {
        return triglyMgDl;
    }

    public void setTriglyMgDl(Float triglyMgDl) {
        this.triglyMgDl = triglyMgDl;
    }

    public Float getTriglyGL() {
        return triglyGL;
    }

    public void setTriglyGL(Float triglyGL) {
        this.triglyGL = triglyGL;
    }

    public Float getTriglyMmolL() {
        return triglyMmolL;
    }

    public void setTriglyMmolL(Float triglyMmolL) {
        this.triglyMmolL = triglyMmolL;
    }

    public String getDiabetesType() {
        return diabetesType;
    }

    public void setDiabetesType(String diabetesType) {
        this.diabetesType = diabetesType;
    }

    public Integer getDiabetesTsd() {
        return diabetesTsd;
    }

    public void setDiabetesTsd(Integer diabetesTsd) {
        this.diabetesTsd = diabetesTsd;
    }

    public Integer getDiabetesTimeSinceDelivery() {
        return diabetesTimeSinceDelivery;
    }

    public void setDiabetesTimeSinceDelivery(Integer diabetesTimeSinceDelivery) {
        this.diabetesTimeSinceDelivery = diabetesTimeSinceDelivery;
    }

    public Float getDiabetesGlycoPrct() {
        return diabetesGlycoPrct;
    }

    public void setDiabetesGlycoPrct(Float diabetesGlycoPrct) {
        this.diabetesGlycoPrct = diabetesGlycoPrct;
    }

    public Float getDiabetesGlycoMmol() {
        return diabetesGlycoMmol;
    }

    public void setDiabetesGlycoMmol(Float diabetesGlycoMmol) {
        this.diabetesGlycoMmol = diabetesGlycoMmol;
    }

    public Float getDiabetesFbgGL() {
        return diabetesFbgGL;
    }

    public void setDiabetesFbgGL(Float diabetesFbgGL) {
        this.diabetesFbgGL = diabetesFbgGL;
    }

    public Float getDiabetesFbgMgDl() {
        return diabetesFbgMgDl;
    }

    public void setDiabetesFbgMgDl(Float diabetesFbgMgDl) {
        this.diabetesFbgMgDl = diabetesFbgMgDl;
    }

    public Float getDiabetesFbgMmolL() {
        return diabetesFbgMmolL;
    }

    public void setDiabetesFbgMmolL(Float diabetesFbgMmolL) {
        this.diabetesFbgMmolL = diabetesFbgMmolL;
    }

    public Boolean getDiabetesLastst3glyco() {
        return diabetesLastst3glyco;
    }

    public void setDiabetesLastst3glyco(Boolean diabetesLastst3glyco) {
        this.diabetesLastst3glyco = diabetesLastst3glyco;
    }

    public Boolean getDiabetesRecentCv() {
        return diabetesRecentCv;
    }

    public void setDiabetesRecentCv(Boolean diabetesRecentCv) {
        this.diabetesRecentCv = diabetesRecentCv;
    }

    public String getDiabetesComp1() {
        return diabetesComp1;
    }

    public void setDiabetesComp1(String diabetesComp1) {
        this.diabetesComp1 = diabetesComp1;
    }

    public String getDiabetesComp2() {
        return diabetesComp2;
    }

    public void setDiabetesComp2(String diabetesComp2) {
        this.diabetesComp2 = diabetesComp2;
    }

    public String getHcNephropathy() {
        return hcNephropathy;
    }

    public void setHcNephropathy(String hcNephropathy) {
        this.hcNephropathy = hcNephropathy;
    }

    public String getHcRetinopathy() {
        return hcRetinopathy;
    }

    public void setHcRetinopathy(String hcRetinopathy) {
        this.hcRetinopathy = hcRetinopathy;
    }

    public String getHcLvh() {
        return hcLvh;
    }

    public void setHcLvh(String hcLvh) {
        this.hcLvh = hcLvh;
    }

    public String getHcNeuropathy() {
        return hcNeuropathy;
    }

    public void setHcNeuropathy(String hcNeuropathy) {
        this.hcNeuropathy = hcNeuropathy;
    }

    public String getHcEf() {
        return hcEf;
    }

    public void setHcEf(String hcEf) {
        this.hcEf = hcEf;
    }

    public Float getCalcium() {
        return calcium;
    }

    public void setCalcium(Float calcium) {
        this.calcium = calcium;
    }

    public String getMaxStressTest() {
        return maxStressTest;
    }

    public void setMaxStressTest(String maxStressTest) {
        this.maxStressTest = maxStressTest;
    }

    public String getAssociatedDisease() {
        return associatedDisease;
    }

    public void setAssociatedDisease(String associatedDisease) {
        this.associatedDisease = associatedDisease;
    }

    public Boolean getOtHypertension() {
        return otHypertension;
    }

    public void setOtHypertension(Boolean otHypertension) {
        this.otHypertension = otHypertension;
    }

    public Integer getWaistCircumferenceCm() {
        return waistCircumferenceCm;
    }

    public void setWaistCircumferenceCm(Integer waistCircumferenceCm) {
        this.waistCircumferenceCm = waistCircumferenceCm;
    }

    public Integer getWaistCircumferenceIn() {
        return waistCircumferenceIn;
    }

    public void setWaistCircumferenceIn(Integer waistCircumferenceIn) {
        this.waistCircumferenceIn = waistCircumferenceIn;
    }

    public Float getWeightAtSurgeryKg() {
        return weightAtSurgeryKg;
    }

    public void setWeightAtSurgeryKg(Float weightAtSurgeryKg) {
        this.weightAtSurgeryKg = weightAtSurgeryKg;
    }

    public Float getWeightAtSurgeryPd() {
        return weightAtSurgeryPd;
    }

    public void setWeightAtSurgeryPd(Float weightAtSurgeryPd) {
        this.weightAtSurgeryPd = weightAtSurgeryPd;
    }

    public Integer getTimeSinceSurgery() {
        return timeSinceSurgery;
    }

    public void setTimeSinceSurgery(Integer timeSinceSurgery) {
        this.timeSinceSurgery = timeSinceSurgery;
    }

    public Integer getSteps() {
        return steps;
    }

    public void setSteps(Integer steps) {
        this.steps = steps;
    }

    public Boolean getCigarette() {
        return cigarette;
    }

    public void setCigarette(Boolean cigarette) {
        this.cigarette = cigarette;
    }

    public Boolean geteCigarette() {
        return eCigarette;
    }

    public void seteCigarette(Boolean eCigarette) {
        this.eCigarette = eCigarette;
    }

    public Boolean getCigar() {
        return cigar;
    }

    public void setCigar(Boolean cigar) {
        this.cigar = cigar;
    }

    public Boolean getPipe() {
        return pipe;
    }

    public void setPipe(Boolean pipe) {
        this.pipe = pipe;
    }

    public Boolean getOther() {
        return other;
    }

    public void setOther(Boolean other) {
        this.other = other;
    }

    public Integer getCigaretteNb() {
        return cigaretteNb;
    }

    public void setCigaretteNb(Integer cigaretteNb) {
        this.cigaretteNb = cigaretteNb;
    }

    public Integer getCigarNb() {
        return cigarNb;
    }

    public void setCigarNb(Integer cigarNb) {
        this.cigarNb = cigarNb;
    }
}
