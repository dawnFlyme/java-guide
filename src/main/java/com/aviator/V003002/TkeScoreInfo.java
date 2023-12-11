package com.aviator.V003002;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.Lists;

import java.util.Comparator;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class TkeScoreInfo extends TkeCompositeScore {

    @JsonProperty("riskScore")
    private Double riskScore;


    public Double getRiskScore() {
        if (riskScore == null) {
            final Double healthScore = this.getHealthScore();
            final Double financialScore = this.getFinancialScore();
            final Double behaviorScore = this.getBehaviorScore();
            if (healthScore != null && financialScore != null && behaviorScore != null) {
                return Lists.newArrayList(healthScore, financialScore, behaviorScore)
                        .stream().max(Comparator.comparing(x -> x)).orElse(null);
            }
        }
        return riskScore;
    }

    public void setRiskScore(Double riskScore) {
        this.riskScore = CalcUtil.handleOver100(riskScore);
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
