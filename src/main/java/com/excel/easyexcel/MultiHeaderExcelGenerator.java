package com.excel.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.builder.ExcelWriterBuilder;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.metadata.WriteSheet;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MultiHeaderExcelGenerator {
    public static void main(String[] args) {
        final long start = System.currentTimeMillis();
        generate();
        final long end = System.currentTimeMillis();
        System.out.println((end - start)/(1000));
    }

    public static void read() {
        String fileName = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\easyexcel\\multi_header_excel.xlsx";
        final SalaryDataListener salaryDataListener = new SalaryDataListener();
        EasyExcel.read(fileName, SalaryDto.class, salaryDataListener).sheet().doRead();

        System.out.println(salaryDataListener.getCachedDataList());
    }

    public static void generate() {
        List<SalaryDto> salaryInfoList = new ArrayList<>();

        for (int i = 1; i < 500000; i++) {
            SalaryDto salaryDto = new SalaryDto();
            salaryDto.setOrderNo(""+(i));
            salaryDto.setDeptName("Test"+i);
            salaryDto.setUserName("User"+i);
            salaryDto.setPhone("152");
            salaryDto.setBasicSalary("100000");
            salaryDto.setFullTimeSalary("100");
            salaryDto.setOvertimeSalary("200");
            salaryInfoList.add(salaryDto);
        }

        String fileName = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\easyexcel\\multi_header_excel.xlsx";

        batchWrite(fileName, salaryInfoList);


        //excel如需下载到本地,
//        EasyExcel.write(fileName, SalaryDto.class)
//                //设置输出excel版本,不设置默认为xlsx
//                .excelType(ExcelTypeEnum.XLSX)
//                .head(SalaryDto.class)
//                //设置拦截器或自定义样式
//                .registerWriteHandler(new HeaderBackgroundColorHandler())
//                .sheet("工资报表")
//                .doWrite(salaryInfoList);


    }

    private static void batchWrite(String fileName, List<SalaryDto> salaryInfoList) {
        // 每批写入的数据量
        int batchSize = 1000;

        // 创建 ExcelWriterBuilder 对象
        ExcelWriter writerBuilder = EasyExcel.write(fileName, SalaryDto.class).head(SalaryDto.class).build();

        // 创建 WriteSheet 对象
        WriteSheet writeSheet = EasyExcel.writerSheet("Sheet1").build();

        for (int i = 0; i < salaryInfoList.size(); i += batchSize) {
            // 计算当前批次的结束索引
            int endIndex = Math.min(i + batchSize, salaryInfoList.size());

            // 截取当前批次的数据
            List<SalaryDto> batchData = salaryInfoList.subList(i, endIndex);

            // 写入数据
            writerBuilder.write(batchData, writeSheet);
        }

        // 关闭资源
        writerBuilder.finish();
    }

    private static class HeaderBackgroundColorHandler implements CellWriteHandler {

        @Override
        public void afterCellDispose(CellWriteHandlerContext context) {
            if (context.getHead()) {
                // 设置表头样式，包括文字加粗和不同背景颜色
                XSSFCellStyle cellStyle = (XSSFCellStyle) context.getWriteWorkbookHolder().getWorkbook().createCellStyle();

                //文字居中
                cellStyle.setAlignment(HorizontalAlignment.CENTER);
                cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

                // 上边框
                cellStyle.setBorderTop(BorderStyle.THIN);

                // 下边框
                cellStyle.setBorderBottom(BorderStyle.THIN);

                // 左边框
                cellStyle.setBorderLeft(BorderStyle.THIN);

                // 右边框
                cellStyle.setBorderRight(BorderStyle.THIN);

                // 设置背景颜色
                XSSFColor xssfColor = new XSSFColor(Color.decode("#DCE6F1"), null);
                cellStyle.setFillForegroundColor(xssfColor);
                // 设置填充模式
                cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

                Font font = context.getWriteWorkbookHolder().getWorkbook().createFont();
                font.setFontName("宋体");
                font.setBold(false);
                font.setFontHeightInPoints((short) 10);   // 字体大小
                cellStyle.setFont(font);

                context.getFirstCellData().setOriginCellStyle(cellStyle);

                //需要覆盖之前的样式,否则上面的设置不生效
                context.getFirstCellData().setWriteCellStyle(null);
            }
        }

    }

}
