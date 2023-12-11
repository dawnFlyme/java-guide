package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeCompositeScore {
    private Double healthScore;
    private Double financialScore;
    private Double behaviorScore;


    public Double getHealthScore() {
        return healthScore;
    }

    public void setHealthScore(Double healthScore) {
        this.healthScore = CalcUtil.handleOver100(healthScore);
    }

    public Double getFinancialScore() {
        return financialScore;
    }

    public void setFinancialScore(Double financialScore) {
        this.financialScore = CalcUtil.handleOver100(financialScore);
    }

    public Double getBehaviorScore() {
        return behaviorScore;
    }

    public void setBehaviorScore(Double behaviorScore) {
        this.behaviorScore = CalcUtil.handleOver100(behaviorScore);
    }

    @Override
    public String toString() {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        try {
            return mapper.writeValueAsString(this);
        } catch (Exception e) {
            return null;
        }
    }
}
