package com.vavrtest;

import static io.vavr.API.$;
import static io.vavr.API.Case;
import static io.vavr.API.Match;

public class MatchTest {
    public static void main(String[] args) {


        Double score = 44.1;
        final String option = Match(score).option(
                Case($(x -> x < 40), () -> "承保"),
                Case($(x -> x >= 50), () -> "拒保")
        ).getOrElse("无");

        System.out.println(option);
    }
}
