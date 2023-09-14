package com.aviator;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.util.HashMap;
import java.util.Map;

public class V004002_Test {
    public static void main(String[] args) {



        String ci_v001002 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003003\\pa_v003005.av", "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();
        Map<String, Object> bairong_v2 = new HashMap<>();
        Map<String, Object> yikang_v2 = new HashMap<>();

        /**
         *
         * {"bairong_v2":{"id_check_result":"1","bfscoreintegrated":"0"},"yikang_v2":{"icdScore":"","frequencyScore":"","costScore":""}}
         *
         */

        yikang_v2.put("icdScore","");
        yikang_v2.put("frequencyScore","");
        yikang_v2.put("costScore","");
        bairong_v2.put("id_check_result","1");
        bairong_v2.put("bfscoreintegrated","0");


        params.put("yikang_v2",yikang_v2);
        params.put("bairong_v2",bairong_v2);
        Expression compile1 = AviatorEvaluator.compile(ci_v001002);
        Object execute1 = compile1.execute(params);
        System.out.println("av:" + execute1);


    }
}
