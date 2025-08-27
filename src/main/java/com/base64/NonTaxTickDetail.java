package com.base64;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.google.common.collect.Lists;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@JsonPropertyOrder({"fpdm", "fphm", "kprq", "pjje", "jym", "jshj", "tyshxydm", "skr", "jkr", "fhr", "pjmc", "skdw", "chflag", "fileUrl", "otherInfo", "otherCnInfo", "pjList", "ylsfList"})
public class NonTaxTickDetail implements Serializable {
    /**
     * 业务流水号
     * 医保类型
     * 医保编号
     * 医保统筹基金支付
     * 其他支付
     * 个人账户支付
     * 个人现金支付
     * 个人自付
     * 自付1
     * 自付2
     * 个人自费
     * 门诊号
     * 就诊日期
     * 医疗机构类型
     * 病历号
     * 住院号
     * 科别
     * 住院日期
     * 出院日期
     * 明细票据地址
     */
    public final static List<String> OTHER_INFO_KEYS = Lists.newArrayList("ywlsh",
            "yblx",
            "ybbh",
            "ybtcjjzf",
            "qtzf",
            "grzhzf",
            "grxjzf",
            "grzf",
            "zf1",
            "zf2",
            "grzfe",
            "mzh",
            "jzrq",
            "yljglx",
            "blh",
            "zyh",
            "zykb",
            "zysj",
            "cysj",
            "zyrq",
            "cyrq",
            "xb",
            "cysj");
    @JsonPropertyDescription("发票代码")
    @JsonProperty("fpdm")
    private String fpdm;
    @JsonPropertyDescription("发票号码")
    @JsonProperty("fphm")
    private String fphm;
    @JsonPropertyDescription("开票日期")
    @JsonProperty("kprq")
    private String kprq;
    @JsonPropertyDescription("票据金额")
    @JsonProperty("pjje")
    private String pjje;
    @JsonPropertyDescription("校验码")
    @JsonProperty("jym")
    private String jym;
    @JsonPropertyDescription("价税合计")
    @JsonProperty("jshj")
    private String jshj;
    @JsonPropertyDescription("统一社会信用代码")
    @JsonProperty("tyshxydm")
    private String tyshxydm;
    @JsonPropertyDescription("收款人")
    @JsonProperty("skr")
    private String skr;
    @JsonPropertyDescription("交款人")
    @JsonProperty("jkr")
    private String jkr;
    @JsonPropertyDescription("复核人")
    @JsonProperty("fhr")
    private String fhr;
    @JsonPropertyDescription("票据名称")
    @JsonProperty("pjmc")
    private String pjmc;
    @JsonPropertyDescription("收款单位")
    @JsonProperty("skdw")
    private String skdw;

    /**
     * 其他信息标识
     */
    @JsonPropertyDescription("冲红标识")
    @JsonProperty("chflag")
    private String chflag;

    @JsonPropertyDescription("版式文件地址")
    @JsonProperty("fileUrl")
    private String fileUrl;


    private Map<String, String> otherInfo = new HashMap<>();
    private Map<String, String> otherCnInfo = new HashMap<>();


    /**
     * 一级 医疗项收费
     */

    private List<NonTaxTickMedicalItem> ylsfList = Lists.newArrayList();


    /**
     * 票据明细 二级药品清单
     */
    private List<NonTaxTickDetailItem> pjList = Lists.newArrayList();


    public String getFpdm() {
        return fpdm;
    }

    public void setFpdm(String fpdm) {
        this.fpdm = fpdm;
    }

    public String getFphm() {
        return fphm;
    }

    public void setFphm(String fphm) {
        this.fphm = fphm;
    }

    public String getKprq() {
        return kprq;
    }

    public void setKprq(String kprq) {
        this.kprq = kprq;
    }

    public String getPjje() {
        return pjje;
    }

    public void setPjje(String pjje) {
        this.pjje = pjje;
    }

    public String getJym() {
        return jym;
    }

    public void setJym(String jym) {
        this.jym = jym;
    }

    public String getJshj() {
        return jshj;
    }

    public void setJshj(String jshj) {
        this.jshj = jshj;
    }

    public String getTyshxydm() {
        return tyshxydm;
    }

    public void setTyshxydm(String tyshxydm) {
        this.tyshxydm = tyshxydm;
    }

    public String getSkr() {
        return skr;
    }

    public void setSkr(String skr) {
        this.skr = skr;
    }

    public String getJkr() {
        return jkr;
    }

    public void setJkr(String jkr) {
        this.jkr = jkr;
    }

    public String getFhr() {
        return fhr;
    }

    public void setFhr(String fhr) {
        this.fhr = fhr;
    }

    public String getPjmc() {
        return pjmc;
    }

    public void setPjmc(String pjmc) {
        this.pjmc = pjmc;
    }

    public String getSkdw() {
        return skdw;
    }

    public void setSkdw(String skdw) {
        this.skdw = skdw;
    }

    public String getChflag() {
        return chflag;
    }

    public void setChflag(String chflag) {
        this.chflag = chflag;
    }


    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public Map<String, String> getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(Map<String, String> otherInfo) {
        this.otherInfo = otherInfo;
    }

    public List<NonTaxTickDetailItem> getPjList() {
        return pjList;
    }

    public void setPjList(List<NonTaxTickDetailItem> pjList) {
        this.pjList = pjList;
    }

    public List<NonTaxTickMedicalItem> getYlsfList() {
        return ylsfList;
    }

    public void setYlsfList(List<NonTaxTickMedicalItem> ylsfList) {
        this.ylsfList = ylsfList;
    }

    public Map<String, String> getOtherCnInfo() {
        return otherCnInfo;
    }

    public void setOtherCnInfo(Map<String, String> otherCnInfo) {
        this.otherCnInfo = otherCnInfo;
    }

    public static class NonTaxTickMedicalItem implements Serializable {
        @JsonPropertyDescription("收费明细项目名称")
        @JsonProperty("xmmc")
        private String xmmc;

        @JsonPropertyDescription("项目数量")
        @JsonProperty("sl")
        private String sl;

        @JsonPropertyDescription("总金额")
        @JsonProperty("je")
        private String je;

        @JsonPropertyDescription("数量单位")
        @JsonProperty("dw")
        private String dw;

        @JsonPropertyDescription("规格标准")
        @JsonProperty("ggbz")
        private String ggbz;

        @JsonPropertyDescription("备注")
        @JsonProperty("bz")
        private String bz;


        public String getXmmc() {
            return xmmc;
        }

        public void setXmmc(String xmmc) {
            this.xmmc = xmmc;
        }


        public String getSl() {
            return sl;
        }

        public void setSl(String sl) {
            this.sl = sl;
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
        public String getBz() {
            return bz;
        }

        public void setBz(String bz) {
            this.bz = bz;
        }

        public String getGgbz() {
            return ggbz;
        }

        public void setGgbz(String ggbz) {
            this.ggbz = ggbz;
        }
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
