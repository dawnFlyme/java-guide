package com.productname.test;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Company {
    @JsonProperty("name_cn_all")
    private String companyName;

    @JsonProperty("app_id")
    private String appId;

    @JsonProperty("app_secret_key")
    private String appKey;

    private String apiNo = "A001001";
    private String env;

    public Company() {
    }

    public Company(String env) {
        this.env = env;
    }

    public String getAppId() {
        return appId;
    }

    public Company setAppId(String appId) {
        this.appId = appId;
        return this;
    }

    public String getAppKey() {
        return appKey;
    }

    public Company setAppKey(String appKey) {
        this.appKey = appKey;
        return this;
    }

    public String getApiNo() {
        return apiNo;
    }

    public Company setApiNo(String apiNo) {
        this.apiNo = apiNo;
        return this;
    }


    public String getEnv() {
        return env;
    }

    public Company setEnv(String env) {
        this.env = env;
        return this;
    }
}
