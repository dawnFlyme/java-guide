package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.taiping.TkeRiskInfo;

import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeRiskDetailInfo extends TkeScoreInfo {

    @JsonProperty("riskInfo")
    private List<TkeRiskInfo> riskInfo;

    public TkeRiskDetailInfo() {
    }

    public TkeRiskDetailInfo(TkeScoreInfo scoreInfo, List<TkeRiskInfo> riskInfo) {
        this.riskInfo = riskInfo;
        this.setRiskScore(scoreInfo.getRiskScore());
        this.setHealthScore(scoreInfo.getHealthScore());
        this.setBehaviorScore(scoreInfo.getBehaviorScore());
        this.setFinancialScore(scoreInfo.getFinancialScore());
    }

    public List<TkeRiskInfo> getRiskInfo() {
        return riskInfo;
    }

    public void setRiskInfo(List<TkeRiskInfo> riskInfo) {
        this.riskInfo = riskInfo;
    }
}
