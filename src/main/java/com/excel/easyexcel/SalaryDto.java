package com.excel.easyexcel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import lombok.Data;

@Data
@ContentRowHeight(45)
@HeadRowHeight(50)
public class SalaryDto {

    @ExcelProperty(value = {"序号", "序号"}, index = 0)
    @ColumnWidth(10)
    private String orderNo;

    @ExcelProperty(value = {"部门", "部门"}, index = 1)
    @ColumnWidth(10)
    private String deptName;

    @ExcelProperty(value = {"姓名", "姓名"}, index = 2)
    @ColumnWidth(10)
    private String userName;

    @ExcelProperty(value = {"手机号", "手机号"}, index = 3)
    @ColumnWidth(10)
    private String phone;

    @ExcelProperty(value = {"应发工资", "基本工资"}, index = 4)
    @ColumnWidth(15)
    private String basicSalary;

    @ExcelProperty(value = {"应发工资", "全勤工资"}, index = 5)
    @ColumnWidth(15)
    private String fullTimeSalary;

    @ExcelProperty(value = {"应发工资", "加班工资"}, index = 6)
    @ColumnWidth(15)
    private String overtimeSalary ;
}
