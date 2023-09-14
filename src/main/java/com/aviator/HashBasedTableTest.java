package com.aviator;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;

import java.time.LocalDate;
import java.time.Period;
import java.util.Map;

public class HashBasedTableTest {
    public static void main(String[] args) {
        Table<Integer, String, Double> INSURANCE_ICD_MAP = HashBasedTable.create();


        INSURANCE_ICD_MAP.put(50,"jindou_v3",100.0);
        INSURANCE_ICD_MAP.put(36,"yilianzhong",110.0);
        INSURANCE_ICD_MAP.put(32,"lingtu_v2",113.0);
        INSURANCE_ICD_MAP.put(51,"haisheng_v2",112.0);


        final Map<String, Double> row = INSURANCE_ICD_MAP.row(10);


        System.out.println(row.keySet());

        final LocalDate clinicDate = LocalDate.parse("2021-09-23");
        final LocalDate dischDate = LocalDate.parse("2021-09-27");

        //相差天数
        final int days = Period.between(clinicDate, dischDate).getDays();

        final LocalDate now = LocalDate.now();
        //出院日期 至查询日期 相差天数
        final int dischDay = Period.between(dischDate, now).getDays();

        System.out.println(dischDay);

    }
}
