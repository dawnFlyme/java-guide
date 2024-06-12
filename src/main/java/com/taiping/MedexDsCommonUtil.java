package com.taiping;

import com.aviator.V003002.icdconvert.ClaimUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MedexDsCommonUtil {

    /**
     * 查询icd疾病名称
     *
     * @param icdScore icd分数
     * @return {@code List<String>}
     */
    public static List<String> queryIcdName(String icdScore) {
        List<String> icdNames = new ArrayList<>();
        final String[] split = icdScore.split("/");
        for (String score : split) {
            int point = score.indexOf(".");
            String dealScore = point >= 0 ? score.replaceAll("0+$", "") : score;
            final String icdName = ClaimUtils.getIcdMappingScore(dealScore);
            if (StringUtils.isNotBlank(icdName)) {
                icdNames.add(icdName);
            }
        }
        return icdNames;
    }

    /**
     * 查询花费数据
     *
     * @param costScore 成本分
     * @return {@code String}
     */
    public static String queryCostInfo(String costScore) {
        costScore = Double.valueOf(costScore).intValue() + "";
        return ClaimUtils.getCostMappingScore(costScore);
    }



    public static String queryIcdNameByScore(String icdScore) {
        return String.join("/", queryIcdName(icdScore));
    }
}
