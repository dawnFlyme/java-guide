package com.dsjson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.util.JacksonUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class JSONParse {
    static String jsonString = "[{\"operator\":\"AND\",\"conditions\":[{\"question_id\":\"D1\",\"answer_option_val\":\"2\"}],\"next_question_id\":\"D8\"},{\"operator\":\"AND\",\"conditions\":[{\"question_id\":\"D1\",\"answer_option_val\":\"1\"},{\"question_id\":\"S0\",\"answer_option_val\":\"1\"}],\"next_question_id\":\"Z1A\"},{\"operator\":\"AND\",\"conditions\":[{\"question_id\":\"D1\",\"answer_option_val\":\"1\"},{\"question_id\":\"S0\",\"answer_option_val\":\"2\"}],\"next_question_id\":\"Z1C\"}]";

    public static void main(String[] args) {
        final List<SurveyJumpLogic> jumpLogicList = JacksonUtil.parseList(jsonString, SurveyJumpLogic.class);
        System.out.println(jumpLogicList);

        final HashMap<String, String> answers = new HashMap<>();
        answers.put("D1", "1");
        answers.put("S0", "2");

        for (SurveyJumpLogic surveyJumpLogic : jumpLogicList) {
            boolean match;
            //第一层条件运算符
            String operator = surveyJumpLogic.getOperator();
            List<SurveyJumpLogic.ConditionsDTO> conditions = surveyJumpLogic.getConditions();

            List<Boolean> conditionMatchList = new ArrayList<>();
            for (SurveyJumpLogic.ConditionsDTO condition : conditions) {
                final List<SurveyJumpLogic.ConditionsDTO> conditions2 = condition.getConditions();
                if (conditions2 != null && !conditions2.isEmpty()){
                    //第二层条件运算符
                    String operator2 = condition.getOperator();
                    boolean conditionMatch = "AND".equals(operator2);
                    for (SurveyJumpLogic.ConditionsDTO subCondition : conditions2) {
                        String questionId = subCondition.getQuestionId();
                        String answerOptionVal = subCondition.getAnswerOptionVal();
                        if ("OR".equals(operator2)) {
                            conditionMatch |= answerOptionVal.equals(answers.get(questionId));
                        } else {
                            conditionMatch &= answerOptionVal.equals(answers.get(questionId));
                        }
                    }
                    conditionMatchList.add(conditionMatch);
                }else {
                    final String questionId = condition.getQuestionId();
                    String answerOptionVal = condition.getAnswerOptionVal();
                    conditionMatchList.add(answerOptionVal.equals(answers.get(questionId)));
                }
            }

            System.out.println(conditionMatchList);
            if ("OR".equals(operator)) {
                match = conditionMatchList.stream().anyMatch(Boolean::booleanValue);
            } else {
                match = conditionMatchList.stream().allMatch(Boolean::booleanValue);
            }
            if (match) {
                final String nextQuestionId = surveyJumpLogic.getNextQuestionId();
                System.out.println("Next question id: " + nextQuestionId);
                break;
            }
        }
    }

    @Data
    public static class SurveyJumpLogic {


        @JsonProperty("operator")
        private String operator;
        @JsonProperty("conditions")
        private List<ConditionsDTO> conditions;
        @JsonProperty("next_question_id")
        private String nextQuestionId;

        @NoArgsConstructor
        @Data
        public static class ConditionsDTO {
            @JsonProperty("operator")
            private String operator;
            @JsonProperty("conditions")
            private List<SurveyJumpLogic.ConditionsDTO> conditions;
            @JsonProperty("question_id")
            private String questionId;
            @JsonProperty("answer_option_val")
            private String answerOptionVal;
        }
    }


}
