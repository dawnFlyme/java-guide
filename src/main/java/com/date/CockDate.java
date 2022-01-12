package com.date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CockDate {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.of(2021, 12, 17,12,12);





        String insert = "INSERT INTO yxz_3h_clock.t_yxz_target_punch_clock (user_id, target_type, punch_clock_type, replace_clock_user_id, replace_clock_user_type, status, create_by, create_time, update_by, update_time, del_flag)\n" +
                "VALUES";

        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            LocalDateTime localDateTime = startDate.plusDays(i);
//            System.out.println(localDateTime.format(formatter));
            stringBuilder.append("('ef0c8e83327541e1b3737dce8fc869ca', 10, 2, '6d0330201dc149b2ac1de388b8a524c1', null, 1, '6d0330201dc149b2ac1de388b8a524c1', '").append(localDateTime.format(formatter)).append("', null, null, '0'),").append("\n");
//            stringBuilder.append("('8c73853ab2d9451d90a76c86a84dbebd', 1, null, 1, null, '8c73853ab2d9451d90a76c86a84dbebd', '").append(localDateTime.format(formatter)).append("', null, null)").append(",").append("\n");
        }

        System.out.println(stringBuilder);



    }
}
