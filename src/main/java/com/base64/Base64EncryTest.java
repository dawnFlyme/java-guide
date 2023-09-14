package com.base64;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Base64EncryTest {
    public static void main(String[] args) throws Exception {



        final File file = FileUtil.file("C:\\Users\\Administrator\\Desktop\\FZ_HIE_A_PRO_20230725_02_result.xlsx");

        final List<ExcelBean> excelBeans = ExcelUtil.getReader(file).readAll(ExcelBean.class);

        System.out.println(excelBeans.size());

        excelBeans.forEach(x -> {

            final String column1 = x.getColumn1();
            x.setColumn1Decode(decodeStr(column1));

            final String column2 = x.getColumn2();
            x.setColumn2Decode(decodeStr(column2));

            final String column3 = x.getColumn3();
            x.setColumn3Decode(decodeStr(column3));

            final String column4 = x.getColumn4();
            x.setColumn4Decode(decodeStr(column4));

            final String column5 = x.getColumn5();
            x.setColumn5Decode(decodeStr(column5));

            final String column6 = x.getColumn6();
            x.setColumn6Decode(decodeStr(column6));

            final String column7 = x.getColumn7();
            x.setColumn7Decode(decodeStr(column7));

            final String column8 = x.getColumn8();
            x.setColumn8Decode(decodeStr(column8));

        });


        final ExcelWriter excelWriter = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\FZ_HIE_A_PRO_20230725_02_result_decode.xlsx");

        excelWriter.setOnlyAlias(true);
        excelWriter.write(excelBeans);
        excelWriter.close();
    }

    private static String decodeStr(String column) {
        if (StrUtil.isNotBlank(column)){
            return Base64.decodeStr(column);
        }
        return "";
    }

    @Data
    public static class ExcelBean{
        private String no;
        private String column1;
        private String column1Decode;
        private String column2;
        private String column2Decode;
        private String column3;
        private String column3Decode;
        private String column4;
        private String column4Decode;
        private String column5;
        private String column5Decode;
        private String column6;
        private String column6Decode;
        private String column7;
        private String column7Decode;
        private String column8;
        private String column8Decode;
    }


}
