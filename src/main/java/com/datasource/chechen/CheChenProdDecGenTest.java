package com.datasource.chechen;

import cn.hutool.core.annotation.Alias;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.util.List;

public class CheChenProdDecGenTest {
    public static void main(String[] args) throws Exception {


        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/车宸产品说明.xlsx");


        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Desktop/车宸产品说明2.xlsx");
        writer.setSheet("产品目录");


        List<CheChenPd> cheChenPds = reader.readAll(CheChenPd.class);

        for (int i = 0; i < cheChenPds.size(); i++) {
            CheChenPd cheChenPd = cheChenPds.get(i);

            //创建多个sheet
            writer.setSheet(cheChenPd.getProductName());
        }



        writer.write(cheChenPds);
        writer.close();

    }



    @Data
    public static class CheChenPd{

        @Alias("产品名称")
        private String productName;
        @Alias("产品编码")
        private String productCode;

    }
}
