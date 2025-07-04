package com.util;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) {

        List<String> ss = Lists.newArrayList(null,"aaa","sdds","sasa");

        String maxScore = ss.stream().filter(StrUtil::isNotBlank).filter(NumberUtil::isNumber).max(Comparator.comparing(Double::parseDouble)).orElse("");


        Map<String,String> map = new HashMap<>();
        map.put("1","2");


        System.out.println(maxScore);
        System.out.println(map.getOrDefault(maxScore,""));
    }

    private static String getCurrentQuarter() {
        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int quarter = (month - 1) / 3 + 1;
        return now.getYear() + "-" +quarter;
    }
}
