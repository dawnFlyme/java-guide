package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;


/**
 * 风险信息
 * 京东安联自定义返回结果
 *
 * @author xiaofei**
 * {@code @date:} 2025/06/25 15:02
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeRiskJdInfo extends TkeRiskDetailInfo {
    @JsonPropertyDescription("是否慢性病人群")
    @JsonProperty("chronicDisFlag")
    private Integer chronicDisFlag;

    @JsonPropertyDescription("慢性病数量")
    @JsonProperty("chronicDisNum")
    private Integer chronicDisNum;

    @JsonPropertyDescription("是否财务行为高风险")
    @JsonProperty("financialBehaviorFlag")
    private Integer financialBehaviorFlag;

    @JsonPropertyDescription("财务行为高风险标签")
    @JsonProperty("financialBehaviorLabel")
    private String financialBehaviorLabel;

    @JsonPropertyDescription("是否职业高风险")
    @JsonProperty("highOccupRiskFlag")
    private Integer highOccupRiskFlag;

    @JsonPropertyDescription("高风险职业标签")
    @JsonProperty("highOccupRiskLabel")
    private String highOccupRiskLabel;


    public Integer getChronicDisFlag() {
        return chronicDisFlag;
    }

    public void setChronicDisFlag(Integer chronicDisFlag) {
        this.chronicDisFlag = chronicDisFlag;
    }

    public Integer getChronicDisNum() {
        return chronicDisNum;
    }

    public void setChronicDisNum(Integer chronicDisNum) {
        this.chronicDisNum = chronicDisNum;
    }

    public Integer getFinancialBehaviorFlag() {
        return financialBehaviorFlag;
    }

    public void setFinancialBehaviorFlag(Integer financialBehaviorFlag) {
        this.financialBehaviorFlag = financialBehaviorFlag;
    }

    public String getFinancialBehaviorLabel() {
        return financialBehaviorLabel;
    }

    public void setFinancialBehaviorLabel(String financialBehaviorLabel) {
        this.financialBehaviorLabel = financialBehaviorLabel;
    }

    public Integer getHighOccupRiskFlag() {
        return highOccupRiskFlag;
    }

    public void setHighOccupRiskFlag(Integer highOccupRiskFlag) {
        this.highOccupRiskFlag = highOccupRiskFlag;
    }

    public String getHighOccupRiskLabel() {
        return highOccupRiskLabel;
    }

    public void setHighOccupRiskLabel(String highOccupRiskLabel) {
        this.highOccupRiskLabel = highOccupRiskLabel;
    }
}
