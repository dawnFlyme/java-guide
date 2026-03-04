package com.yinshu;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.datasource.DsUnifiedDetail;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

public class DsDataMerge {
    public static void main(String[] args) {
        System.out.println("hello world");


        ExcelReader reader1 = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光地区数据查询_20260119154603.xlsx", 0);

        List<DsData> allData = reader1.readAll(DsData.class);

        ExcelReader reader2 = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光地区数据查询_20260119154603.xlsx", 1);

        List<DsData> areaData = reader2.readAll(DsData.class);

        areaData = areaData.stream().peek(x -> {
            String idCard = x.getIdCard();
            String name = x.getName();
            x.setIdMd5(SecureUtil.md5(idCard));
            x.setNameMd5(SecureUtil.md5(name));
        }).collect(Collectors.toList());

        ExcelReader reader3 = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光地区数据查询_20260119154603.xlsx", 2);

        List<DsData> ltV3Data = reader3.readAll(DsData.class);


        for (DsData allDatum : allData) {
            String name = allDatum.getName();
            String idCard = allDatum.getIdCard();

            String medicalSummary = allDatum.getMedicalSummary();

            List<DsUnifiedDetail> dsUnifiedDetailList = JacksonUtil.parseList(medicalSummary, DsUnifiedDetail.class);

            DsData dsData = areaData.stream().filter(x -> x.getIdMd5().equals(allDatum.getIdCard()) && x.getNameMd5().equals(allDatum.getName())).findFirst().orElse(null);
            if (dsData != null) {
               dsUnifiedDetailList.addAll(JacksonUtil.parseList(dsData.getMedicalSummary(), DsUnifiedDetail.class));
            }
            DsData ltDsData = ltV3Data.stream().filter(x -> x.getIdCard().equals(allDatum.getIdCard()) && x.getName().equals(allDatum.getName())).findFirst().orElse(null);
            if (ltDsData != null) {
                dsUnifiedDetailList.addAll(JacksonUtil.parseList(ltDsData.getMedicalSummary(), DsUnifiedDetail.class));
            }
            allDatum.setMedicalSummary(JacksonUtil.toJsonStr(dsUnifiedDetailList));
        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/yinshu/阳光合并_20260119154603.xlsx");
        writer.write(allData);
        writer.close();

    }


    @Data
    public static class DsData {
        private String idCard;
        private String name;
        private String idMd5;
        private String nameMd5;
        private String medicalSummary;
    }


}
