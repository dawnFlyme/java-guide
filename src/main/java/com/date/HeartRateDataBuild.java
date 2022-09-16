package com.date;

import cn.hutool.core.util.RandomUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HeartRateDataBuild {
    public static void main(String[] args) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime now = startDate;


        //2021-10-01 16:17:49

//        String userId = "7ef7d72a4d9e4ac2a72e3d7fc8d3dd91";
//        String bindId = "8fa177d75e364b4cb5b7148a252061dc";
//
                String userId = "50dafa67fe6e4aaf940f198d6f4a65a5";
        String bindId = "ba3ebf7f51d04d93bf89d70954ce865c";





        String insert = "INSERT INTO yxz_app_service.log_user_heart_data (binding_id,user_id,data_timestamp,data_date,equipment_type,insert_time,resting_heart_rate,max_heart_rate,min_heart_rate) VALUES\n";

        StringBuilder stringBuilder = new StringBuilder(insert);
        for (int i = 1; i <= 60; i++) {
            stringBuilder.append("('"+bindId+"','"+userId+"',")
            .append("'"+startDate.format(formatter)+"',")
            .append("'"+startDate.toLocalDate()+"',")
            .append("'1',")
            .append("'"+startDate.format(formatter)+"',")
            .append(RandomUtil.randomInt(58,70)).append(",")
            .append("null,")
            .append("null")
            .append(")").append(",")
             .append("\n");
             startDate = now.plusDays(-i);

        }

        System.out.println(stringBuilder);



    }
}
