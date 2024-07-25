package com.vavrtest;

class Cat extends Animal {

    public static void main(String[] args) {
        String diagnosticCode = "000";

        System.out.println(diagnosticCode.matches("[A-Za-z].*"));
    }
    // 子类 Cat 的代码
}
