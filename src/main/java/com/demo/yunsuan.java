package com.demo;

import com.google.common.collect.Lists;

import java.math.BigDecimal;
import java.util.List;

public class yunsuan {
    public static void main(String[] args) {


        String suffix = "00501";
        String str = "86.9";

        final BigDecimal bigDecimal = new BigDecimal(str);
        for (int i = 1; i <= 590; i++) {
            final BigDecimal bigDecimal1 = BigDecimal.valueOf(i).divide(new BigDecimal(10));
            final BigDecimal add = bigDecimal.add(bigDecimal1);

            System.out.println(add.toString() + suffix);
        }

    }
}
