package com.aviator.V003002.mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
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
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

@Component
public class OccupationNameMapping {
    private static final Logger LOGGER = LoggerFactory.getLogger(OccupationNameMapping.class);
    static Map<String, String> OCCUPATION_NAME_MAP = new HashMap<>(1000);
    static {
        try {
            String inMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/occupation/occupation_code_mapping.csv", StandardCharsets.UTF_8);

            String[] tmp = inMapping.split("\n", -1);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String code = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                OCCUPATION_NAME_MAP.put(code, val);
            }
            LOGGER.info("[OccupationMapping] OCCUPATION_NAME_MAP size is {}", OCCUPATION_NAME_MAP.size());
        } catch (Exception e) {
            LOGGER.info("[OccupationMapping] OCCUPATION_NAME_MAP init failed is {}", e.getMessage());
        }
    }

    public static String getVal(String key) {
        if (StrUtil.isBlank(key)) {
            return "";
        }
        return OCCUPATION_NAME_MAP.getOrDefault(key, "");
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }


    private static String asString(Resource resource) {
        try (Reader reader = new InputStreamReader(resource.getInputStream(), UTF_8)) {
            return FileCopyUtils.copyToString(reader);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

}
