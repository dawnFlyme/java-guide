package com.excel.easyexcel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import lombok.Data;

@Data
@ContentRowHeight(45)
@HeadRowHeight(50)
public class CellStyleDto {

    @ExcelProperty(value = {"手机号"}, index = 0)
    @ColumnWidth(10)
    private String phone;

    @ExcelProperty(value = {"格式"}, index = 1)
    @ColumnWidth(15)
    private String style;

    @ExcelProperty(value = {"正确格式"}, index = 2)
    @ColumnWidth(15)
    private String rightStyle;

    @ExcelProperty(value = {"错误格式"}, index = 3)
    @ColumnWidth(15)
    private String wrongStyle ;
}
