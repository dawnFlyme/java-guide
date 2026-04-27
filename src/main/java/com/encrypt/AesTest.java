package com.encrypt;

import cn.hutool.core.codec.Base64Decoder;

import javax.xml.bind.DatatypeConverter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Random;

public class AesTest {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.out.println(buildFzSyncCompanySql("IAljTHZvqCrcpsII", "2026-03-12", "2026-04-13"));

    }

    /**
     * 随机生成由数字、字母组成的N位验证码
     *
     * @return 返回一个字符串
     */
    public static String getCode(int n) {
        char arr[] = new char[n];
        int i = 0;
        while (i < n) {
            char ch = (char) (int) (Math.random() * 124);
            if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' || ch >= '0' && ch <= '9') {
                arr[i++] = ch;
            }
        }
        //将数组转为字符串
        return new String(arr);
    }

    public static String buildFzSyncCompanySql(String appIdIn, String startDate, String endDate) {
        String sql = "INSERT INTO log_fz_api_call  SELECT  *  FROM log_api_call where\n" +
                "app_id in (" + appIdIn + ") and api_type_name !='理赔' and to_char(create_date,'YYYY-MM-DD') between  '" + startDate + "' and '" + endDate + "' or (app_id ='IAljTHZvqCrcpsII' and to_char(create_date,'YYYY-MM-DD') between  '" + startDate + "' and '" + endDate + "' and api_type_name !='理赔'   and product_code in ('40378','43105','43101','44002','46289','47498','50377'))\n" +
                "ON CONFLICT(serial_no,api_no) DO NOTHING;";
         return sql;
    }

}
