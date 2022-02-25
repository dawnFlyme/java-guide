package com.date;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CockDayDate {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.of(2021,10,26,16,17,49);


        //2021-10-01 16:17:49




        String insert = "INSERT INTO yxz_3h_clock.t_yxz_target_punch_clock (user_id, target_type, punch_clock_type, replace_clock_user_id, replace_clock_user_type, status, create_by, create_time, update_by, update_time, del_flag)\n" +
                "VALUES";

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i < 25; i++) {
            LocalDateTime localDateTime = startDate.plusDays(i);
//            System.out.println(localDateTime.format(formatter));
             stringBuilder.append("('e92309d0927c4b4391274a7b8c9783d4', 2, '16c1b329eae041b5809c372de8a3baff', 2, null, '16c1b329eae041b5809c372de8a3baff', '").append(localDateTime.format(formatter)).append("', null, null),").append("\n");

        }

        System.out.println(stringBuilder);



    }
}
