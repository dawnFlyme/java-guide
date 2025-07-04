package com.qixiangyun;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class QiXiangYunCZPJBusParam implements Serializable {

    @JsonProperty("fpdm")
    private String fpdm;
    @JsonProperty("fphm")
    private String fphm;
    @JsonProperty("kprq")
    private String kprq;
    @JsonProperty("je")
    private String je;
    @JsonProperty("jym")
    private String jym;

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

    public String getJe() {
        return je;
    }

    public void setJe(String je) {
        this.je = je;
    }

    public String getJym() {
        return jym;
    }

    public void setJym(String jym) {
        this.jym = jym;
    }
}
