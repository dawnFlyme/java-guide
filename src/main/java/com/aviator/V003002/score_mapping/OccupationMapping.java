package com.aviator.V003002.score_mapping;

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

public class OccupationMapping {
    private static final Logger LOGGER = LoggerFactory.getLogger(OccupationMapping.class);
    static Map<String, Integer> OCCUPATION_MAP = new HashMap<>(1000);

    //提前缓存高风险职业mapping表
    static {
        try {
            String inMapping = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003002\\score_mapping\\occupation\\occupation_convert.csv", StandardCharsets.UTF_8);

            String[] tmp = inMapping.split("\n", -1);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String cpuserevaInsA11 = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                OCCUPATION_MAP.put(cpuserevaInsA11, Integer.valueOf(val));
            }
            LOGGER.info("[OccupationMapping] OCCUPATION_MAP size is {}", OCCUPATION_MAP.size());
        } catch (Exception e) {
            LOGGER.info("[OccupationMapping] OCCUPATION_MAP init failed is {}", e.getMessage());
        }
    }

    public static Integer getVal(String key) {
        if (StrUtil.isBlank(key)){
            return 0;
        }
        return OCCUPATION_MAP.getOrDefault(key, 0);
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

    private static String readFileToString() {
        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource resource = resourceLoader.getResource("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003002\\score_mapping\\occupation\\occupation_convert.csv");
        return asString(resource);
    }
}
