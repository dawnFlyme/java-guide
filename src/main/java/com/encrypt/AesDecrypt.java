package com.encrypt;

import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.Data;

import java.io.File;
import java.util.List;
import java.util.Map;

public class AesDecrypt {
    public static void main(String[] args) {
        String aesKey = "aM4qskk1mvKukP6AcVMzDP4SNmQIf8Yo";


        List<AesModel> aesModels = ExcelUtil.getReader(new File("C:\\Users\\Administrator\\Desktop\\encrypt_data.xlsx")).readAll(AesModel.class);

        aesModels.forEach(aes -> {
            try {
                final String name = AesUtils.decrypt(aes.getNameAes(), aesKey);
                final String idCard = AesUtils.decrypt(aes.getIdAes(), aesKey);
                final String insureDate = AesUtils.decrypt(aes.getInsureDate(), aesKey);

                aes.setName(name);
                aes.setIdCard(idCard);
                aes.setDate(insureDate);
            } catch (Exception e) {

            }
        });


        ExcelWriter excelWriter = ExcelUtil.getWriter("C:\\Users\\Administrator\\Desktop\\decrypt_data.xlsx");

        excelWriter.addHeaderAlias("idAes", "idAes");
        excelWriter.addHeaderAlias("nameAes", "nameAes");
        excelWriter.addHeaderAlias("insureDate", "insureDate");
        excelWriter.addHeaderAlias("name", "name");
        excelWriter.addHeaderAlias("idCard", "idCard");
        excelWriter.addHeaderAlias("date", "date");

        excelWriter.setOnlyAlias(true);
        excelWriter.write(aesModels);


        excelWriter.close();
    }


    @Data
    public static class AesModel {
        private String idAes;
        private String nameAes;
        private String insureDate;
        private String name;
        private String idCard;
        private String date;
    }
}
