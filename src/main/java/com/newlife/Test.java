package com.newlife;

import cn.hutool.core.util.NumberUtil;

public class Test {
    public static void main(String[] args) {
        String percent = NumberUtil.formatPercent(Double.parseDouble("0.456"), 2);
        System.out.println(percent);

    }
}
