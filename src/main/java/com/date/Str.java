package com.date;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;
import org.apache.poi.ss.usermodel.DateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class Str {


    public static void main(String[] args) {

        Date javaDate= DateUtil.getJavaDate(44817);




        System.out.println(new SimpleDateFormat("yyyy/MM/dd").format(javaDate));


        final Map map = JacksonUtil.parseObject("{TKE3011:{status:0, riskScore:38.8996}}", Map.class);


        System.out.println(map);
    }

}
