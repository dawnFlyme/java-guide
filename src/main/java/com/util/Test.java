package com.util;

import com.google.common.collect.ImmutableMap;

import java.util.Map;

public class Test {
    public static void main(String[] args) {

        final Map<String, Integer> a = ImmutableMap.of("a", 1);
        System.out.println(a.getClass().getName());
        System.out.println(a);
    }
}
