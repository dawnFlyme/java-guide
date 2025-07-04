package com.datasource.chechen;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CheChenReqParam {


    @JsonProperty("user")
    private String user;
    @JsonProperty("params")
    private String params;
    @JsonProperty("sign")
    private String sign;

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getParams() {
        return params;
    }

    public void setParams(String params) {
        this.params = params;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }
}
