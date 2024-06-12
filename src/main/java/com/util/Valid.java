package com.util;

import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.icdconvert.ClaimUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Valid {
    public static void main(String[] args) {

        String a = "32.081|32.081|32.081|32.081|82.004|88.005|32.081|32.081|32.081|88.005";
        String b = "88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004|88.005/82.004";


        System.out.println(getIcdName(a));
        System.out.println(getIcdName(b));

    }

    private static List<String> getIcdName(String icdScore) {
        if (StrUtil.isNotBlank(icdScore)) {
            //取数据
            final String[] split = icdScore.split("\\|");
            return Arrays.stream(split).limit(5).filter(StrUtil::isNotBlank).map(x -> Arrays.stream(x.split("/")).filter(StrUtil::isNotBlank).distinct().collect(Collectors.toList()))
                    .flatMap(List::stream).map(score -> {
                        int point = score.indexOf(".");
                        String dealScore = point >= 0 ? score.replaceAll("0+$", "") : score;
                        return ClaimUtils.getIcdMappingScore(dealScore);
                    }).filter(StrUtil::isNotBlank).distinct().collect(Collectors.toList());

        }
        return new ArrayList<>();
    }
}
