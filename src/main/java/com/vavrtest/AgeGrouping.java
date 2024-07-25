package com.vavrtest;

import java.time.LocalDate;

public class AgeGrouping {

    public static void main(String[] args) {
        // 示例年龄
        int age = 11;

        // 获取对应的档位
        String ageGroup = getAgeGroup(age);

        // 打印结果
        System.out.println("年龄 " + age + " 属于档位: " + ageGroup);


        final LocalDate localDate = LocalDate.of(2024, 5, 21);
        System.out.println(localDate.plusDays(43));
    }

    public static String getAgeGroup(int age) {
        // 计算年龄段的起始年龄
        int startAge = (age / 10) * 10;

        // 创建年龄段的字符串表示
        return startAge + "";
    }
}

