package com.excel;


public class QuestionDto {

    private String category;
    private String tag;
    private String operator;
    private String question;
    private String option;
    private String answer;
    private String desc;


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "QuestionDto{" +
                "category=" + category +
                ", tag='" + tag + '\'' +
                ", operator='" + operator + '\'' +
                ", question='" + question + '\'' +
                ", option='" + option + '\'' +
                ", answer='" + answer + '\'' +
                ", desc='" + desc + '\'' +
                '}';
    }
}
