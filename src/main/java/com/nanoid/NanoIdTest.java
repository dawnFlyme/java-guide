package com.nanoid;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import java.util.UUID;

public class NanoIdTest {

    public static void main(String[] args) {

        String id = NanoIdUtils.randomNanoId(); // "ku-qLNv1wDmIS5_EcT3j7"


        for (int i = 0; i < 10; i++) {
            System.out.println(NanoIdUtils.randomNanoId(NanoIdUtils.DEFAULT_NUMBER_GENERATOR,NanoIdUtils.DEFAULT_ALPHABET,16));
        }

    }

}
