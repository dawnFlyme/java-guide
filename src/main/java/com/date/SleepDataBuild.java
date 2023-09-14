package com.date;

import cn.hutool.core.util.RandomUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepDataBuild {
    public static void main(String[] args) {


        LocalDate date = LocalDate.of(2023, 3, 23);
        LocalDate today = LocalDate.now();

        final LocalDate localDate = today.minusWeeks(1);
        if (date.isAfter(today.minusDays(8)) && date.isBefore(today)) {
            System.out.println("The date is within the past 7 days.");
        } else {
            System.out.println("The date is not within the past 7 days.");
        }




    }
}
