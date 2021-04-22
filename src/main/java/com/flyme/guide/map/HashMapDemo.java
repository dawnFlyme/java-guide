package com.flyme.guide.map;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Flyme
 */
public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, String>  stringMap = new HashMap<>();
        stringMap.put("str","3");
        stringMap.put("str1","4");


        System.out.println(stringMap.toString());
    }
}
