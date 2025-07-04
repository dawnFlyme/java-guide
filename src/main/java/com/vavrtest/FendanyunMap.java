package com.vavrtest;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FendanyunMap {

    public static void main(String[] args) {

        List<IcbcModel2> icbcModels = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/fendnayun.xlsx").readAll(IcbcModel2.class);


        Map<String, String> expandMap = new LinkedHashMap<>();

        for (IcbcModel2 icbcModel : icbcModels) {
            expandMap.put(icbcModel.getCode(), icbcModel.getDesc());

            System.out.println("expandMap.put(\"" + icbcModel.getCode() + "\", \"" + icbcModel.getDesc() + "\");");
        }

        System.out.println(expandMap);
    }



    @Data
    public static class IcbcModel2 {
        private String code;
        private String desc;
    }
}
