package com.excel;

import lombok.Data;

@Data
public class ExcelEncryptDTO {

    @ExcelField("idCard")
    private String idCard;

    @ExcelField("name")
    private String name;

    @ExcelField("phone")
    private String phone;

    @ExcelField("idMd5")
    private String idMd5;

    @ExcelField("nameMd5")
    private String nameMd5;

    @ExcelField("phoneMd5")
    private String phoneMd5;

    @ExcelField("idAes")
    private String idAes;

    @ExcelField("nameAes")
    private String nameAes;

    @ExcelField("phoneAes")
    private String phoneAes;
}