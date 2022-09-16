package com.date;

import cn.hutool.core.util.RandomUtil;

import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HealthDataBuild {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.of(2022,7,21,23,59,50);
        LocalDateTime now = startDate;


        //2021-10-01 16:17:49

        String userId = "7ef7d72a4d9e4ac2a72e3d7fc8d3dd91";
        String bindId = "8fa177d75e364b4cb5b7148a252061dc";

//        String userId = "50dafa67fe6e4aaf940f198d6f4a65a5";
//        String bindId = "ba3ebf7f51d04d93bf89d70954ce865c";



        String insert = "INSERT INTO yxz_app_service.log_user_move_data (binding_id,user_id,data_timestamp,data_date,equipment_type,insert_time,step,active_calorie,distance,age_reduction,suggestion_move_goal,max_move_goal,lock_state) VALUES\n";

        StringBuilder stringBuilder = new StringBuilder(insert);
        for (int i = 1; i <= 60; i++) {
             stringBuilder.append("('"+bindId+"','"+userId+"',")
            .append("'"+startDate.format(formatter)+"',")
            .append("'"+startDate.toLocalDate()+"',")
            .append("'1',")
            .append("'"+LocalDateTime.now().format(formatter)+"',")
            .append(RandomUtil.randomInt(3000,7000)).append(",")
            .append(RandomUtil.randomDouble(60,120,2, RoundingMode.HALF_UP)).append(",")
            .append(RandomUtil.randomDouble(300.50,500,2, RoundingMode.HALF_UP)).append(",")
            .append(RandomUtil.randomInt(30,60)).append(",")
            .append(5800).append(",")
            .append(22000).append(",")
            .append(0).append(")").append(",")
             .append("\n");
             startDate = now.plusDays(-i);

        }

        System.out.println(stringBuilder);



    }
}
