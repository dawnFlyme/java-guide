
package com.datasource.jindou;

import com.fasterxml.jackson.annotation.JsonProperty;


public class DataV3 {

    @JsonProperty("name")
    private String name;
    @JsonProperty("indate")
    private String indate;
    @JsonProperty("sdate")
    private String sdate;
    @JsonProperty("icd")
    private String icd;
    @JsonProperty("fee")
    private Double fee;
    @JsonProperty("vtype")
    private String vtype;
    @JsonProperty("city")
    private String city;
    @JsonProperty("icdname")
    private String icdname;

    private String icdScore;

    public String getIcdScore() {
        return icdScore;
    }

    public void setIcdScore(String icdScore) {
        this.icdScore = icdScore;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndate() {
        return indate;
    }

    public void setIndate(String indate) {
        this.indate = indate;
    }

    public String getSdate() {
        return sdate;
    }

    public void setSdate(String sdate) {
        this.sdate = sdate;
    }

    public String getIcd() {
        return icd;
    }

    public void setIcd(String icd) {
        this.icd = icd;
    }

    public Double getFee() {
        return fee;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }

    public String getVtype() {
        return vtype;
    }

    public void setVtype(String vtype) {
        this.vtype = vtype;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getIcdname() {
        return icdname;
    }

    public void setIcdname(String icdname) {
        this.icdname = icdname;
    }
}
