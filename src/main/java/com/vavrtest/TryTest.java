package com.vavrtest;

import io.vavr.control.Try;

import static io.vavr.API.$;
import static io.vavr.API.Case;
import static io.vavr.API.Match;
import static io.vavr.API.Try;

public class TryTest {
    public static void main(String[] args) {


        final Try<Integer> of = Try.of(() -> {
            int a = 1 / 0;
            return a;
        });



    }
}
