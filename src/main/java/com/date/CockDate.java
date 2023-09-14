package com.date;

import cn.hutool.core.util.RandomUtil;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.TemporalField;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;

public class CockDate {
    public static void main(String[] args) {



        LocalDate localDate = LocalDate.now();
        WeekFields weekFields = WeekFields.of(DayOfWeek.MONDAY,4);



        final LocalDate mondayDate = LocalDate.now().with(TemporalAdjusters.firstDayOfYear());


        System.out.println(mondayDate.format(DateTimeFormatter.ofPattern("yyyy")));
        System.out.println(mondayDate.minusYears(1).format(DateTimeFormatter.ofPattern("yyyy")));
        System.out.println(mondayDate.minusYears(2).format(DateTimeFormatter.ofPattern("yyyy")));


        List<String> l = new ArrayList<>();
        List<Integer> y1 = new ArrayList<>();
        List<Integer> y2 = new ArrayList<>();

        for (int i = 0; i <= 80; i++) {
            l.add(""+i);


            if (i<18){
                y1.add(0);
                y2.add(0);
            }else if (i >18 && i <= 35) {
                y1.add(RandomUtil.randomInt(100,500));
                y2.add(RandomUtil.randomInt(100,500));
            }else if (i >35 && i <= 60) {
                y1.add(RandomUtil.randomInt(100,300));
                y2.add(RandomUtil.randomInt(100,300));
            }else {
                y1.add(0);
                y2.add(0);
            }

        }


        System.out.println(y1);
        System.out.println(y2);
    }
}
