package com.excel.easyexcel;

import cn.hutool.core.io.FileUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V006001.V006001_Test;
import com.aviator.expression.AviatorInit;
import com.datasource.DsUnifiedDetail;
import com.dsjson.DataSourceCode;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HuToolExcelReadTest {
    public static void main(String[] args) throws Exception {

        String avPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V006001\\life_v006001.av";
        AviatorInit.Init();
        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        String filePath = "C:\\Users\\Administrator\\Desktop\\医疗_金豆零图因数_非保障类rst(1).xlsx";
        String fileRes = "C:\\Users\\Administrator\\Desktop\\test2_result.xlsx";

        final ExcelReader reader = ExcelUtil.getReader(filePath);
        final ExcelWriter writer = ExcelUtil.getWriter(fileRes);

        final List<Map<String, Object>> maps = reader.readAll();


        for (Map<String, Object> medexMap : maps) {
            Map<String, Map<String, Object>> outputMapScore = new HashMap<>();
            final List<String> dsDataKey = new ArrayList<>(medexMap.keySet()).stream().filter(x -> x.contains("_")).collect(Collectors.toList());

            final List<String> excelDsKeyList = dsDataKey.stream().map(x -> {
                final int underLineLastIndex = x.lastIndexOf("_");
                return x.substring(0, underLineLastIndex);
            }).distinct().collect(Collectors.toList());

            for (String dsKey : excelDsKeyList) {
                Map<String, Object> dsMap = new HashMap<>();
                for (String dsMapKey : dsDataKey) {
                    if (dsMapKey.startsWith(dsKey)) {
                        final int underLineLastIndex = dsMapKey.lastIndexOf("_");
                        String dsAttr = dsMapKey.substring(underLineLastIndex + 1);
                        if (dsAttr.equals("DsDetail")) {
                            final Object so = medexMap.get(dsMapKey);
                            if (so != null){
                                final List<DsUnifiedDetail> unifiedDetails = JacksonUtil.parseList(so.toString(), DsUnifiedDetail.class);
                                dsMap.put(dsAttr, unifiedDetails);
                            }
                        } else {
                            dsMap.put(dsAttr, medexMap.get(dsMapKey));
                        }
                    }
                }
                if (!dsMap.isEmpty()) {
                    outputMapScore.put(dsKey, dsMap);
                }
            }


        }



        System.out.println(maps);

        writer.write(maps);
        writer.close();
    }


}
