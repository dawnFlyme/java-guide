package com.opencv;

import cn.hutool.core.io.FileUtil;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class OpenFileTest {

    private final static String DATA_PATH = "/Users/xiaofei.zhang/Downloads/export_getSunshineRecords.0.log";
    private final static String DATA_PATH2 = "/Users/xiaofei.zhang/Downloads/export_getSunshineRecords.1.log";


    public static void main(String[] args) {

        final List<String> lines = FileUtil.readLines(DATA_PATH, "utf-8");
        final List<String> lines2 = FileUtil.readLines(DATA_PATH2, "utf-8");

        System.out.println(lines.size());
        System.out.println(lines2.size());
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

         List<String> idMd5List = new ArrayList<>();
        for (String line : lines) {
            if (line.contains("SunshineQueryDto")){
                int idMd5Index = line.indexOf("idMd5") + 6;
                String idMd5 = line.substring(idMd5Index, idMd5Index + 32);
                idMd5List.add(idMd5);
            }
        }

        for (String line : lines2) {
            if (line.contains("SunshineQueryDto")){
                int idMd5Index = line.indexOf("idMd5") + 6;
                String idMd5 = line.substring(idMd5Index, idMd5Index + 32);
                idMd5List.add(idMd5);
            }
        }

        StringBuilder stringBuilder = new StringBuilder();
        idMd5List.stream().distinct().forEach(idMd5 -> {
            stringBuilder.append("'").append(idMd5).append("',");

        });

        System.out.println(stringBuilder);
    }
}

