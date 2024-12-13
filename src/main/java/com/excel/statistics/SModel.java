package com.excel.statistics;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class SModel {

    @JsonProperty("company_name")
    private String companyName;
    @JsonProperty("policy_type")
    private String policyType;
    @JsonProperty("policy_status")
    private String policyStatus;
    @JsonProperty("month")
    private String month;
    @JsonProperty("num")
    private Integer num;
}
