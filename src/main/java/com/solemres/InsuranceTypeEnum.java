package com.solemres;

import cn.hutool.core.util.StrUtil;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum InsuranceTypeEnum {

    LIFE("life", "寿险"),
    CI("ci", "重大疾病"),
    PA("pa", "意外死亡"),
    MEDEX("medex", "住院");


    private String type;
    private String desc;

    InsuranceTypeEnum(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }


    public static InsuranceTypeEnum buildInsuranceTypeEnum(String type){
         if (StrUtil.isBlank(type)){
             return null;
         }
         return Arrays.stream(InsuranceTypeEnum.values()).filter(it -> it.getType().equals(type)).findFirst().orElse(null);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public static List<String> getDescList(){
        return Arrays.stream(InsuranceTypeEnum.values()).map(InsuranceTypeEnum::getDesc).collect(Collectors.toList());
    }
}
