package com.datasource.util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.text.csv.CsvWriter;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.datasource.DsUnifiedDetail;
import com.dsjson.DataSourceCode;
import com.google.common.base.Throwables;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static com.datasource.util.DsDetailDealUtil.buildUnifiedRuleParam;

public class RiskDetailToExcel {

    private static final Logger log = LoggerFactory.getLogger(RiskDetailToExcel.class);


    public static void main(String[] args) {
        String str = "[{\"clinicDate\":\"2022-08-05\",\"dischDate\":\"2022-08-17\",\"medicalType\":\"住院\",\"diagnosticName\":\"脂肪肝/前列腺钙化灶/胆囊息肉/高血压病3级\",\"diagnosticCode\":\"K76.000/R93.802/K82.802/I10.x00x031\",\"diagnosticScore\":\"73.005/30.086/56.003/82.001\",\"hospitalName\":\"咸阳市中心医院\",\"hospitalCode\":null,\"cost\":24577.0}]";


        List<TestData> testData = ExcelUtil.getReader("/Users/xiaofei.zhang/Documents/LingtuTestData.xls").readAll(TestData.class);

        List<Map<String, String>> scoreData = new ArrayList<>();

        for (int i = 0; i < testData.size(); i++) {
            TestData testDatum = testData.get(i);
            List<DsUnifiedDetail> list = JacksonUtil.parseList(testDatum.getRiskDetail(), DsUnifiedDetail.class);
            final DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = buildUnifiedRuleParam(list);

            final Map map = JacksonUtil.parseObject(unifiedRuleParam, Map.class);
            map.put("DsDetail", list);

            final Map hashMap = new HashMap<>();
            hashMap.put("lingtu_v3", map);

            System.out.println(JacksonUtil.toJsonStr(hashMap));

            Map<String, String> batchScoreData = new LinkedHashMap<>();
            batchScoreData.put("idCard", testDatum.getIdMd5());
            if (i % 2 == 0) {
                buildScoreMap(batchScoreData, hashMap);
            }
            scoreData.add(batchScoreData);
        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Documents/LingtuTestDataRsp.xlsx");
        writer.write(scoreData);
        writer.flush();

        CsvWriter csvWriter = CsvUtil.getWriter("/Users/xiaofei.zhang/Documents/LingtuTestDataRsp.csv", CharsetUtil.CHARSET_UTF_8);
        scoreData.sort((map1, map2) -> map2.size() - map1.size());


//        ArrayList<String> collect = Lists.newArrayList("test1","test2");
//        csvWriter.writeHeaderLine(collect.toArray(new String[0]));
        csvWriter.writeBeans(scoreData);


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


    public class TestData {
        private String idMd5;
        private String riskDetail;

        public String getIdMd5() {
            return idMd5;
        }

        public void setIdMd5(String idMd5) {
            this.idMd5 = idMd5;
        }

        public String getRiskDetail() {
            return riskDetail;
        }

        public void setRiskDetail(String riskDetail) {
            this.riskDetail = riskDetail;
        }
    }

}
