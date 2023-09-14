package com.demo;

import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DoubleTest {


    public static void main(String[] args) {

        double d2 = 63.8898;
//        double d2 = 63.0;


        List<String> EXCLUDE_ICD = new ArrayList<String>();

        EXCLUDE_ICD.add("2.3");

        String    icdStr = "52.0100|52.0100/32.0890/46.0110|46.0090/52.0100/32.0890/46.0110/35.0260/35.0200|46.0090/52.0100/32.0890/46.0110/35.0260/35.0200|46.0090/52.0100/32.0890/46.0110/35.0260/35.0200";

        final String[] split = icdStr.split("\\|", -1);
        Set<String> icdSet = new HashSet<>();
        for (final String yearIcd : split) {
            if (StringUtils.isNotBlank(yearIcd)) {
                final String[] icd = yearIcd.split("/", -1);
                icdSet.addAll(Arrays.asList(icd));
            }
        }
        //处理icd分数有0结尾的情况
        icdSet =  icdSet.stream().map(icdScore -> icdScore.replaceAll("0+$", "")).filter(StringUtils::isNotBlank).collect(Collectors.toSet());


        System.out.println(icdSet);


        System.out.println(icdSet.stream().anyMatch(EXCLUDE_ICD::contains));

        Test(41.0);
    }


    public static void Test(Double lifeScore) {
        if (lifeScore > 40.0 && lifeScore < 50.0){
            final BigDecimal decimalScore = BigDecimal.valueOf(lifeScore);
            final BigDecimal[] bigDecimals = decimalScore.divideAndRemainder(BigDecimal.ONE);
            final BigDecimal decimal = bigDecimals[0].multiply(BigDecimal.valueOf(1.25)).setScale(0, RoundingMode.UP);
            lifeScore =  bigDecimals[1].add(decimal).doubleValue();
        }
        System.out.println(lifeScore);
    }

}
