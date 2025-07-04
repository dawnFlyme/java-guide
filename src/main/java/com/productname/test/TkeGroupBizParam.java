
package com.productname.test;

import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.JsonObject;
import lombok.Data;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;


@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class TkeGroupBizParam  {

    @JsonProperty("reqSerialNo")
    private String reqSerialNo;

    @JsonProperty("modelNumber")
    private String modelNumber;

    @JsonProperty("corpName")
    private String corpName;
    @JsonProperty("corpUsCreditCode")
    private String corpUsCreditCode;
    @JsonProperty("corpOwnerName")
    private String corpOwnerName;
    @JsonProperty("corpOwnerIdCard")
    private String corpOwnerIdCard;
    @JsonProperty("corpOwnerPhone")
    private String corpOwnerPhone;
    @JsonProperty("insureProvince")
    private Integer insureProvince;
    @JsonProperty("insureCity")
    private Integer insureCity;
    @JsonProperty("insuredNum")
    private Integer insuredNum;
    @JsonProperty("staffNum")
    private Integer staffNum;
    @JsonProperty("channelName")
    private String channelName;
    @JsonProperty("productName")
    private String productName;
    @JsonProperty("insurePremium")
    private Double insurePremium;
    @JsonProperty("insureDate")
    private String insureDate;
    @JsonProperty("industryType")
    private String industryType;
    @JsonProperty("authorAgreementUrl")
    private String authorAgreementUrl;
    @JsonProperty("insuredList")
    private List<JSONObject> insuredList;

}
