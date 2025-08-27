package com.fendan;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.HyperlinkData;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelJsonHandler {

    public static void main(String[] args) {
        String inputFilePath = "/Users/xiaofei.zhang/Desktop/中意发票数据.202508261045.xlsx";  // 输入文件路径
        String outputFilePath = "/Users/xiaofei.zhang/Desktop/output_with_details.xlsx";  // 输出文件路径

        try {
            // 1. 读取Excel中的所有数据
            List<ExcelRowData> allData = readExcelData(inputFilePath);
            System.out.println("成功读取 " + allData.size() + " 条数据");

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
        // 创建临时文件用于中间操作
        // 1. 创建临时文件并确保它被正确关闭
        File tempFile = File.createTempFile("temp_excel_", ".xlsx");
        tempFile.deleteOnExit(); // 确保程序退出时删除临时文件

        // 2. 使用try-with-resources确保流被正确关闭
        try (OutputStream os = Files.newOutputStream(tempFile.toPath())) {
            // 写入主sheet
            EasyExcel.write(os)
                    .head(ExcelRowData.class)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet("主表")
                    .doWrite(allData);
        }

        // 3. 写入详情sheet（单独的流处理）
        for (ExcelRowData rowData : allData) {
            // 创建唯一的sheet名称
            String sheetName = "详情_" +rowData.getFpdm() + "_"+ rowData.getFphm();
            // 记录行与sheet的对应关系
            try (OutputStream os = new FileOutputStream(tempFile, true)) { // 追加模式
                    // 解析JSON数据
                    String cyDetail = rowData.getCy_detail();

                    PJData pjData = JacksonUtil.parseObject(cyDetail, PJData.class);

                    // 写入详情sheet
                    EasyExcel.write(tempFile)
                            .head(PJData.class)
                            .registerConverter(new ListConverter()) // 注册LIst类型转换器
                            .registerConverter(new MapConverter()) // 注册Map类型转换器
                            .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                            .sheet(sheetName)
                            .doWrite(Lists.newArrayList(pjData));

            }
        }

        // 3. 为主sheet添加超链接到详情sheet
        addHyperlinksToMainSheet(tempFile, outputFilePath, allData);

        // 删除临时文件
        tempFile.delete();
    }


    private static void addHyperlinksToMainSheet(File tempFile, String outputFilePath,
                                                 List<ExcelRowData> allData) throws IOException {
        // 验证临时文件
        if (!tempFile.exists() || tempFile.length() == 0) {
            throw new IOException("临时文件不存在或为空，无法添加超链接");
        }

        try (FileInputStream fis = new FileInputStream(tempFile);
             Workbook workbook = WorkbookFactory.create(fis);
             FileOutputStream fos = new FileOutputStream(outputFilePath)) {

            Sheet mainSheet = workbook.getSheetAt(0);
            if (mainSheet == null) {
                throw new IOException("主sheet不存在");
            }

            // 创建超链接样式
            CellStyle hyperlinkStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setColor(IndexedColors.BLUE.getIndex());
            font.setUnderline(Font.U_SINGLE);
            hyperlinkStyle.setFont(font);

            // 构建ID到sheet名称的映射
            Map<String, String> rowSheetMap = new HashMap<>();
            for (ExcelRowData rowData : allData) {
                String sheetName = "详情_" +rowData.getFpdm() + "_"+ rowData.getFphm();
                rowSheetMap.put(rowData.getFpdm() + "_"+ rowData.getFphm(), sheetName);

            }


            // 添加超链接
            int headerRowCount = 1;
            for (int i = headerRowCount; i <= mainSheet.getLastRowNum(); i++) {
                Row row = mainSheet.getRow(i);
                if (row == null) continue;

                Cell idCell = row.getCell(0);
                if (idCell == null) continue;

                String rowId = idCell.getStringCellValue();
                String sheetName = rowSheetMap.get(rowId);

                if (sheetName != null) {
                    Cell jsonCell = row.getCell(2);
                    if (jsonCell == null) {
                        jsonCell = row.createCell(2);
                    }

                    Hyperlink hyperlink = workbook.getCreationHelper().createHyperlink(HyperlinkType.DOCUMENT);
                    hyperlink.setAddress("'" + sheetName + "'!A1");
                    jsonCell.setHyperlink(hyperlink);
                    jsonCell.setCellStyle(hyperlinkStyle);

                    if (jsonCell.getStringCellValue() == null || jsonCell.getStringCellValue().isEmpty()) {
                        jsonCell.setCellValue("查看详情");
                    }
                }
            }

            workbook.write(fos);
        }
    }


    // 为主sheet添加超链接到详情sheet
    private static void addHyperlinksToMainSheet(File tempFile, String outputFilePath,
                                                 Map<String, String> rowSheetMap) throws IOException {
        try (Workbook workbook = WorkbookFactory.create(new FileInputStream(tempFile));
             FileOutputStream fos = new FileOutputStream(outputFilePath)) {

            // 获取主sheet（第一个sheet）
            Sheet mainSheet = workbook.getSheetAt(0);

            // 创建超链接样式
            CellStyle hyperlinkStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setColor(IndexedColors.BLUE.getIndex());
            font.setUnderline(Font.U_SINGLE);
            hyperlinkStyle.setFont(font);

            // 假设表头占1行，从第2行开始是数据行
            int headerRowCount = 1;

            // 遍历所有数据行添加超链接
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
                    Cell jsonCell = row.getCell(2);
                    if (jsonCell == null) {
                        jsonCell = row.createCell(2);
                    }

                    // 创建超链接
                    Hyperlink hyperlink = workbook.getCreationHelper().createHyperlink(HyperlinkData.HyperlinkType.DOCUMENT.getValue());
                    hyperlink.setAddress("'" + sheetName + "'!A1");
                    jsonCell.setHyperlink(hyperlink);
                    jsonCell.setCellStyle(hyperlinkStyle);

                    // 如果单元格原本没有值，可以设置一个提示文本
                    if (jsonCell.getStringCellValue() == null || jsonCell.getStringCellValue().isEmpty()) {
                        jsonCell.setCellValue("查看详情");
                    }
                }
            }

            // 保存修改
            workbook.write(fos);
        }
    }

    @Data
    public static class ExcelRowData {
        private String check_id;
        private String fpdm;
        private String fphm;
        private String kprq;
        private String je;
        private String jym;
        private String cy_detail;
        private String response_code;
        private String response_msg;
    }


    public static  class ListConverter implements Converter<List<Object>> {

        private static final ObjectMapper objectMapper = new ObjectMapper();

        @Override
        public Class<List<Object>> supportJavaTypeKey() {
            return (Class<List<Object>>) (Class<?>) List.class;
        }

        @Override
        public CellDataTypeEnum supportExcelTypeKey() {
            return CellDataTypeEnum.STRING;
        }

        @Override
        public List<Object> convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty,
                                              GlobalConfiguration globalConfiguration) throws Exception {
            // 从Excel字符串转换为List
            String jsonStr = cellData.getStringValue();
            if (jsonStr == null || jsonStr.isEmpty()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(jsonStr, new TypeReference<List<Object>>() {});
        }

        @Override
        public WriteCellData<?> convertToExcelData(List<Object> value, ExcelContentProperty contentProperty,
                                                   GlobalConfiguration globalConfiguration) throws Exception {
            // 从List转换为Excel字符串（JSON格式）
            if (value == null) {
                return new WriteCellData<>("");
            }
            return new WriteCellData<>(objectMapper.writeValueAsString(value));
        }
    }

}
