package com.fendan;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@NoArgsConstructor
@Data
public class PJData {

    @JsonProperty("fpdm")
    private String fpdm;
    @JsonProperty("fphm")
    private String fphm;
    @JsonProperty("kprq")
    private String kprq;
    @JsonProperty("pjje")
    private String pjje;
    @JsonProperty("jym")
    private String jym;
    @JsonProperty("jshj")
    private String jshj;
    @JsonProperty("tyshxydm")
    private String tyshxydm;
    @JsonProperty("skr")
    private String skr;
    @JsonProperty("jkr")
    private String jkr;
    @JsonProperty("fhr")
    private String fhr;
    @JsonProperty("pjmc")
    private String pjmc;
    @JsonProperty("skdw")
    private String skdw;
    @JsonProperty("chflag")
    private String chflag;
    @JsonProperty("otherCnInfo")
    private Map<String, String> otherCnInfo;
    @JsonProperty("pjList")
    private List<NonTaxTickDetailItem> pjList;
    @JsonProperty("ylsfList")
    private List<YlsfListDTO> ylsfList;

    @NoArgsConstructor
    @Data
    public static class YlsfListDTO {
        @JsonProperty("xmmc")
        private String xmmc;
        @JsonProperty("sl")
        private String sl;
        @JsonProperty("je")
        private String je;
        @JsonProperty("dw")
        private String dw;
        @JsonProperty("ggbz")
        private String ggbz;
        @JsonProperty("bz")
        private String bz;
    }

    public static class NonTaxTickDetailItem implements Serializable {
        @JsonPropertyDescription("二级分类项目名称")
        @JsonProperty("xmmc")
        private String xmmc;

        @JsonPropertyDescription("项目金额")
        @JsonProperty("je")
        private String je;

        @JsonPropertyDescription("项目单价")
        @JsonProperty("dj")
        private String dj;

        @JsonPropertyDescription("单位")
        @JsonProperty("dw")
        private String dw;

        @JsonPropertyDescription("数量")
        @JsonProperty("sl")
        private String sl;

        @JsonPropertyDescription("备注")
        @JsonProperty("bz")
        private String bz;


        public String getXmmc() {
            return xmmc;
        }

        public void setXmmc(String xmmc) {
            this.xmmc = xmmc;
        }


        public String getJe() {
            return je;
        }

        public void setJe(String je) {
            this.je = je;
        }

        public String getDw() {
            return dw;
        }

        public void setDw(String dw) {
            this.dw = dw;
        }

        public String getSl() {
            return sl;
        }

        public void setSl(String sl) {
            this.sl = sl;
        }

        public String getBz() {
            return bz;
        }

        public void setBz(String bz) {
            this.bz = bz;
        }


        public String getDj() {
            return dj;
        }

        public void setDj(String dj) {
            this.dj = dj;
        }
    }

}
