package com.productname.test;

public class Company {
   private String appId;
   private String appKey;
   private String apiNo;
   private String env;

    public Company(){
    }

   public Company(String env){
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
