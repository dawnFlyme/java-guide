package com.threehigh;

import com.date.DateTimeUtil;

import java.time.LocalDateTime;

public class TestCase {

    public static void main(String[] args) {



//        LocalDateTime now = LocalDateTime.now().plusDays(1);
        LocalDateTime now = LocalDateTime.now();


//        LocalDateTime finishTime = now.minusDays(30);
        LocalDateTime finishTime = now;

         challengeSet(finishTime);

    }


    private static void challengeSet(LocalDateTime curr) {
        //成功失败
        boolean challengeFlag  = false;
        int challengeDays = 7;


        String userId = "9b834b249880453ebeff78ef177dae84";

        LocalDateTime  nowTime  = curr;


        System.out.println("DELETE FROM yxz_app_service.user_onsite_message_detail where receiver_id  = '"+userId+"';\n");
        System.out.println("DELETE FROM yxz_3h_clock.t_yxz_challenge_record where user_id  = '"+userId+"';\n" +
                "\n" +
                "DELETE FROM yxz_3h_clock.t_yxz_day_punch_clock where user_id  = '"+userId+"';");


        //七天挑战记录

        //1.设置激活时间
        LocalDateTime startTime = nowTime.minusDays(challengeDays);
        String sql1 = "update yxz_3h_clock.t_yxz_user_info set start_time = '"+ formatter(startTime) +"' where user_id = '"+userId+"';";
        System.out.println(sql1);

        //2.设置开始挑战
        LocalDateTime challengeTime = startTime.plusDays(1);
        String sql2 = "INSERT INTO yxz_3h_clock.t_yxz_challenge_record (user_id,challenge_days,start_time,end_time,challenge_status,succ_time,receive_end_time,del_flag,create_by,create_time,update_by,update_time) VALUES\n" +
                "\t ('"+userId+"',"+challengeDays+",'"+formatter(challengeTime)+"','"+formatter(nowTime)+"',1,NULL,NULL,'0',NULL,NULL,NULL,NULL);";
        System.out.println(sql2);

        //设置打卡天数

        String insert =
                "INSERT INTO yxz_3h_clock.t_yxz_day_punch_clock (user_id,punch_clock_type,supervise_user_id,cumulative_days,status,create_by,create_time,update_by,update_time)\n"+
                        "VALUES";


        LocalDateTime now = nowTime;
        StringBuilder stringBuilder = new StringBuilder();
        if (!challengeFlag){
            challengeDays = challengeDays - 2;
        }
        for (int i = 1; i <= challengeDays; i++) {
            if (i == challengeDays){
                stringBuilder.append("('"+userId+"', 1, null, 1, null, '"+userId+"', '").append(formatter(nowTime)).append("', null, null)").append(";").append("\n");
            }else{
                stringBuilder.append("('"+userId+"', 1, null, 1, null, '"+userId+"', '").append(formatter(nowTime)).append("', null, null)").append(",").append("\n");
            }

            nowTime = now.plusDays(-i);
        }

        String sql3 =insert + stringBuilder;

        System.out.println(sql3);

        //设置成功时间
        if (challengeFlag){
            String sql4 = "update yxz_3h_clock.t_yxz_challenge_record set succ_time = '"+ formatter(curr) +"' where user_id = '"+userId+"';";
            System.out.println(sql4);
        }else {
            String sql4 = "update yxz_3h_clock.t_yxz_challenge_record set succ_time =  null where user_id = '"+userId+"';";
            System.out.println(sql4);
        }
    }


    public static String formatter(LocalDateTime time){
        return DateTimeUtil.convertLocalDateTimeToString(time,DateTimeUtil.DATETIME_FORMATTER);
    }

}
