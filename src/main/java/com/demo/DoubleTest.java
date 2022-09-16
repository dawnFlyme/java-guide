package com.demo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class DoubleTest {


    public static void main(String[] args) {

        double d = 0.0;
        double d2 = 63.889799999999994;


        System.out.println(BigDecimal.valueOf(d).setScale(4, RoundingMode.HALF_UP).doubleValue());
        System.out.println(BigDecimal.valueOf(d2).setScale(4, RoundingMode.HALF_UP).doubleValue());


        String str = "policy#yikang";


        Map<String, Object> outMap = new HashMap<String, Object>();


        outMap.put("policy#yikang_v2",1);
        outMap.put("policy#haisheng_v2",2);
        outMap.put("policy#tongdun_v2",3);

        outMap.put("insured#yikang_v2",4);
        outMap.put("insured#haisheng_v2",5);
        outMap.put("insured#tongdun_v2",6);


        for (String dsKey : outMap.keySet()) {
            final String[] split = dsKey.split("#");

            String prefix= split[0];
            String ds= split[1];



        }
        Map< String,Object> newMap = new HashMap<>();

        outMap.keySet().stream().filter(dsKey -> dsKey.startsWith("policy")).forEach(key -> newMap.put(key.split("#")[1],outMap.get(key)));


        System.out.println(newMap.toString());
    }


}
