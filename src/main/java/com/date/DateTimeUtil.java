package com.date;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.Date;

public class DateTimeUtil {

    private DateTimeUtil() {
    }

    public static final String DATETIME_FORMATTER = "yyyy-MM-dd HH:mm:ss";

    public static final String DATE_FORMATTER = "yyyy-MM-dd";

    public static final String MONTH_FORMATTER = "yyyy-MM";

    public static final String TIME_FORMATTER = "HH:mm:ss";


    public static DateTimeFormatter buildDateTimeFormatter() {
        return DateTimeFormatter.ofPattern(DATETIME_FORMATTER);
    }

    public static DateTimeFormatter buildDateFormatter() {
        return DateTimeFormatter.ofPattern(DATE_FORMATTER);
    }

    public static DateTimeFormatter buildMonthFormatter() {
        return DateTimeFormatter.ofPattern(MONTH_FORMATTER);
    }


    public static DateTimeFormatter buildTimeFormatter() {
        return DateTimeFormatter.ofPattern(TIME_FORMATTER);
    }

    /**
     * 获取当前日期(yyyy-MM-dd)
     *
     * @return
     */
    public static LocalDate currentLocalDate() {
        return LocalDate.now();
    }

    /**
     * 获取当前时间(HH:mm:ss.SSS)
     *
     * @return
     */
    public static LocalTime currentLocalTime() {
        return LocalTime.now();
    }

    /**
     * 获取当前日期时间(yyyy-MM-dd'T'HH:mm:ss.SSS)
     *
     * @return
     */
    public static LocalDateTime currentLocalDateTime() {
        return LocalDateTime.now();
    }

    /**
     * 获取当前日期字符串(yyyy-MM-dd)
     *
     * @return
     */
    public static String getCurrentDateStr() {
        return DateTimeFormatter.ofPattern(DATE_FORMATTER).format(currentLocalDateTime());
    }

    /**
     * 获取当前时间字符串(HH:mm:ss)
     *
     * @return
     */
    public static String getCurrentTimeStr() {
        return DateTimeFormatter.ofPattern(TIME_FORMATTER).format(currentLocalDateTime());
    }

    /**
     * 获取当前日期时间字符串(yyyy-MM-dd HH:mm:ss)
     *
     * @return
     */
    public static String getCurrentDateTimeStr() {
        return DateTimeFormatter.ofPattern(DATETIME_FORMATTER).format(currentLocalDateTime());
    }


    /**
     * 将时间字符串转为自定义时间格式的LocalDateTime
     *
     * @param time   需要转化的时间字符串
     * @param format 自定义的时间格式
     * @return
     */
    public static LocalDateTime convertStrToDateTime(String time, String format) {
        return LocalDateTime.parse(time, DateTimeFormatter.ofPattern(format));
    }

    /**
     * 将时间字符串转为自定义时间格式的LocalDate
     *
     * @param time 需要转化的时间字符串
     * @return
     */
    public static LocalDate convertStrToDate(String time) {
        return LocalDate.parse(time, DateTimeFormatter.ofPattern(DATE_FORMATTER));
    }


    /**
     * 将时间字符串yyyy-MM转为自定义时间格式的LocalDate
     *
     * @param time 需要转化的时间字符串
     * @return
     */
    public static LocalDate convertMonthStrToDate(String time) {
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern(MONTH_FORMATTER)
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        return LocalDate.parse(time, fmt);
    }

    /**
     * 将时间字符串转为自定义时间格式的LocalDateTime
     *
     * @param time 需要转化的时间字符串
     * @return
     */
    public static LocalDateTime convertStrToDateTime(String time) {
        return LocalDateTime.parse(time, DateTimeFormatter.ofPattern(DATETIME_FORMATTER));
    }


    /**
     * 将LocalDateTime转为自定义的时间格式的字符串
     *
     * @param localDateTime 需要转化的LocalDateTime
     * @param format        自定义的时间格式
     * @return
     */
    public static String convertLocalDateTimeToString(LocalDateTime localDateTime, String format) {
        if (localDateTime == null) {
            return "null";
        }
        return localDateTime.format(DateTimeFormatter.ofPattern(format));
    }

    /**
     * 将long类型的timestamp转为LocalDateTime
     *
     * @param timestamp
     * @return
     */
    public static LocalDateTime convertTimestampToLocalDateTime(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
    }

    /**
     * 将LocalDateTime转为long类型的timestamp
     *
     * @param localDateTime
     * @return
     */
    public static long convertLocalDateTimeToTimestamp(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static long convertLocalDateToTimestamp(LocalDate localDate) {
        LocalDateTime localDateTime = LocalDateTime.of(localDate, LocalTime.of(0, 0, 0, 0));
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /**
     * 获取LocalDateTime的最大时间的字符串格式(yyyy-MM-dd HH:mm:ss)
     *
     * @param localDateTime
     * @return
     */
    public static String getMaxDateTime(LocalDateTime localDateTime) {
        return convertLocalDateTimeToString(localDateTime.with(LocalTime.MAX), DATETIME_FORMATTER);
    }

    /**
     * 获取LocalDateTime的最小时间的字符串格式(yyyy-MM-dd HH:mm:ss)
     *
     * @param localDateTime
     * @return
     */
    public static String getMinDateTime(LocalDateTime localDateTime) {
        return convertLocalDateTimeToString(localDateTime.with(LocalTime.MIN), DATETIME_FORMATTER);
    }

    /**
     * 获取LocalDate的最大时间的字符串格式(yyyy-MM-dd HH:mm:ss)
     *
     * @param localDate
     * @return
     */
    public static String getMaxDateTime(LocalDate localDate) {
        return convertLocalDateTimeToString(localDate.atTime(LocalTime.MAX), DATETIME_FORMATTER);

    }

    /**
     * 获取LocalDate的最小时间的字符串格式(yyyy-MM-dd HH:mm:ss)
     *
     * @param localDate
     * @return
     */
    public static String getMinDateTime(LocalDate localDate) {
        return convertLocalDateTimeToString(localDate.atTime(LocalTime.MIN), DATETIME_FORMATTER);
    }


    /**
     * 将LocalDate转为自定义的时间格式YYYY-MM的字符串
     *
     * @param localDate
     * @return
     */
    public static String convertLocalDateToMonthStr(LocalDate localDate) {
        return localDate.format(DateTimeFormatter.ofPattern(MONTH_FORMATTER));
    }

    /**
     * 相差月份
     *
     * @param dt1
     * @param dt2
     * @return
     */
    public static int monthDiff(LocalDate dt1, LocalDate dt2) {
        //获取第一个时间点的月份
        int month1 = dt1.getMonthValue();
        //获取第一个时间点的年份
        int year1 = dt1.getYear();
        //获取第一个时间点的月份
        int month2 = dt2.getMonthValue();
        //获取第一个时间点的年份
        int year2 = dt2.getYear();
        //返回两个时间点的月数差
        return (year2 - year1) * 12 + (month2 - month1);
    }


    /**
     * java util Date to LocalDateTime
     *
     * @param date 转LocalDateTime
     * @return
     */
    public static LocalDateTime dateToLocalDateTime(Date date) {
        Instant it = date.toInstant();
        ZoneId zid = ZoneId.systemDefault();
        return LocalDateTime.ofInstant(it, zid);
    }

    /**
     * java util Date to LocalDate
     *
     * @param date
     * @return
     */
    public static LocalDate dateToLocalDate(Date date) {
        return dateToLocalDateTime(date).toLocalDate();
    }

}
