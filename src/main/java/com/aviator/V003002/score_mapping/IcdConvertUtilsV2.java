package com.aviator.V003002.score_mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.text.csv.CsvReader;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IcdConvertUtilsV2 {
    private static final Logger LOGGER = LoggerFactory.getLogger(IcdConvertUtilsV2.class);
    static Table<String, String, String> INSURANCE_ICD_MAP = HashBasedTable.create();

    static {

        for (RuleSourceCodeV2 value : RuleSourceCodeV2.values()) {
            String ruleCode = value.getCode();
            String icdMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/score_mapping/"+ruleCode+"_icd_convert.csv", StandardCharsets.UTF_8);

            String[] tmp = icdMapping.split("\n", -1);
            //取第一行表头 过滤掉一列的key
            List<String> headerList = Arrays.stream(tmp[0].split("\t")).map(IcdConvertUtilsV2::cleanStr).skip(1).collect(Collectors.toList());
            for (int i = 1; i < tmp.length; i++) {
                List<String> icdList = Arrays.stream(tmp[i].split("\t")).map(IcdConvertUtilsV2::cleanStr).collect(Collectors.toList());

                //需要mapping的列
                final int total = icdList.size() - 1;
                for (int j = 0; j < total; j++) {
                    final String header = headerList.size() > j ? "_" + headerList.get(j) : "";
                    //第一列为icd key,其余列为mapping的值
                    INSURANCE_ICD_MAP.put(ruleCode + header, icdList.get(0), icdList.get(j + 1));
                }
            }
        }
        System.out.println(INSURANCE_ICD_MAP.rowKeySet());
        LOGGER.info("[IcdConvertUtilsV2] rowKeySet is {}, map size is {}", INSURANCE_ICD_MAP.rowKeySet(), INSURANCE_ICD_MAP.size());
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    public static String getMappingScore(String ruleSourceCode, String keyScore) {
        final String value = INSURANCE_ICD_MAP.get(ruleSourceCode, keyScore);
        return value != null ? value : keyScore;
    }

}
