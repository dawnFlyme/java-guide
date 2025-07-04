package com.aviator.V003002.icdconvert;

import cn.hutool.core.io.FileUtil;
import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

public class HuaTaiCostConvert {

    private static final Logger LOGGER = LoggerFactory.getLogger(HuaTaiCostConvert.class);

    private static final RangeMap<Double, Double> RANGEMAP1 = TreeRangeMap.create();
    private static final RangeMap<Double, Double> RANGEMAP2 = TreeRangeMap.create();

    static {
        String icdMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/icdconvert/cost_score_convert.csv", "UTF-8");
        final List<String> riskPoints = Arrays.asList(icdMapping.split("\n", -1));

        for (int i = riskPoints.size() - 1; i >= 0; i--) {
            final String tmp = riskPoints.get(i);
            String[] tmp11 = tmp.split("\t");
            String cost = cleanStr(tmp11[0]);
            String ratio1 = cleanStr(tmp11[1]);
            String ratio2 = cleanStr(tmp11[2]);
            if (i == 0) {
                LOGGER.info("RANGEMAP1 [0,{}) : {}", cost, ratio1);
                RANGEMAP1.put(Range.atLeast(Double.parseDouble(cost)), Double.valueOf(ratio1));
                LOGGER.info("RANGEMAP2 [0,{}) : {}", cost, ratio2);
                RANGEMAP2.put(Range.atLeast(Double.parseDouble(cost)), Double.valueOf(ratio2));
            } else if (i == riskPoints.size() - 1){
                LOGGER.info("RANGEMAP1 [{},+) : {}", cost, ratio1);
                RANGEMAP1.put(Range.greaterThan(Double.parseDouble(cost)), Double.valueOf(ratio1));
                LOGGER.info("RANGEMAP2 [{},+) : {}", cost, ratio1);
                RANGEMAP2.put(Range.greaterThan(Double.parseDouble(cost)), Double.valueOf(ratio2));
            }else {
                final String tmp2 = riskPoints.get(i - 1);
                String[] tmp22 = tmp2.split("\t");
                String cost2 = cleanStr(tmp22[0]);
                String ratio11 = cleanStr(tmp22[1]);
                String ratio22 = cleanStr(tmp22[2]);
//                LOGGER.info("RANGEMAP1 [{},{}) : {}", cost2,cost, ratio11);
                RANGEMAP1.put(Range.closedOpen(Double.parseDouble(cost2), Double.parseDouble(cost)), Double.valueOf(ratio11));

//                LOGGER.info("RANGEMAP2 [{},{}) : {}", cost2,cost, ratio22);
                RANGEMAP2.put(Range.closedOpen(Double.parseDouble(cost2), Double.parseDouble(cost)), Double.valueOf(ratio22));
            }
        }
        LOGGER.info("[HuaTaiCostConvert] init success");
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }



    public static Double convertToScoreV1(Double key) {
        if (key == null) {
            return -1.0;
        }
        return RANGEMAP1.get(key);
    }

    public static Double convertToScoreV2(Double key) {
        if (key == null) {
            return -1.0;
        }
        return RANGEMAP2.get(key);
    }
}
