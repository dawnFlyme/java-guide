package com.productname.test.log;

import com.excel.ExcelField;
import lombok.Data;

@Data
public class ExcelEncrypt {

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

    @ExcelField("insureProvince")
    private String insureProvince;

    @ExcelField("insureCity")
    private String insureCity;
}