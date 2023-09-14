package com.invoke;

import com.util.JacksonUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;



public class AtomicTest {
    public static void main(String[] args) {
        AtomicInteger atomicInteger = new AtomicInteger(1);

        System.out.println(atomicInteger.get());
        System.out.println(atomicInteger.getAndIncrement());
        System.out.println(atomicInteger.get());


        Map<String, String> params =new HashMap<>();

        params.put("lsh","1");
        params.put("area","12");
        params.put("certNum","13");
        params.put("name","14");
        params.put("queryDate",null);
        params.put("secretKey","16");

        TreeMap<String, String> sortedMap = new TreeMap<>(params);


        System.out.println(JacksonUtil.toJsonStr(sortedMap));

        final LocalDateTime now = LocalDateTime.now();


        System.out.println(now.toLocalDate());
        System.out.println(now.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss")));





    }
}
