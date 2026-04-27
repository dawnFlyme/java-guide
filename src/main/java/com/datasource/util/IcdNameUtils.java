package com.datasource.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.text.csv.CsvReader;
import com.aviator.V003002.icdconvert.ClaimConvertEnum;
import com.aviator.V003002.icdconvert.ClaimUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class IcdNameUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(ClaimUtils.class);

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    static Map<String,  String> CLAIM_CONVERT_MAP = new HashMap<>();

    static {

            String icdMapping = FileUtil.readUtf8String("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/icdconvert/icd_score_convert.csv");
            String[] tmp = icdMapping.split("\n", -1);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String key = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                CLAIM_CONVERT_MAP.put(key, val);
            }
    }


    public static String getIcdNameByScore(String keyScore) {
        return CLAIM_CONVERT_MAP.getOrDefault(keyScore,"");
    }


}
