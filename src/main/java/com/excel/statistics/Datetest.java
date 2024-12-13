package com.excel.statistics;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

public class Datetest {
    public static void main(String[] args) {
        final DateTime parse = DateUtil.parse("2023-09", "yyyy-MM");
        System.out.println(parse);
    }
}
