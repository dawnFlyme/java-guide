package com.excel;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PoiExcelUtil {

	// 2003- 版本的excel
	private final static String excel2003L = ".xls";
	// 2007+ 版本的excel
	private final static String excel2007U = ".xlsx";

	/**
	 * 描述：根据文件后缀，自适应上传文件的版本
	 *
	 * @param inStr
	 *            ,fileName
	 * @return
	 * @throws Exception
	 */
	private static Workbook getWorkbook(InputStream inStr, String fileName) throws Exception {
		Workbook wb = null;
		String fileType = fileName.substring(fileName.lastIndexOf("."));
		if (excel2003L.equals(fileType)) {
			wb = new HSSFWorkbook(inStr);
		} else if (excel2007U.equals(fileType)) {
			wb = new XSSFWorkbook(inStr);
		} else {
			throw new Exception("解析的文件格式有误！");
		}
		return wb;
	}

	public static void main(String[] args) throws Exception {

		String fileName = "11111.xlsx";
		String useSheetName = "log_api_call_202311111800";

		Map<Integer, String> resultMap = new HashMap<>();
		resultMap.put(1,"1");
		resultMap.put(2,"2");
		resultMap.put(3,"3");
		resultMap.put(4,"5");

		final File file = FileUtil.file("C:\\Users\\Administrator\\Desktop\\log_api_call_202311111800.xlsx");

		final InputStream inputStream = new FileInputStream(file);


		writeExcelNew(inputStream,fileName,useSheetName,resultMap,1,0);
	}


	public static String writeExcelNew(InputStream inputStream, String filename, String useSheetName,
									Map<Integer, String> resultMap, int columnIndex, int headerHit) throws Exception {
		Workbook work = getWorkbook(inputStream, filename);
		Sheet sheet = work.getSheet(useSheetName);
		Iterator<Row> iterator = sheet.iterator();
//		String filePath = Apps.getAppTmpPath() + File.separator + Ids.uuidString() + "." + ExcelTypeEnum.XLS.getValue();
		String filePath = "C:\\Users\\Administrator\\Desktop\\result.xlsx";
		File file = new File(filePath);
		FileOutputStream out = new FileOutputStream(file.getAbsolutePath());
		SXSSFWorkbook wb = null;
		try {
			wb = new SXSSFWorkbook();
			Sheet s = wb.createSheet(useSheetName);
			CellStyle style = wb.createCellStyle();
			Font font = wb.createFont();
			font.setColor(IndexedColors.RED.getIndex());
			style.setFont(font);
			while (iterator.hasNext()) {
				Row currentRow = iterator.next();
				Row newRow = s.createRow(currentRow.getRowNum());
				for (int i = 0; i < currentRow.getLastCellNum(); i++) {
					Cell oldCell = currentRow.getCell(i);
					Cell newCell = newRow.createCell(i);
					if (oldCell != null) {
						switch (oldCell.getCellType()) {
							case STRING:
								newCell.setCellValue(oldCell.getStringCellValue());
								break;
							case NUMERIC:
								newCell.setCellValue(oldCell.getNumericCellValue());
								break;
							case BOOLEAN:
								newCell.setCellValue(oldCell.getBooleanCellValue());
								break;
							case FORMULA:
								newCell.setCellFormula(oldCell.getCellFormula());
								break;
							default:
								break;
						}
					}
				}
				// Add custom handling for your resultMap
				String cellValue = Optional.ofNullable(resultMap.get(currentRow.getRowNum())).orElse("");
				Cell errorCell = newRow.createCell(columnIndex + 1, CellType.STRING);
				if (currentRow.getRowNum() == headerHit) {
					errorCell.setCellValue("错误");
				} else {
					errorCell.setCellValue(cellValue);
					errorCell.setCellStyle(style);
				}
			}
			wb.write(out);
			out.flush();
		} catch (Exception e) {
			throw new Exception(e);
		} finally {
			if (wb != null) {
				wb.dispose();
			}
			IOUtils.closeQuietly(out);
			IOUtils.closeQuietly(inputStream);
		}
		return filePath;
	}

}