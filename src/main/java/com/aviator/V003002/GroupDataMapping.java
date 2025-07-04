package com.aviator.V003002;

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

public class GroupDataMapping {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupDataMapping.class);
    static Map<String, String> HIGH_RISK_INDUSTRY_MAP = new HashMap<>(300);
    static Map<String, String> HIGH_RISK_AREA_MAP = new HashMap<>(200);

    static {
        try {
            //缓存高风险职业
            String inMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/group/high_risk_industry.csv",  UTF_8);
            String[] tmp = inMapping.split("\n", -1);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String code = cleanStr(tmp3[0]);
                String industryName = cleanStr(tmp3[1]);
                HIGH_RISK_INDUSTRY_MAP.put(code, industryName);
            }

            //缓存高风险地区数据
            String areaMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/group/high_risk_area.csv",  UTF_8);
            String[] areaTmp = areaMapping.split("\n", -1);
            for (String tmp2 : areaTmp) {
                String[] tmp3 = tmp2.split("\t");
                String province = cleanStr(tmp3[0]);
                if (tmp3.length == 3) {
                    String city = cleanStr(tmp3[1]);
                    String area = cleanStr(tmp3[2]);
                    HIGH_RISK_AREA_MAP.put(province + "-" + city + "-" + area, "1");
                } else if (tmp3.length == 2) {
                    String city = cleanStr(tmp3[1]);
                    HIGH_RISK_AREA_MAP.put(province + "-" + city, "1");
                } else if (tmp3.length == 1) {
                    HIGH_RISK_AREA_MAP.put(province, "1");
                }
            }
            LOGGER.info("[GroupDataMapping] HIGH_RISK_INDUSTRY_MAP size is {}", HIGH_RISK_INDUSTRY_MAP.size());
            LOGGER.info("[GroupDataMapping] HIGH_RISK_AREA_MAP size is {}", HIGH_RISK_AREA_MAP.size());
        } catch (Exception e) {
            LOGGER.info("[GroupDataMapping] init failed is {}", e.getMessage());
        }
    }

    public static Map<String, String> getHighRiskIndustryMap() {
        return HIGH_RISK_INDUSTRY_MAP;
    }

    public static Map<String, String> getHighRiskAreaMap() {
        return HIGH_RISK_AREA_MAP;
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

    private static String readFileToString(String path) {
        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource resource = resourceLoader.getResource(path);
        return asString(resource);
    }
}
