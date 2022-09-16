package com.nanoid;

import cn.hutool.core.util.IdUtil;
import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import java.security.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

public class NanoIdTest {

    public static void main(String[] args) {

        String id = NanoIdUtils.randomNanoId(); // "ku-qLNv1wDmIS5_EcT3j7"


        for (int i = 0; i < 10; i++) {
            System.out.println(IdUtil.simpleUUID());

            System.out.println(NanoIdUtils.randomNanoId(NanoIdUtils.DEFAULT_NUMBER_GENERATOR,NanoIdUtils.DEFAULT_ALPHABET,32));
        }



    }

}
