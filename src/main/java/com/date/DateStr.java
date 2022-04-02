package com.date;

import java.util.ArrayList;
import java.util.List;

public class DateStr {
    public static void main(String[] args) {

        String limitDate = "2022-03-17";

        List<String> dataDate = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            dataDate.add(DateTimeUtil.convertStrToDate(limitDate).plusDays(-i).toString());
        }

        System.out.println(dataDate);
    }
}
