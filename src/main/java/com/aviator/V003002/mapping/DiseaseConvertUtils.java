package com.aviator.V003002.mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.score_mapping.DiseaseRuleCode;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DiseaseConvertUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(DiseaseConvertUtils.class);
    static Table<String, String, String> DISEASE_MAP = HashBasedTable.create();

    static String defaultScore = "0.0";

    static {

        for (DiseaseRuleCode value : DiseaseRuleCode.values()) {
            String ruleCode = value.getCode();
            String  fileName = "disease_" + ruleCode + "_convert.csv";
            String strMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/disease/"+fileName, StandardCharsets.UTF_8);

            String[] tmp = strMapping.split("\n", -1);
            for (String s : tmp) {
                List<String> icdList = Arrays.stream(s.split("\t")).map(DiseaseConvertUtils::cleanStr).collect(Collectors.toList());
                DISEASE_MAP.put(ruleCode, icdList.get(0), icdList.get(1));
            }
        }
        LOGGER.info("[DiseaseConvertUtils] rowKeySet is {}, map size is {}", DISEASE_MAP.rowKeySet(), DISEASE_MAP.size());
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    public static String convertToScore(String ruleSourceCode, String diseaseName) {
        if (StrUtil.isBlank(ruleSourceCode) || StrUtil.isBlank(diseaseName)){
            return defaultScore;
        }
        Map<String, String> row = DISEASE_MAP.row(ruleSourceCode);
        Set<String> diseaseKey = row.keySet();

        //按疾病名称模糊匹配
        String value = diseaseKey.stream().filter(diseaseName::contains).findFirst().map(row::get).orElse(null);
        if (value != null){
            return value;
        }

        //未匹配到将 将row中的key拆开为单个字符串 再进行contains匹配
        for (String dKey : diseaseKey) {
            List<String> singleCharList = dKey.chars().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.toList());
            if (singleCharList.stream().allMatch(diseaseName::contains)) {
                return row.get(dKey);
            }
        }
        return defaultScore;
    }
}
