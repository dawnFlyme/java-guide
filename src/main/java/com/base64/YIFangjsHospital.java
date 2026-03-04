package com.base64;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Pair;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import lombok.Data;

import java.io.File;
import java.util.List;

public class YIFangjsHospital {
    public static void main(String[] args) throws Exception {



        final File file = FileUtil.file("/Users/xiaofei.zhang/Desktop/翼方健数医院.xlsx");

        final List<ExcelBean> excelBeans = ExcelUtil.getReader(file,4).readAll(ExcelBean.class);

        System.out.println(excelBeans.size());

        excelBeans.forEach(x -> {
            final String column1 = x.getColumn1();
            x.setColumn1Decode(encodeStr(column1));


        });



        excelBeans.stream().map(x -> new Pair<>(encodeStr(x.getColumn1()), x.getColumn2())).forEach(pa ->{


            System.out.println("HP_MAP.put(\""+pa.getKey()+"\", \""+pa.getValue()+"\");");

        });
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
