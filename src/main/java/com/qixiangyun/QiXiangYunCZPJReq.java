package com.qixiangyun;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;

public class QiXiangYunCZPJReq implements Serializable {

    @JsonProperty("customReqId")
    private String customReqId;

    @JsonProperty("cyList")
    private List<QiXiangYunCZPJBusParam> cyList;

    public String getCustomReqId() {
        return customReqId;
    }

    public void setCustomReqId(String customReqId) {
        this.customReqId = customReqId;
    }

    public List<QiXiangYunCZPJBusParam> getCyList() {
        return cyList;
    }

    public void setCyList(List<QiXiangYunCZPJBusParam> cyList) {
        this.cyList = cyList;
    }
}
