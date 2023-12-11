package com.productname.test.log;

import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.excel.ExcelField;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LogTruncator {
    public static void truncateLogFile(String filePath, String keyword) {
        try {
            // 读取原始日志文件
            File file = new File(filePath);
            BufferedReader reader = new BufferedReader(new FileReader(file));

            // 创建一个新的截取后的日志文件

            String line;
            boolean foundKeyword = false;

            List<ExcelEncrypt> list = new ArrayList<>();
            // 逐行读取原始日志文件
            while ((line = reader.readLine()) != null) {
                // 如果找到关键字，则设置标志为true，并开始截取日志
                // 使用Gson库将字符串转换为JSON

                final Map map = parseData(line);
                System.out.println(map);

                ExcelEncrypt excelEncryptDTO = JSONUtil.toBean(JSONUtil.parseObj(map), ExcelEncrypt.class);

                list.add(excelEncryptDTO);
            }

            reader.close();
            System.out.println("日志截取完成！");

            String finalPath = "C:\\Users\\Beetech\\Desktop\\signbad1027.xlsx" ;
            ExcelWriter excelWriter = ExcelUtil.getWriter(finalPath);

            Map<String, String> headerMap = buildExcelHeaderMap(ExcelEncrypt.class);
            headerMap.forEach(excelWriter::addHeaderAlias);
            excelWriter.setOnlyAlias(true);

            excelWriter.write(list, true);
            excelWriter.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> Map<String, String> buildExcelHeaderMap(Class<T> dataClazz){
        //设置表头
        return Arrays.stream(dataClazz.getDeclaredFields())
                .filter(field -> !Modifier.isStatic(field.getModifiers()) && field.isAnnotationPresent(ExcelField.class)).collect(Collectors.toMap(Field::getName, field -> {
                    ExcelField excelField = field.getAnnotation(ExcelField.class);
                    return excelField.value();
                },(k1,k2) -> k1 , LinkedHashMap::new));
    }

    private static Map<String, String> parseData(String data) {
        Map<String, String> dataMap = new HashMap<>();

        String[] pairs = data.split(",");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim();
                String value = keyValue[1].trim();
                dataMap.put(key, value);
            }
        }

        return dataMap;
}

    public static void main(String[] args) {
        String filePath = "C:\\WorkSpace\\Beetech\\Mine\\src\\main\\java\\com\\productname\\test\\log\\1027.log";
        String keyword = "IAD0VlPemmGjn7Q5";
        truncateLogFile(filePath, keyword);
    }
}
