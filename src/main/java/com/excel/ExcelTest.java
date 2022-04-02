package com.excel;

import cn.hutool.core.util.IdUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ExcelTest {
    public static void main(String[] args) {

        List<Map<String, String>> scoreDatas = new ArrayList<>();


        Map<String, String> batchScoreData = new LinkedHashMap<>();
        batchScoreData.put("IdMd5", "123");
        batchScoreData.put("NameMd5", "123");
        batchScoreData.put("PhoneMd5", "123");
        batchScoreData.put("InsureProvince", "123");
        batchScoreData.put("Sex", "1");
        batchScoreData.put("Birthday", "123");
        batchScoreData.put("InsureTime", "123");
        batchScoreData.put("jindou_score1", "123");
        batchScoreData.put("jindou_score2", "123");


        scoreDatas.add(batchScoreData);


        Map<String, String> batchScoreData2 = new LinkedHashMap<>();
        batchScoreData2.put("IdMd5", "qwe1");
        batchScoreData2.put("NameMd5", "qwe1");
        batchScoreData2.put("PhoneMd5", "qwe1");
        batchScoreData2.put("InsureProvince", "qwe1");
        batchScoreData2.put("Sex", "1");
        batchScoreData2.put("Birthday", "qwe1");
        batchScoreData2.put("InsureTime", "qwe1");
        batchScoreData2.put("jindou_score1", "qwe1");
        batchScoreData2.put("jindou_score2", "qwe1");

        scoreDatas.add(batchScoreData2);

        Map<String, String> batchScoreData4 = new LinkedHashMap<>();
        batchScoreData4.put("IdMd5", "qwe2");
        batchScoreData4.put("NameMd5", "qwe2");
        batchScoreData4.put("PhoneMd5", "qwe2");
        batchScoreData4.put("InsureProvince", "qwe2");
        batchScoreData4.put("Sex", "1");
        batchScoreData4.put("Birthday", "qwe2");
        batchScoreData4.put("InsureTime", "qwe2");
        batchScoreData4.put("yikang_score1", "qwe2");
        scoreDatas.add(batchScoreData4);


        Map<String, String> batchScoreData3 = new LinkedHashMap<>();
        batchScoreData3.put("IdMd5", "qwe3");
        batchScoreData3.put("NameMd5", "qwe3");
        batchScoreData3.put("PhoneMd5", "qwe3");
        batchScoreData3.put("InsureProvince", "qwe3");
        batchScoreData3.put("Sex", "1");
        batchScoreData3.put("Birthday", "qwe3");
        batchScoreData3.put("InsureTime", "qwe3");
        batchScoreData3.put("jindou_score1", "qwe3");
        batchScoreData3.put("jindou_score2", "qwe3");
        batchScoreData3.put("haisheng_score1", "haisheng_score3");
        batchScoreData3.put("haisheng_score2", "haisheng_score3");
        scoreDatas.add(batchScoreData3);


        List<String> collect = scoreDatas.stream().flatMap(m -> m.keySet().stream()).distinct().collect(Collectors.toList());

        System.out.println(collect);

        String finalPath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\test.xlsx";

        ExcelWriter excelWriter = ExcelUtil.getWriter(finalPath);



        excelWriter.writeHeadRow(collect);
        excelWriter.write(scoreDatas,false);

        excelWriter.close();



    }
}
