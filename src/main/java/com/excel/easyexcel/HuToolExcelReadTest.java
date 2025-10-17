package com.excel.easyexcel;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.V006001.V006001_Test;
import com.aviator.expression.AviatorInit;
import com.datasource.DsUnifiedDetail;
import com.datasource.util.DsDetailDealUtil;
import com.dsjson.DataSourceCode;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HuToolExcelReadTest {
    public static void main(String[] args) throws Exception {

        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V006001/life_v006001_v2.av";
        AviatorInit.Init();
        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        String filePath = "/Users/xiaofei.zhang/Desktop/rule_result_20251014145854.xlsx";
        String fileRes = "/Users/xiaofei.zhang/Desktop/test2_result.xlsx";

        final ExcelReader reader = ExcelUtil.getReader(filePath);
        final ExcelWriter writer = ExcelUtil.getWriter(fileRes);

        final List<Map<String, Object>> maps = reader.readAll();


        for (Map<String, Object> medexMap : maps) {


            //获取投保时间
            String insureTime = medexMap.get("insureTime") != null ? medexMap.get("insureTime").toString() : "";
            LocalDate insureTimeDate;
            if (!insureTime.isEmpty()){
               insureTime = insureTime.substring(0, 10);
                insureTimeDate = LocalDate.parse(insureTime);
                System.out.println( insureTimeDate);
            } else {
                insureTimeDate = null;
            }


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
                                List<DsUnifiedDetail> unifiedDetails = JacksonUtil.parseList(so.toString(), DsUnifiedDetail.class);
                                //获取投保时间之前的医疗数据
                                if (insureTimeDate != null){
                                    unifiedDetails = unifiedDetails.stream().filter(x -> {
                                        final String clinicDate = x.getClinicDate();
                                        //没有就诊日期则纳入医疗数据
                                        if (StrUtil.isBlank(clinicDate)){
                                            return true;
                                        }
                                        final LocalDate clinicDateDate = LocalDate.parse(clinicDate);
                                        return clinicDateDate.isBefore(insureTimeDate);
                                    }).collect(Collectors.toList());
                                }
                                DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(unifiedDetails);
                                Map<String, Object> newMap = JacksonUtil.parseObject(unifiedRuleParam, Map.class);
                                newMap.put(dsAttr, unifiedDetails);
                                dsMap.putAll(newMap);
                            }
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
