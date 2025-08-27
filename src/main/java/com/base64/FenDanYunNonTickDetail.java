package com.base64;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class FenDanYunNonTickDetail {

    @JsonProperty("code")
    private String code;
    @JsonProperty("message")
    private String message;
    @JsonProperty("isZip")
    private String isZip;
    @JsonProperty("zipList")
    private String zipList;
    @JsonProperty("list")
    private List<ListDTO> list;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getIsZip() {
        return isZip;
    }

    public void setIsZip(String isZip) {
        this.isZip = isZip;
    }

    public String getZipList() {
        return zipList;
    }

    public void setZipList(String zipList) {
        this.zipList = zipList;
    }

    public List<ListDTO> getList() {
        return list;
    }

    public void setList(List<ListDTO> list) {
        this.list = list;
    }

    public static class ListDTO {
        @JsonProperty("itemRelatedCode")
        private String itemRelatedCode;
        @JsonProperty("itemRelatedName")
        private String itemRelatedName;
        @JsonProperty("code")
        private String code;
        @JsonProperty("name")
        private String name;
        @JsonProperty("std")
        private String std;
        @JsonProperty("num")
        private String num;
        @JsonProperty("unit")
        private String unit;
        @JsonProperty("amt")
        private String amt;
        @JsonProperty("remark")
        private String remark;

        public String getItemRelatedCode() {
            return itemRelatedCode;
        }

        public void setItemRelatedCode(String itemRelatedCode) {
            this.itemRelatedCode = itemRelatedCode;
        }

        public String getItemRelatedName() {
            return itemRelatedName;
        }

        public void setItemRelatedName(String itemRelatedName) {
            this.itemRelatedName = itemRelatedName;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getStd() {
            return std;
        }

        public void setStd(String std) {
            this.std = std;
        }

        public String getNum() {
            return num;
        }

        public void setNum(String num) {
            this.num = num;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public String getAmt() {
            return amt;
        }

        public void setAmt(String amt) {
            this.amt = amt;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }
}
