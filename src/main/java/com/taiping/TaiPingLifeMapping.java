package com.taiping;

import cn.hutool.core.io.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import org.springframework.util.FileCopyUtils;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

public class TaiPingLifeMapping {
    private static final Logger LOGGER = LoggerFactory.getLogger(TaiPingLifeMapping.class);
    static Map<String, String> DISEASE_ICD_MAP = new HashMap<>(50000);
    static Map<String, String> DISEASE_NAME_MAP = new HashMap<>(50000);

    static {
        try {
            String inMapping = FileUtil.readUtf8String("E:\\ALearn\\java-guide\\src\\main\\java\\com\\taiping\\diagnosis_mapping.csv");
            String[] tmp = inMapping.split("\n", -1);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String icdCode = cleanStr(tmp3[0]);
                String icdName = cleanStr(tmp3[1]);
                DISEASE_ICD_MAP.put(icdCode, icdName);
                DISEASE_NAME_MAP.put(icdName, icdCode);

            }
            System.out.println(1111);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Map<String, String> getDiseaseIcdMap() {
        return DISEASE_ICD_MAP;
    }

    public static Map<String, String> getDiseaseNameMap() {
        return DISEASE_NAME_MAP;
    }


    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }



}
