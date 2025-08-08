package com.base64;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Pair;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.io.File;
import java.util.List;

public class Base64Encry {
    public static void main(String[] args) throws Exception {



        final File file = FileUtil.file("/Users/xiaofei.zhang/Desktop/青岛医院-编码规则.xlsx");

        final List<ExcelBean> excelBeans = ExcelUtil.getReader(file,1).readAll(ExcelBean.class);

        System.out.println(excelBeans.size());

        excelBeans.forEach(x -> {
            final String column1 = x.getColumn1();
            x.setColumn1Decode(encodeStr(column1));


        });



        excelBeans.stream().map(x -> {
            StringBuilder sb = new StringBuilder();
            sb
                    .append(x.getColumn2())
                    .append(x.getColumn3())
                    .append(x.getColumn4())
                    .append(x.getColumn5());
            return new Pair<String,String>(encodeStr(x.getColumn1()),sb.toString());
        }).forEach(pa ->{


            System.out.println("HP_MAP.put(\""+pa.getKey()+"\", \""+pa.getValue()+"\");");

        });
    }

    private static String decodeStr(String column) {
        if (StrUtil.isNotBlank(column)){
            return Base64.decodeStr(column);
        }
        return "";
    }

    private static String encodeStr(String column) {
        if (StrUtil.isNotBlank(column)){
            return Base64.encode(column);
        }
        return "";
    }

    @Data
    public static class ExcelBean{
        private String column1;
        private String column1Decode;
        private String column2;
        private String column3;
        private String column4;
        private String column5;
    }


}
