package com.aviator.V003002.icdconvert;


import cn.hutool.core.io.FileUtil;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class ClaimUtils {

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    static Map<String, Map<String, String>> CLAIM_CONVERT_MAP = new HashMap<>();

    static {

        for (ClaimConvertEnum value : ClaimConvertEnum.values()) {
            String ruleCode = value.getCode();

            String icdMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/icdconvert/"+ruleCode+"_score_convert.csv", StandardCharsets.UTF_8);


            String[] tmp = icdMapping.split("\n", -1);
            Map<String, String> icdMap = new HashMap<>(tmp.length);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String key = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                icdMap.put(key, val);
            }
            CLAIM_CONVERT_MAP.put(ruleCode, icdMap);
        }
    }


    public static String getIcdMappingScore(String keyScore) {
        return getMappingValue(ClaimConvertEnum.ICD.getCode(), keyScore);
    }

    public static String getCostMappingScore(String keyScore) {
        return getMappingValue(ClaimConvertEnum.COST.getCode(), keyScore);
    }

    public static String getMappingValue(String ruleSourceCode, String keyScore) {
        return CLAIM_CONVERT_MAP.get(ruleSourceCode).getOrDefault(keyScore, null);
    }

    public static Map<String, String> getCostMappingMap() {
        return CLAIM_CONVERT_MAP.get(ClaimConvertEnum.COST.getCode());
    }
}
