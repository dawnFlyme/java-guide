package com.productname.test;

import org.apache.commons.lang.RandomStringUtils;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class GeneratorUtils {
    private static AtomicInteger serialNoCount = new AtomicInteger(0);

    public static String genAppId() {
        return "IA" + RandomStringUtils.randomAlphanumeric(8);
    }

    public static String genAppSecretKey() {
        return RandomStringUtils.randomAlphanumeric(32);
    }

    public static String genSerialNo() {
        // 17 byte ts
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
        String dateTime = LocalDateTime.now(ZoneOffset.of("+8")).format(formatter);

        // 6 byte mac
        String mac = null;
        try {
            InetAddress ia = InetAddress.getLocalHost();
            String macstr = LocalUtil.getMACAddress(ia).
                    replace("-", "").
                    replace(":","");
            mac = macstr.substring(mac.length() - 6, mac.length());
        } catch (Exception e) {
            mac = LocalUtil.getRandomString(6);
        } finally {

        }

        // 5 byte randmon str
        String padding = LocalUtil.getRandomString(5);

        // 4 byte inc count
        String countStr = String.valueOf(10000 + serialNoCount.getAndIncrement());
        String count = countStr.substring(countStr.length() - 4, countStr.length());

        return dateTime+"-"+mac+"-"+padding+"-"+count;
    }
}
