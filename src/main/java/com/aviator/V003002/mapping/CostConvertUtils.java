package com.aviator.V003002.mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.score_mapping.CostRuleCode;
import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
public class CostConvertUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(CostConvertUtils.class);

    private static final Map<String, RangeMap<Double, Double>> HOSPITAL_COST_MAP = new HashMap<>();

    private static final Map<String, RangeMap<Double, Double>> OUTPATIENT_COST_MAP = new HashMap<>();


    private static final String HPL_KEY = "hpl";

    private static final String OUT_KEY = "opa";

    static {

        for (CostRuleCode value : CostRuleCode.values()) {
            RangeMap<Double, Double> hplRangeMap = TreeRangeMap.create();
            RangeMap<Double, Double> optRangeMap = TreeRangeMap.create();

            String ruleCode = value.getCode();
            String fileName = "cost_" + ruleCode + "_convert.csv";
            String strMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/cost/"+fileName, StandardCharsets.UTF_8);

            String[] tmp = strMapping.split("\n", -1);
            for (int i = 1; i < tmp.length; i++) {
                String s = tmp[i];
                String[] tmp11 = s.split("\t");
                String range = cleanStr(tmp11[0]);
                String hplScore = cleanStr(tmp11[1]);
                String optScore = cleanStr(tmp11[2]);
                if (range.equals("0")) {
                    hplRangeMap.put(Range.singleton(0.0), 0.0);
                    optRangeMap.put(Range.singleton(0.0), 0.0);
                } else if (range.contains("-")) {
                    String[] split = range.split("-");
                    hplRangeMap.put(Range.openClosed(Double.parseDouble(split[0]), Double.parseDouble(split[1])), Double.valueOf(hplScore));
                    optRangeMap.put(Range.openClosed(Double.parseDouble(split[0]), Double.parseDouble(split[1])), Double.valueOf(optScore));
                } else if (range.contains(">")) {
                    String gthan = range.replace(">", "");
                    hplRangeMap.put(Range.greaterThan(Double.parseDouble(gthan)), Double.valueOf(hplScore));
                    optRangeMap.put(Range.greaterThan(Double.parseDouble(gthan)), Double.valueOf(optScore));
                }
            }
            HOSPITAL_COST_MAP.put(ruleCode, hplRangeMap);
            OUTPATIENT_COST_MAP.put(ruleCode, optRangeMap);
        }

        LOGGER.info("[CostConvertUtils] init success");
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    public static Double convertToScore(String ruleCode, String type, Double cost) {
        if (StrUtil.isBlank(ruleCode) || StrUtil.isBlank(type) || cost == null) {
            return 0.0;
        }

        if (HPL_KEY.equals(type)) {
            return HOSPITAL_COST_MAP.get(ruleCode).get(cost);
        }

        if (OUT_KEY.equals(type)) {
            return OUTPATIENT_COST_MAP.get(ruleCode).get(cost);
        }
        return 0.0;
    }


}
