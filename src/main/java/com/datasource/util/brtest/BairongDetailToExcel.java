package com.datasource.util.brtest;

import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.text.csv.CsvWriter;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.poi.excel.ExcelUtil;
import com.util.JacksonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class BairongDetailToExcel {

    private static final Logger log = LoggerFactory.getLogger(BairongDetailToExcel.class);


    public static void main(String[] args) {

        List<TestData> testData = ExcelUtil.getReader("/Users/xiaofei.zhang/Desktop/bairongEx.xlsx").readAll(TestData.class);

        List<Map<String, Object>> scoreData = new ArrayList<>();

        for (int i = 0; i < testData.size(); i++) {
            TestData testDatum = testData.get(i);
            BairongResultV2 result = JacksonUtil.parseObject(testDatum.getResponse(), BairongResultV2.class);

            Map<String, Object> scoreMap = new LinkedHashMap<>();
            scoreMap.put("idMd5", testDatum.getIdmd5());
            BehavioRiskFz behavioRiskFz = result.getBehavioRiskFz();

            if (behavioRiskFz != null) {
                behavioRiskFz.getAdditionalProperties().clear();
                scoreMap.putAll(JacksonUtil.parseObject(behavioRiskFz, Map.class));
                System.out.println(scoreMap);
            }

            scoreData.add(scoreMap);
        }

        CsvWriter csvWriter = CsvUtil.getWriter("/Users/xiaofei.zhang/Documents/brtest.csv", CharsetUtil.CHARSET_UTF_8);


        scoreData.sort((map1, map2) -> map2.size() - map1.size());

        List<String> allKey = new ArrayList<>(scoreData.get(0).keySet());

        List<Map<String, Object>> collect = scoreData.stream().map(map -> {

            Map<String, Object> newMap = new HashMap<>();
            allKey.forEach(key -> {
                Object value = map.get(key);
                newMap.put(key, value != null ? value : "");
            });
            return newMap;
        }).collect(Collectors.toList());

        System.out.println("------------------------------");

        collect.stream().forEach(System.out::println);

        csvWriter.writeBeans(collect);


    }

    private static void buildScoreMap(Map<String, String> batchScoreData, Map<String, Map<String, Object>> outputMapScore) {
        if (outputMapScore != null) {
            Set<String> dataSourceKeySet = outputMapScore.keySet();
            for (String dsKey : dataSourceKeySet) {
                Map<String, Object> scoreMap = outputMapScore.get(dsKey);
                if (scoreMap == null) {
                    continue;
                }
                for (Map.Entry<String, Object> entry : scoreMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key.equals("DsDetail")) {
                        batchScoreData.put(dsKey + "_" + key, value != null ? JacksonUtil.toJsonStr(value) : "");
                    } else {
                        batchScoreData.put(dsKey + "_" + key, value != null ? String.valueOf(value) : "");
                    }
                }
            }
        }
    }


    public static class TestData {
        private String idmd5;
        private String response;


        public String getIdmd5() {
            return idmd5;
        }

        public void setIdmd5(String idmd5) {
            this.idmd5 = idmd5;
        }

        public String getResponse() {
            return response;
        }

        public void setResponse(String response) {
            this.response = response;
        }
    }

}
