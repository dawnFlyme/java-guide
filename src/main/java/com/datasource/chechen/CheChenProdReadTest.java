package com.datasource.chechen;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.encrypt.AesUtils;
import com.util.JacksonUtil;
import lombok.Data;

import java.sql.SQLOutput;

public class CheChenProdReadTest {
    public static void main(String[] args) throws Exception {


        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/车宸产品.xlsx");

        reader.readAll(CheChenPd.class).forEach(cheChenPd -> {

//
//            System.out.println("chechen.productItem."+cheChenPd.getProductCode()+".apiName="+cheChenPd.getProductName());
//            System.out.println("chechen.productItem."+cheChenPd.getProductCode()+".apiNo="+cheChenPd.getApiNo());
//            System.out.println("chechen.productItem."+cheChenPd.getProductCode()+".user="+cheChenPd.getUser());
//            System.out.println("chechen.productItem."+cheChenPd.getProductCode()+".key="+cheChenPd.getKey());


//            System.out.println();
//            System.out.println();

            String upperCase = cheChenPd.getProductCode().toUpperCase();
            String productCode = cheChenPd.getProductCode();
            String desc = cheChenPd.getProductName();


            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(upperCase).append("(").append("\"").append(productCode).append("\"").append(",").append("\"").append(desc).append("\"").append(")").append(",");

//            System.out.println(stringBuilder);

            //拼接dataSource
            //    CheChen("chechen", "finance", "车宸", "/chechen", "api_service.log_ds_chechen", "0"),
            StringBuilder ds = new StringBuilder();
            ds.append("CheChen_"+productCode+"(\"").append("chechen_"+productCode).append("\", \"").append("behavior").append("\", \"").append(desc).append("\", \"").append(productCode).append("\", \"api_service.log_ds_chechen").append("\", \"0\"),");


            System.out.println(ds);
        });


    }



    @Data
    public static class CheChenPd{
        private String productName;
        private String productCode;
        private String user;
        private String key;
        private String apiNo;
    }
}
