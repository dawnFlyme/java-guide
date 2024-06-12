package com.encrypt;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * RSA 加解密工具类
 */
public class RSAUtil {
    public static int calcAge(String birthday) {
        try {
            LocalDate now = LocalDate.now();
            LocalDate birthdayDate = LocalDate.parse(birthday, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
            return birthdayDate.until(now).getYears();
        } catch (Exception e) {
            return -1;
        }
    }

    /**
     * 年龄是奇数并且个位数为1，5，7
     *
     * @param birthday
     * @return boolean
     */
    public static boolean oddOTF(String birthday) {
        final int age = calcAge(birthday);
		System.out.println(age);
        if (age % 2 == 0) {
            return false;
        } else {
            return age % 10 == 1 || age % 10 == 5 || age % 10 == 7;
        }
    }

	public static void main(String[] args) {
		System.out.println(oddOTF("1954/03/18"));
	}

}
