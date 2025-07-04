package com.vavrtest;

import cn.hutool.core.util.IdUtil;
import cn.hutool.poi.excel.ExcelUtil;
import lombok.Builder;
import lombok.Data;

/**
 * 用户信息
 */
@Data
@Builder
class BrPdTest {
    private String type;
    private String desc;
    private String meal;

    public static void main(String[] args) {
        ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/brpd.xlsx").readAll(BrPdTest.class)
                .forEach(x ->{
                    StringBuilder stringBuilder = new StringBuilder();

                    //IDTWO_Z("IdTwo_z", "身份验证","insurance"),
                    stringBuilder.append(x.getMeal().toUpperCase()).append("(").append("\"").append(x.getMeal()).append("\"").append(",").append("\"").append(x.getDesc()).append("\"").append(",")
                            .append("\"").append(x.getType()).append("\"").append("),");
                    System.out.println(stringBuilder.toString());
                });
    }
}