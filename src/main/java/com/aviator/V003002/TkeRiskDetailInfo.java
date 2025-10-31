package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.taiping.TkeRiskInfo;

import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeRiskDetailInfo extends TkeScoreInfo {

    @JsonProperty("riskInfo")
    private List<TkeRiskInfo> riskInfo;

    @JsonProperty("riskLevel")
    private String riskLevel;

    @JsonProperty("riskLabel")
    private String riskLabel;


    @JsonProperty("extraInfo")
    private ExtraInfo extraInfo;


    public TkeRiskDetailInfo() {
    }

    public TkeRiskDetailInfo(TkeScoreInfo scoreInfo, List<TkeRiskInfo> riskInfo) {
        this.riskInfo = riskInfo;
        this.setRiskScore(scoreInfo.getRiskScore());
        this.setHealthScore(scoreInfo.getHealthScore());
        this.setBehaviorScore(scoreInfo.getBehaviorScore());
        this.setFinancialScore(scoreInfo.getFinancialScore());
    }

    public TkeRiskDetailInfo(TkeScoreInfo scoreInfo, ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
        this.setRiskScore(scoreInfo.getRiskScore());
        this.setHealthScore(scoreInfo.getHealthScore());
        this.setBehaviorScore(scoreInfo.getBehaviorScore());
        this.setFinancialScore(scoreInfo.getFinancialScore());
    }

    public TkeRiskDetailInfo(TkeScoreInfo scoreInfo) {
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

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getRiskLabel() {
        return riskLabel;
    }

    public void setRiskLabel(String riskLabel) {
        this.riskLabel = riskLabel;
    }

    public ExtraInfo getExtraInfo() {
        return extraInfo;
    }

    public void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public static class ExtraInfo{
        @JsonProperty("residentCity")
        private String residentCity;

        public String getResidentCity() {
            return residentCity;
        }

        public void setResidentCity(String residentCity) {
            this.residentCity = residentCity;
        }
    }
}
