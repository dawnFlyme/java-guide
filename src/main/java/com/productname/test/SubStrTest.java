package com.productname.test;

public class SubStrTest {
    public static void main(String[] args) {
        String string = "AF011";

        String substring = string.substring(string.length() - 3);

        System.out.println(substring);

        char[] chars = substring.toCharArray();

        final BoHaiDsEnum boHaiDsEnum = BoHaiDsEnum.buildBoHaiDsEnum(BoHaiDsEnum.DsOrderEnum.ONE, string);
        System.out.println(boHaiDsEnum);

    }


}
