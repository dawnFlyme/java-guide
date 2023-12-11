package com.excel.easyexcel;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import cn.hutool.poi.excel.sax.handler.RowHandler;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.encrypt.AesUtils;
import com.util.JacksonUtil;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExcelReadTest {
    public static void main(String[] args) throws Exception {

        String filePath = "C:\\Users\\Administrator\\Desktop\\20231124test.xlsx";
        EasyExcel.read(filePath,CellStyleDto.class, new TextReadListener()).sheet().doRead();
    }

    static class TextReadListener extends AnalysisEventListener<CellStyleDto> {
        @Override
        public void invoke(CellStyleDto data, AnalysisContext context) {
            System.out.println(JacksonUtil.toJsonStr(data));
        }

        @Override
        public void doAfterAllAnalysed(AnalysisContext context) {
            // 所有数据解析完成后的操作
        }
    }

}
