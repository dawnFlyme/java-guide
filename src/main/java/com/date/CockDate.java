package com.date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CockDate {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.of(2022,3,24,11,11,11);
        LocalDateTime now = startDate;


        //2021-10-01 16:17:49




        String insert = "INSERT INTO yxz_3h_clock.t_yxz_target_punch_clock (user_id, target_type, punch_clock_type, replace_clock_user_id, replace_clock_user_type, status, create_by, create_time, update_by, update_time, del_flag)\n" +
                "VALUES";

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 150; i++) {
//            System.out.println(localDateTime.format(formatter));
//            stringBuilder.append("('e92309d0927c4b4391274a7b8c9783d4', 10, 2, '16c1b329eae041b5809c372de8a3baff', null, 1, '16c1b329eae041b5809c372de8a3baff', '").append(localDateTime.format(formatter)).append("', null, null, '0'),").append("\n");
             stringBuilder.append("('71006780bd84459c9dfa5dfe6a3cb211', 1, null, 1, null, '71006780bd84459c9dfa5dfe6a3cb211', '").append(startDate.format(formatter)).append("', null, null)").append(",").append("\n");
             startDate = now.plusDays(-i);

        }

        System.out.println(stringBuilder);



    }
}
