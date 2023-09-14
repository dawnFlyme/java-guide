package com.baseLearning;

public class Day1 {
    public static void main(String[] args) {

        // 2^3 + 2^1
        int a = 0B1010;
        int b = 0B1100;

        //c = 0B1000
        int c = a & b;

        //d = 0B1110  8+4+2
        int d = a | b;

        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println("c=" + c);
        System.out.println("d=" + d);



    }
}
