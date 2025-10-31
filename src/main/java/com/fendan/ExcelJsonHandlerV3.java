package com.fendan;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.alibaba.excel.EasyExcel;
import com.datasource.DsUnifiedDetail;
import com.datasource.DsUnifiedDetailV2;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import lombok.Data;
import org.apache.poi.common.usermodel.HyperlinkType;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExcelJsonHandlerV3 {

    public static void main(String[] args) {
        String inputFilePath = "/Users/xiaofei.zhang/Desktop/DataSourceResult_20251020171012.xlsx";  // 输入文件路径
        String outputFilePath = "/Users/xiaofei.zhang/Desktop/output1020.xlsx";  // 输出文件路径

        try {
            // 1. 读取Excel中的所有数据
            List<ExcelRowData> allData = readExcelData(inputFilePath);
            System.out.println("成功读取 " + allData.size() + " 条数据");

            allData= allData.stream().filter(x -> StrUtil.isNotBlank(x.getDsDetail())).collect(Collectors.toList());
            // 2. 生成包含主sheet和详情sheet的Excel
            generateExcelWithDetails(allData, outputFilePath);

            System.out.println("处理完成，结果已保存至: " + outputFilePath);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("处理失败: " + e.getMessage());
        }
    }


    // 读取Excel数据
    private static List<ExcelRowData> readExcelData(String filePath) {
        return EasyExcel.read(filePath)
                .head(ExcelRowData.class)
                .sheet()
                .doReadSync();
    }

    // 生成带详情sheet的Excel文件
    private static void generateExcelWithDetails(List<ExcelRowData> allData,
                                                 String outputFilePath) throws IOException {
        File outputFile = new File(outputFilePath);
        ExcelWriter writer = ExcelUtil.getWriter(outputFile);

        writer.setSheet(0);
        writer.renameSheet("主表");

        writer.write(allData,true);

        Map<String, String> rowSheetMap = new HashMap<>();

        for (int i = 0; i < allData.size(); i++) {
            ExcelRowData rowData = allData.get(i);
            // 创建唯一的sheet名称
            String sheetName = "详情_" + rowData.getIdCard();

            rowSheetMap.put(rowData.getIdCard(), sheetName);


            String dsDetail = rowData.getDsDetail();

            List<DsUnifiedDetailV2> dsUnifiedDetailList = JacksonUtil.parseList(dsDetail, DsUnifiedDetailV2.class);

            //去重
            List<DsUnifiedDetailV2> collect = dsUnifiedDetailList.stream().distinct()
                    .sorted(Comparator.comparing(DsUnifiedDetailV2::getClinicDate)).collect(Collectors.toList());

            //按就诊日期排序
            System.out.println(JacksonUtil.toJsonStr( collect));


            writer.setSheet((i+1));
            writer.renameSheet(sheetName);
            writer.write(collect,true);
        }


        // 3. 为主sheet添加超链接到详情sheet
        addHyperlinksToMainSheet(writer.getWorkbook(), rowSheetMap);

        writer.close();
    }


    // 为主sheet添加超链接
    private static void addHyperlinksToMainSheet(Workbook workbook, Map<String, String> rowSheetMap) {
        // 获取主sheet（第一个sheet）
        Sheet mainSheet = workbook.getSheetAt(0);
        if (mainSheet == null) {
            throw new RuntimeException("主sheet不存在");
        }

        // 创建超链接样式
        CellStyle hyperlinkStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setColor(IndexedColors.BLUE.getIndex());
        font.setUnderline(Font.U_SINGLE);
        hyperlinkStyle.setFont(font);

        // 表头占1行，从第2行开始处理数据行
        int headerRowCount = 1;

        // 遍历数据行添加超链接
        for (int i = headerRowCount; i <= mainSheet.getLastRowNum(); i++) {
            Row row = mainSheet.getRow(i);
            if (row == null) continue;

            // 获取ID单元格（假设是第0列）
            Cell idCell = row.getCell(0);
            if (idCell == null) continue;

            String rowId = idCell.getStringCellValue();
            String sheetName = rowSheetMap.get(rowId);

            if (sheetName != null) {
                // 获取JSON字段所在单元格（假设是第2列）
                Cell jsonCell = row.getCell(0);
                if (jsonCell == null) {
                    jsonCell = row.createCell(0);
                }

                // 创建超链接
                Hyperlink hyperlink = workbook.getCreationHelper().createHyperlink(HyperlinkType.DOCUMENT);
                hyperlink.setAddress("'" + sheetName + "'!A1");
                jsonCell.setHyperlink(hyperlink);
                jsonCell.setCellStyle(hyperlinkStyle);

                // 设置提示文本（如果单元格为空）
                if (jsonCell.getStringCellValue() == null || jsonCell.getStringCellValue().isEmpty()) {
                    jsonCell.setCellValue("查看详情");
                }
            }
        }
    }
    @Data
    public static class ExcelRowData {
        private String idCard;
        private String name;
        private String DsDetail;
    }
}
