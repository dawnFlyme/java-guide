package com.vavrtest;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

public class icbcCiMapp {

    public static void main(String[] args) {

        List<IcbcModel> icbcModels = ExcelUtil.getReader("/Users/xiaofei.zhang/Downloads/疾病基础分.xlsx").readAll(IcbcModel.class);

        List<IcbcModel2> icbcModels2 = new ArrayList<>();
        for (IcbcModel icbcModel : icbcModels) {

            String score = icbcModel.getScore();

            String originalRange = icbcModel.getOriginalRange();

            String suggestRange = icbcModel.getSuggestRange();

            String range = StrUtil.isBlank(suggestRange) ? originalRange : suggestRange;

            String[] split = range.split("-");

            String min = split[0];
            String max = split[1];


            int nextInt = RandomUtil.getRandom().nextInt(Integer.parseInt(min), Integer.parseInt(max));

            System.out.println(min + "-" + max + ":" + nextInt);


            IcbcModel2 icbcModel2 = new IcbcModel2();
            icbcModel2.setICD(icbcModel.getICD());
            icbcModel2.setScore(score);
            icbcModel2.setScore2(String.valueOf(nextInt));
            icbcModels2.add(icbcModel2);
        }


        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/疾病基础分2.xlsx");
        writer.write(icbcModels2);
        writer.close();
    }



    @Data
    public static class IcbcModel {
        private String ICD;
        private String score;
        private String originalRange;
        private String suggestRange;
    }


    @Data
    public static class IcbcModel2 {
        private String ICD;
        private String score;
        private String score2;
    }
}
