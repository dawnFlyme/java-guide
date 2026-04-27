package com.aviator.V003002.icdconvert;

import cn.hutool.core.io.FileUtil;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import static java.nio.charset.StandardCharsets.UTF_8;

public class DsIcdCodeAndScoreConvert {

    private static final Logger LOGGER = LoggerFactory.getLogger(DsIcdCodeAndScoreConvert.class);
    static HashBiMap<String, String> ICD_SCORE_MAP2 = HashBiMap.create();


    static {

        String icdMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/icdconvert/icd_code_convert.csv", StandardCharsets.UTF_8);

        String[] tmp = icdMapping.split("\n", -1);
        for (String tmp2 : tmp) {
            String[] tmp3 = tmp2.split("\t");
            String key = cleanStr(tmp3[0]);
            String val = cleanStr(tmp3[1]);
            ICD_SCORE_MAP2.put(key, val);
        }
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }


    public static String getIcdScoreByCode(String keyCode) {
        if (StringUtils.isNotBlank(keyCode) && keyCode.length() > 3) {
            keyCode = keyCode.substring(0, 3);
        }
        return ICD_SCORE_MAP2.getOrDefault(keyCode, "30");
    }

    public static String getIcdCodeByScore(String keyScore) {
        return ICD_SCORE_MAP2.inverse().getOrDefault(keyScore, "");
    }


    public static void main(String[] args) {
        System.out.println(getIcdScoreByCode("A07"));
        System.out.println(getIcdCodeByScore("67.005"));

        final BiMap<String, String> inverse = ICD_SCORE_MAP2.inverse();
    }

}
