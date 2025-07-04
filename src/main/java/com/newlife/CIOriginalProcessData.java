package com.newlife;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.util.JacksonUtil;

import java.util.Map;

@JsonInclude
public class CIOriginalProcessData {


    public static void main(String[] args) {
        CIOriginalProcessData ciOriginalProcessData = new CIOriginalProcessData();
        ciOriginalProcessData.setAgtEntry("1");
        ciOriginalProcessData.setAMT("10000");

        System.out.println(JacksonUtil.parseObject(ciOriginalProcessData,Map.class));
        System.out.println(JacksonUtil.toJsonStr(ciOriginalProcessData));
    }


    @JsonPropertyDescription("代理人入司次数")
    @JsonProperty("AGT_ENTRY")
    private String agtEntry;

    @JsonPropertyDescription("险种保额")
    @JsonProperty("AMT")
    private String AMT;



    public String getAgtEntry() {
        return agtEntry;
    }

    public void setAgtEntry(String agtEntry) {
        this.agtEntry = agtEntry;
    }


    public String getAMT() {
        return AMT;
    }

    public void setAMT(String AMT) {
        this.AMT = AMT;
    }
}
