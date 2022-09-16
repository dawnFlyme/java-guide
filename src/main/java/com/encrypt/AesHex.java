package com.encrypt;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

public class AesHex {
    public static void main(String[] args) throws Exception {
        String aesKey = "Nj2i9Jj2iuh<Vb2jkGj2lP12f$2hf&2f";


        System.out.println(AesUtils.decrypt("CLcOeHb7tU0QzwRXDNC/QA==",aesKey));


//        final ExcelReader reader = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\chinalife.xlsx");
//
//        final List<ExcelModel> excelModels = reader.readAll(ExcelModel.class);
//
//
//        List<ExcelModel> newExcel = new ArrayList<>();
//        for (int i = 0; i < excelModels.size(); i++) {
//            final ExcelModel excelModel = excelModels.get(i);
//            ExcelModel newExcelModel = new ExcelModel();
//            newExcelModel.setNameAes(excelModel.getNameAes());
//            newExcelModel.setIdAes(excelModel.getIdAes());
//
//            newExcelModel.setName(AesUtils.decrypt(excelModel.getNameAes(),aesKey));
//            newExcelModel.setIdCard(AesUtils.decrypt(excelModel.getIdAes(),aesKey));
//            newExcelModel.setProductName(excelModel.getProductName());
//            newExcelModel.setEffectDate(excelModel.getEffectDate());
//            newExcel.add(newExcelModel);
//        }
//
//        System.out.println(newExcel.size());
//
//
//        final ExcelWriter writer = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\chinalife-new.xlsx");
//        writer.write(newExcel);
//        writer.close();

    }



    @Data
    public  static class ExcelModel{
        private String nameAes;
        private String idAes;
        private String name;
        private String idCard;
        private String productName;
        private String effectDate;
    }
}
