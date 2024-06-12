package com.base64;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelUtil;
import com.encrypt.AesUtils;
import lombok.Data;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Base64Encryicd {
    public static void main(String[] args) throws Exception {


        final File file = FileUtil.file("C:\\Users\\Administrator\\Desktop\\icd.xlsx");

        final List<ExcelBean> excelBeans = ExcelUtil.getReader(file).readAll(ExcelBean.class);

        System.out.println(excelBeans.size());

        excelBeans.forEach(x -> {
            final String column1 = x.getColumn1();
            x.setColumn1Decode(encodeStr(column1));


        });


        List<JSONObject> jsonObjects = new ArrayList<>();

        excelBeans.stream().forEach(x -> {
            StringBuilder sb = new StringBuilder();
            sb
                    .append(x.getColumn3())
                    .append(x.getColumn4())
                    .append(x.getColumn5())
                    .append(x.getColumn6())
                    .append(x.getColumn7());

            JSONObject jsonObject = JSONUtil.createObj();

            try {
                jsonObject.putOpt("column1", AesUtils.encrypt(x.getColumn1(), "a24RE6K_6TbUvJRe"));
                jsonObject.putOpt("column2", sb.toString());
                jsonObject.putOpt("column3", AesUtils.encrypt(x.getColumn2(), "a24RE6K_6TbUvJRe"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            jsonObjects.add(jsonObject);
        });

        System.out.println(JSONUtil.toJsonStr(jsonObjects));
    }

    private static String decodeStr(String column) {
        if (StrUtil.isNotBlank(column)) {
            return Base64.decodeStr(column);
        }
        return "";
    }

    private static String encodeStr(String column) {
        if (StrUtil.isNotBlank(column)) {
            return Base64.encode(column);
        }
        return "";
    }

    @Data
    public static class ExcelBean {
        private String column1;
        private String column1Decode;
        private String column2;
        private String column3;
        private String column4;
        private String column5;
        private String column6;
        private String column7;
    }


}
