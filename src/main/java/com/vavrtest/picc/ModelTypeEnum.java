package com.vavrtest.picc;

import lombok.Getter;

@Getter
public enum ModelTypeEnum {
    CI("1", "重疾模型"),
    MEDEX("2", "医疗模型"),
    PA("3", "意外模型"),
    LIFE("4", "寿险模型"),
    ;


    private String type;
    private String desc;

    ModelTypeEnum(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

