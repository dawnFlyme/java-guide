package com.datasource.util;

import cn.hutool.core.io.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class IcdCodeAndScoreConvertUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(IcdCodeAndScoreConvertUtils.class);

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    static Map<String, String> ICD_CODE_MAP = new HashMap<>();

    static Map<String, String> ICD_SCORE_MAP = new HashMap<>();

    static {
        String icdMapping = FileUtil.readUtf8String("E:\\ALearn\\java-guide\\src\\main\\java\\com\\datasource\\util\\icd_code_convert.csv");
        String[] tmp = icdMapping.split("\n", -1);
        for (String tmp2 : tmp) {
            String[] tmp3 = tmp2.split("\t");
            String key = cleanStr(tmp3[0]);
            String val = cleanStr(tmp3[1]);
            ICD_CODE_MAP.put(key, val);
            ICD_SCORE_MAP.put(val, key);
        }
    }

    public static String getIcdScoreByCode(String keyCode) {
        return ICD_CODE_MAP.getOrDefault(keyCode, "");
    }

    public static String getIcdCodeByScore(String keyScore) {
        return ICD_SCORE_MAP.getOrDefault(keyScore, "");
    }
}
