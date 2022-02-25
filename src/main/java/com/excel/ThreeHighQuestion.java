package com.excel;

import cn.hutool.core.util.IdUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ThreeHighQuestion {
    public static void main(String[] args) {


        ExcelReader reader = ExcelUtil.getReader(new File("C:\\Users\\Administrator\\Desktop\\三高问答审核终版【2022.2.18】.xlsx"), 0);


        List<QuestionDto> questionDtos = reader.readAll(QuestionDto.class);


        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


        String question = "INSERT INTO yxz_app_service.th_question(question_id,question_name, category_type, description, answer, type, insert_time, update_time)VALUES";
        String optionIn = "INSERT INTO yxz_app_service.th_question_options (question_id, option_id, option_val, option_label, sort_no, insert_time, update_time) VALUES";


        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder optionBuilder = new StringBuilder();

        //('','高血压诊断标准是收缩压和/或舒张压 ≥ 140/90mmHg', 2, '世界卫生组织新规定的高血压诊断标准是指在未使用降压药物的情况下，在医院测量的收缩压（高压）/舒张压（低压）≥140/90 mmHg', 'A', 'radio', '2021-11-22 15:19:40', '2021-11-22 15:19:40');


        for (int i = 0; i < 2; i++) {

            QuestionDto questionDto = questionDtos.get(i);

            String option = questionDto.getOption();

            String questionId = IdUtil.simpleUUID();

            Integer category = 1;

            if ("高血糖".equals(questionDto.getCategory())) {
                category = 1;
            } else if ("高血压".equals(questionDto.getCategory())) {
                category = 2;
            } else if ("高血脂".equals(questionDto.getCategory())) {
                category = 3;
            }

            stringBuilder.append("(")
                    .append("'").append(questionId).append("'").append(",")
                    .append("'").append(IdUtil.simpleUUID()).append("'").append(",")
                    .append(category).append(",")
                    .append("'").append(questionDto.getDesc()).append("'").append(",")
                    .append("'").append(questionDto.getAnswer()).append("'").append(",")
                    .append("'").append("radio").append("'").append(",")
                    .append("'").append(dateTimeFormatter.format(LocalDateTime.now())).append("'").append(",")
                    .append("'").append(dateTimeFormatter.format(LocalDateTime.now())).append("'")
                    .append("),")
                    .append("\n");

            //处理答案
            String optionStr = option.trim().replaceAll(" ", "").replaceAll("\n", "");

            int aIndex = optionStr.indexOf("A.");
            int bIndex = optionStr.indexOf("B.");


            String a = optionStr.substring(aIndex+2,bIndex);
            String b = optionStr.substring(bIndex+2);


            System.out.println("a:"+a);
            System.out.println("b:"+b);

            stringBuilder.append("(")
                    .append("'").append(questionId).append("'").append(",")
                    .append("'").append(questionDto.getQuestion()).append("'").append(",")
                    .append("'").append(questionDto.getQuestion()).append("'").append(",")
                    .append(category).append(",")
                    .append("'").append(questionDto.getDesc()).append("'").append(",")
                    .append("'").append(questionDto.getAnswer()).append("'").append(",")
                    .append("'").append("radio").append("'").append(",")
                    .append("'").append(dateTimeFormatter.format(LocalDateTime.now())).append("'").append(",")
                    .append("'").append(dateTimeFormatter.format(LocalDateTime.now())).append("'")
                    .append("),")
                    .append("\n");


        }

        System.out.println(stringBuilder);


    }
}
