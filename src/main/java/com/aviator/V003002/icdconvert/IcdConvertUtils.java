package com.aviator.V003002.icdconvert;

import cn.hutool.core.io.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class IcdConvertUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(IcdConvertUtils.class);

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    static Map<String, Map<String, String>> INSURANCE_ICD_MAP = new HashMap<>();

    static {

        for (RuleSourceCode value : RuleSourceCode.values()) {

            String ruleCode = value.getCode();
            String icdMapping = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003002\\icdconvert\\"+ruleCode+"_icd_convert.csv", StandardCharsets.UTF_8);


            String[] tmp = icdMapping.split("\n", -1);
            Map<String, String> icdMap = new HashMap<>(tmp.length);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String key = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                icdMap.put(key, val);
            }
            LOGGER.info("[IcdConvertUtils] ruleCode is {}, map size is {}", ruleCode, icdMap.size());
            INSURANCE_ICD_MAP.put(ruleCode, icdMap);
        }
    }


    public static String getLifeMappingScore(String keyScore) {
        return getMappingScore(RuleSourceCode.LIFE.getCode(), keyScore);
    }

    public static String getCIMappingScore(String keyScore) {
        return getMappingScore(RuleSourceCode.LIFE.getCode(), keyScore);
    }

    public static String getPAMappingScore(String keyScore) {
        return getMappingScore(RuleSourceCode.LIFE.getCode(), keyScore);
    }

    public static String getMedexMappingScore(String keyScore) {
        return getMappingScore(RuleSourceCode.LIFE.getCode(), keyScore);
    }

    public static String getMappingScore(String ruleSourceCode, String keyScore) {
        return INSURANCE_ICD_MAP.get(ruleSourceCode).getOrDefault(keyScore, keyScore);
    }
}
