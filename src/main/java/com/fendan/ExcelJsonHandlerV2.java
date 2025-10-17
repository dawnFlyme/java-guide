package com.fendan;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.alibaba.excel.EasyExcel;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExcelJsonHandlerV2 {

    public static void main(String[] args) {
        String inputFilePath = "/Users/xiaofei.zhang/Desktop/中意.20250915.202509151709_first.xlsx";  // 输入文件路径
        String outputFilePath = "/Users/xiaofei.zhang/Desktop/output_with_details0915.xlsx";  // 输出文件路径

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
        File outputFile = new File(outputFilePath);
        ExcelWriter writer = ExcelUtil.getWriter(outputFile);

        writer.setSheet(0);
        writer.renameSheet("主表");

        writer.write(allData,true);

        Map<String, String> rowSheetMap = new HashMap<>();


        //读取清单明细数据
        String inputFilePath2 = "/Users/xiaofei.zhang/Desktop/中意.20250915.202509151720_second.xlsx";  // 输入文件路径
        List<ExcelRowData> secondPjRowData = ExcelUtil.getReader(inputFilePath2).readAll(ExcelRowData.class);
        List<String>  unmatchCheckId = new ArrayList<>();

        for (int i = 0; i < allData.size(); i++) {
            ExcelRowData rowData = allData.get(i);
            // 创建唯一的sheet名称
            String sheetName = "详情_" + rowData.getFpdm() + "_" + rowData.getFphm();

            rowSheetMap.put(rowData.getCheck_id(), sheetName);


            //根据票据ID匹配
            List<ExcelRowData> secondRowDatas = secondPjRowData.stream().filter(pj -> pj.getCheck_id().equals(rowData.getCheck_id())).collect(Collectors.toList());

            // 解析JSON数据
            String cyDetail = rowData.getCy_detail();

            PJData pjData = JacksonUtil.parseObject(cyDetail, PJData.class);

            Map<String, String> otherCnInfo = pjData.getOtherCnInfo();
            List<PJData.YlsfListDTO> ylsfList = pjData.getYlsfList();

            List<PJFlatData> firstPjList = ylsfList.stream().map(ylsf -> {
                PJFlatData pjFlatData = new PJFlatData();
                pjFlatData.setFirst_xmmc(ylsf.getXmmc());
                pjFlatData.setFirst_sl(ylsf.getSl());
                pjFlatData.setFirst_je(ylsf.getJe());
                pjFlatData.setFirst_dw(ylsf.getDw());
                pjFlatData.setFirst_ggbz(ylsf.getGgbz());
                pjFlatData.setFirst_bz(ylsf.getBz());
                return pjFlatData;
            }).collect(Collectors.toList());

            //otherCnInfo 转为list
            List<PJFlatData> otherCnList = new ArrayList<>();
            for (Map.Entry<String, String> entry : otherCnInfo.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue() != null ? entry.getValue() : "";
                PJFlatData pjFlatData = new PJFlatData();
                pjFlatData.setOtherName( key);
                pjFlatData.setOtherValue( value);
                otherCnList.add(pjFlatData);
            }

            String qingdanBz = "";
            //解析第二张票的数据
            List<PJFlatData> secondPjList = new ArrayList<>();
            Optional<ExcelRowData> optionalExcelRowData = secondRowDatas.stream().filter(secondPj -> StrUtil.isNotBlank(secondPj.getCy_detail())).findFirst();
            if (optionalExcelRowData.isPresent()){
                ExcelRowData excelRowData = optionalExcelRowData.get();
                List<PJData.NonTaxTickDetailItem> nonTaxTickDetailItems = JacksonUtil.parseList(excelRowData.getCy_detail(), PJData.NonTaxTickDetailItem.class);
                secondPjList = nonTaxTickDetailItems.stream().map(secondPj -> {
                    PJFlatData pjFlatData = new PJFlatData();
                    pjFlatData.setSecond_xmmc(secondPj.getXmmc());
                    pjFlatData.setSecond_je(secondPj.getJe());
                    pjFlatData.setSecond_dj(secondPj.getDj());
                    pjFlatData.setSecond_sl(secondPj.getSl());
                    pjFlatData.setSecond_dw(secondPj.getDw());
                    pjFlatData.setSecond_bz(secondPj.getBz());
                    return pjFlatData;
                }).collect(Collectors.toList());
            }else{
                List<String> collect = secondRowDatas.stream().map(ExcelRowData::getResponse_msg).distinct().collect(Collectors.toList());
                // 替换特殊字符 "
                collect = collect.stream().map(x -> x.replaceAll("\"", "")).collect(Collectors.toList());
                //移除 "财政内部异常"
                collect.remove("财政内部异常");
                collect = collect.stream().filter(StrUtil::isNotBlank).collect(Collectors.toList());
                qingdanBz = String.join(",", collect);
                System.out.println("票据ID: " + rowData.getCheck_id() + " 没有清单明细数据,原因:" + qingdanBz);
                if (collect.isEmpty()){
                    unmatchCheckId.add(rowData.getCheck_id());
                }
            }

            int max = Math.max(Math.max(firstPjList.size(), otherCnList.size()), secondPjList.size());


            List<PJFlatData> pjFlatDataList = Lists.newArrayList();
            for (int j = 0; j < max; j++) {
                PJFlatData pjFlatData = new PJFlatData();
                if (j == 0){
                    BeanUtil.copyProperties(pjData, pjFlatData, true);
                    pjFlatData.setQingdanBz(qingdanBz);
                }

                if (j < otherCnList.size()){
                    pjFlatData.setOtherName(otherCnList.get(j).getOtherName());
                    pjFlatData.setOtherValue(otherCnList.get(j).getOtherValue());
                }

                if (j < firstPjList.size()){
                    pjFlatData.setFirst_xmmc(firstPjList.get(j).getFirst_xmmc());
                    pjFlatData.setFirst_sl(firstPjList.get(j).getFirst_sl());
                    pjFlatData.setFirst_je(firstPjList.get(j).getFirst_je());
                    pjFlatData.setFirst_dw(firstPjList.get(j).getFirst_dw());
                    pjFlatData.setFirst_ggbz(firstPjList.get(j).getFirst_ggbz());
                    pjFlatData.setFirst_bz(firstPjList.get(j).getFirst_bz());
                }


                if (j < secondPjList.size()){
                    pjFlatData.setSecond_xmmc(secondPjList.get(j).getSecond_xmmc());
                    pjFlatData.setSecond_je(secondPjList.get(j).getSecond_je());
                    pjFlatData.setSecond_dj(secondPjList.get(j).getSecond_dj());
                    pjFlatData.setSecond_dw(secondPjList.get(j).getSecond_dw());
                    pjFlatData.setSecond_sl(secondPjList.get(j).getSecond_sl());
                    pjFlatData.setSecond_dw(secondPjList.get(j).getSecond_dw());
                    pjFlatData.setSecond_bz(secondPjList.get(j).getSecond_bz());
                }

                pjFlatDataList.add(pjFlatData);
            }

            writer.setSheet((i+1));
            writer.renameSheet(sheetName);
            writer.write(pjFlatDataList,true);
        }


        // 3. 为主sheet添加超链接到详情sheet
        addHyperlinksToMainSheet(writer.getWorkbook(), rowSheetMap);

        System.out.println(unmatchCheckId);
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
}
