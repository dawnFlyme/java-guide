package com.date;

import cn.hutool.core.util.RandomUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepDataBuild {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime now = startDate;


        //2021-10-01 16:17:49

        String userId = "7ef7d72a4d9e4ac2a72e3d7fc8d3dd91";
        String bindId = "8fa177d75e364b4cb5b7148a252061dc";




        String insert = "INSERT INTO yxz_app_service.log_user_sleep_data (binding_id,user_id,data_timestamp,data_date,equipment_type,insert_time,deep_sleep_hour,light_sleep_hour,rem_sleep_hour,sleep_hour) VALUES\n";

        StringBuilder stringBuilder = new StringBuilder(insert);
        for (int i = 1; i <= 60; i++) {
            stringBuilder.append("('"+bindId+"','"+userId+"',")
            .append("'"+startDate.format(formatter)+"',")
            .append("'"+startDate.toLocalDate()+"',")
            .append("'1',")
            .append("'"+startDate.format(formatter)+"',")
            .append("null,")
            .append("null,")
            .append("null,")
            .append(BigDecimal.valueOf(RandomUtil.randomDouble(4.3,8.5)).setScale(2,BigDecimal.ROUND_FLOOR))
            .append(")").append(",")
             .append("\n");
             startDate = now.plusDays(-i);

        }

        System.out.println(stringBuilder);



    }
}
