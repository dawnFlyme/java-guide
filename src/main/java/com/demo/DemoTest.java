package com.demo;

import cn.hutool.core.util.IdUtil;

import java.security.SecureRandom;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class DemoTest {
    public static void main(String[] args) {

        Random random = new SecureRandom();

        for (int i = 0; i < 10; i++) {

            int nextInt = random.nextInt(1);

            System.out.println(nextInt);
        }





    }
}
