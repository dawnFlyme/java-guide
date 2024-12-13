package com.vavrtest;

import cn.hutool.core.util.IdUtil;

class Cat extends Animal {

    public static void main(String[] args) {
        String diagnosticCode = "000";
        System.out.println(IdUtil.fastSimpleUUID());

        for (int i = 1; i <= 345; i++) {
            System.out.println(IdUtil.fastSimpleUUID());

        }
    }
    // 子类 Cat 的代码
}
