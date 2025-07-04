package com.threehigh;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.util.JacksonUtil;
import org.apache.commons.codec.digest.DigestUtils;

import javax.jws.Oneway;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VitaeExternalParam {

    @JsonPropertyDescription("年龄")
    private Integer age;

    @JsonPropertyDescription("性别 female:女性  male:男性")
    private String gender;

    @JsonPropertyDescription("保险期间 1-99，终身99")
    private Integer duration;

    @JsonPropertyDescription("评级类型为smoker_non_smoker或aggregate。评级类型为aggregate意味着烟草状况不包括在基本保费中。评级类型“smoker_non_smoker”意味着烟草状况包含在基本保费中。")
    private String rateType;

    @JsonPropertyDescription("体重kg 35~210")
    private Float weight;

    @JsonPropertyDescription("身高cm 130~220")
    private Float height;

    @JsonPropertyDescription("腰围cm 0~1000")
    private Integer waist;

    @JsonPropertyDescription("每天平均步数")
    private Integer steps;

    @JsonPropertyDescription("是否吸烟标识、 0-不吸烟，1-吸烟")
    private String smokerFlag;

    @JsonPropertyDescription("每天香烟数量")
    @JsonProperty("cigarette_nb")
    private Integer cigaretteNb;

    @JsonPropertyDescription("收缩压 - 第一个测量值。如果输入，则还需要systolicBp1参数")
    private Integer systolicBp1;

    @JsonPropertyDescription("舒张压 - 第一个测量值。如果输入，则还需要diastolicBp1参数")
    private Integer diastolicBp1;

    @JsonPropertyDescription("收缩压 - 第二个测量值。如果输入，则还需要 diastolicBp1、diastolicBp2 和 systolicBp1 参数")
    private Integer systolicBp2;

    @JsonPropertyDescription("舒张压 - 第二个测量值。如果输入，则还需要 diastolicBp1、systolicBp1 和 systolicBp2 参数")
    private Integer diastolicBp2;

    @JsonPropertyDescription("收缩压——第三个测量值。如果输入，则还需要 diastolicBp1、diastolicBp2、diastolicBp3、systolicBp1和systolicBp2参数")
    private Integer systolicBp3;

    @JsonPropertyDescription("舒张压——第三个测量值。如果输入，则还需要 diastolicBp1、diastolicBp2、systolicBp1、systolicBp2和systolicBp3参数")
    private Integer diastolicBp3;


    @JsonPropertyDescription("血压状态 : 正常:normal, 一期高血压:s1_ht, 二期高血压：s2_ht,血压高:bp_high, 未知:unknown,低血压_无症状:hypotension_asymp,低血压症状:hypotension_symp")
    private String bp;


    @JsonPropertyDescription("总胆固醇（mmol/L）范围 2.06~12.4")
    private Float chlMmolL;


    @JsonPropertyDescription("高密度脂蛋白（mmol/L）范围 0.52~6.5")
    @JsonProperty("hdl_mmol_l")
    private Float hdlMmolL;


    @JsonPropertyDescription("甘油三酯（mmol/L）范围0.44~12.41")
    private Float triglyMmolL;


    @JsonPropertyDescription("糖尿病诊断类型 - 无:none、妊娠期:gestational、1型:type1、2型:type2、糖尿病前期:gestational、受损空腹血糖:impaired_fasting_glucose ")
    @JsonProperty("diabetes_type")
    private String diabetesType;


    @JsonPropertyDescription("糖尿病确诊几年 0-100")
    @JsonProperty("diabetes_tsd")
    private Integer diabetesTsd;


    @JsonPropertyDescription("糖化血红蛋白百分比")
    private Float diabetesGlycoPrct;


    @JsonPropertyDescription("空腹血糖（mmol/L）")
    private Float diabetesFbgMmolL;


    @JsonPropertyDescription("如果糖化血红蛋白 的最后 3 次测量低于 7% 或 53 mmol/mol，请输入 1，否则选择 0。")
    private String diabetesLastst3glyco;


    @JsonPropertyDescription("近期（12 个月内）是否有心血管评估 (例如：负性压力测试、多普勒、冠状动脉造影、冠脉扫描等等).有请输入 1，否则选择 0。")
    private String diabetesRecentCv;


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

    public String getRateType() {
        return rateType;
    }

    public void setRateType(String rateType) {
        this.rateType = rateType;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getHeight() {
        return height;
    }

    public void setHeight(Float height) {
        this.height = height;
    }

    public Integer getWaist() {
        return waist;
    }

    public void setWaist(Integer waist) {
        this.waist = waist;
    }

    public Integer getSteps() {
        return steps;
    }

    public void setSteps(Integer steps) {
        this.steps = steps;
    }

    public String getSmokerFlag() {
        return smokerFlag;
    }

    public void setSmokerFlag(String smokerFlag) {
        this.smokerFlag = smokerFlag;
    }

    public Integer getCigaretteNb() {
        return cigaretteNb;
    }

    public void setCigaretteNb(Integer cigaretteNb) {
        this.cigaretteNb = cigaretteNb;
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

    public Float getChlMmolL() {
        return chlMmolL;
    }

    public void setChlMmolL(Float chlMmolL) {
        this.chlMmolL = chlMmolL;
    }

    public Float getHdlMmolL() {
        return hdlMmolL;
    }

    public void setHdlMmolL(Float hdlMmolL) {
        this.hdlMmolL = hdlMmolL;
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

    public Float getDiabetesGlycoPrct() {
        return diabetesGlycoPrct;
    }

    public void setDiabetesGlycoPrct(Float diabetesGlycoPrct) {
        this.diabetesGlycoPrct = diabetesGlycoPrct;
    }

    public Float getDiabetesFbgMmolL() {
        return diabetesFbgMmolL;
    }

    public void setDiabetesFbgMmolL(Float diabetesFbgMmolL) {
        this.diabetesFbgMmolL = diabetesFbgMmolL;
    }

    public String getDiabetesLastst3glyco() {
        return diabetesLastst3glyco;
    }

    public void setDiabetesLastst3glyco(String diabetesLastst3glyco) {
        this.diabetesLastst3glyco = diabetesLastst3glyco;
    }

    public String getDiabetesRecentCv() {
        return diabetesRecentCv;
    }

    public void setDiabetesRecentCv(String diabetesRecentCv) {
        this.diabetesRecentCv = diabetesRecentCv;
    }

    public static void main(String[] args) {
        VitaeExternalParam vitaeExternalParam = new VitaeExternalParam();
        vitaeExternalParam.setAge(20);
        vitaeExternalParam.setGender("male");
        vitaeExternalParam.setDuration(10);
        vitaeExternalParam.setRateType("aggregate");
        vitaeExternalParam.setWeight(70.0F);
        vitaeExternalParam.setHeight(180.0F);
        vitaeExternalParam.setSmokerFlag("1");
        vitaeExternalParam.setCigaretteNb(0);
        vitaeExternalParam.setSystolicBp1(150);
        vitaeExternalParam.setDiastolicBp1(70);
        vitaeExternalParam.setChlMmolL(3.20F);
        vitaeExternalParam.setHdlMmolL(0.70F);
        vitaeExternalParam.setTriglyMmolL(0.50F);
        vitaeExternalParam.setDiabetesType("none");
        vitaeExternalParam.setDiabetesTsd(0);
        vitaeExternalParam.setDiabetesGlycoPrct(0.20F);
        vitaeExternalParam.setDiabetesFbgMmolL(10.0F);

        Field[] fields = ReflectUtil.getFields(vitaeExternalParam.getClass());

        JSONObject jsonObject = new JSONObject();
        for (int i = 0; i < fields.length; i++) {
            String name = fields[i].getName();
            jsonObject.putOpt(name,ReflectUtil.getFieldValue(vitaeExternalParam,name));
        }

        jsonObject.putOpt("timestamp",System.currentTimeMillis());
        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (jsonObject.get(key) != null && StrUtil.isNotBlank(jsonObject.getStr((String) key)) && !"timestamp".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }


        String sKey = "9aLZfhEBtL7RfUq3FOVTJdyJIJ9a0yMI";
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(sKey);

        System.out.println(stringBuilder);
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(JacksonUtil.toJsonStrWithFormat(jsonObject));
    }


}
