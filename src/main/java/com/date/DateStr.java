package com.date;

import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.StrUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DateStr {
    public static void main(String[] args) {

        System.out.println(Validator.isChineseName("雪克来提·扎克尔"));

        String camelCase = StrUtil.lowerFirst(StrUtil.toCamelCase("SpecialList_c"));

        System.out.println(StrUtil.toCamelCase("SpecialList_c"));
        System.out.println(camelCase);
        //status=0;serialNo=20220905102142464-EJB3lw-QGTNW-3254;reqSerialNo=100293426088;timestamp=1662344504;error=null;

        String serialNo = "20220905102142464";
        long timestamp = 1662344504L;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        final LocalDateTime startTime = parseLocalDateTimeFromString(serialNo);


        LocalDateTime endTime = Instant.ofEpochMilli(timestamp *1000).atZone(ZoneId.systemDefault()).toLocalDateTime();

        System.out.println("startTime:"+startTime.format(formatter));
        System.out.println("endTime:"+endTime.format(formatter));

        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM");
        final Month month = LocalDate.now().getMonth();

        System.out.println(LocalDate.now().format(formatter2));
        System.out.println(startTime.format(formatter2));

        LocalDate now = LocalDate.now();
        LocalDate date = LocalDate.parse("2021-11-30", DateTimeFormatter.ofPattern("yyyy-M-d"));
        System.out.println(date.getMonth());
        System.out.println(now.getYear() == date.getYear());
        System.out.println(now.getMonth().getValue() == date.getMonth().getValue());


        LocalDate publishDate = LocalDate.of(2024,2,10);

        System.out.println(publishDate.plusDays(10));
        System.out.println(publishDate.plusDays(20));


        LocalDateTime createDate = LocalDateTime.parse("2024-03-27 15:04:25", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println(LocalDateTime.now().isAfter(createDate.plusDays(30)));

        System.out.println(        LocalDate.of(2025,2,17).plusDays(100));
    }


    public static LocalDateTime parseLocalDateTimeFromString(String text) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                // 解析date+time
                .appendPattern("yyyyMMddHHmmss")
                // 解析毫秒数
                .appendValue(ChronoField.MILLI_OF_SECOND, 3)
                .toFormatter();
        final TemporalAccessor temporal = formatter.parse(text);
        return LocalDateTime.from(temporal);
    }
}
