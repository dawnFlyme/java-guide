package com.aviator.expression;

import com.aviator.V003002.score_mapping.IcdConvertUtilsV2;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class CancerConvertFunction extends AbstractFunction {

    private final Logger logger = LoggerFactory.getLogger(CancerConvertFunction.class);

    public CancerConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String icdCode = FunctionUtils.getStringValue(arg2, env);

        System.out.printf("cancerConvert call ruleCode is %s , icdScore is %s%n", ruleCode, icdCode);

        if (StringUtils.isBlank(icdCode)) {
            return new AviatorString("-1");
        }


        String finalScore = "-1";

        //7位icd进行第一次匹配
        if (icdCode.length() >= 7) {
            String keyCode = icdCode.substring(0, 7);
            System.out.printf("cancerConvert call keyCode is %s ", keyCode);

            String mappingScore = IcdConvertUtilsV2.getMappingScore(ruleCode, keyCode);
            finalScore =  mappingScore.equals(keyCode)  ? "-1" : mappingScore;
        }
        //5位icd再次匹配
        if ("-1".equals(finalScore) && icdCode.length() >= 6) {
            String keyCode = icdCode.substring(0, 6);
            String mappingScore = IcdConvertUtilsV2.getMappingScore(ruleCode, keyCode);
            finalScore =  mappingScore.equals(keyCode)  ? "-1" : mappingScore;
        }

        System.out.printf("cancerConvert after mapping , icdScore is %s,mappingScore is %s%n", icdCode, finalScore);

        return new AviatorString(finalScore);
    }


    public String getName() {
        return "cancerConvert";
    }
}
