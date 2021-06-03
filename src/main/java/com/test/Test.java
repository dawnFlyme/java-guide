package com.test;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

public class Test {
    public static void main(String[] args) {
        JSONObject json = JSONUtil.parseObj(new Tke1022Param(), false,true);

        System.out.println( json.toStringPretty());
    }
}
