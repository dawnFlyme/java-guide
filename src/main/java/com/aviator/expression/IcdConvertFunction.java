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

public class IcdConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(IcdConvertFunction.class);

    public IcdConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String icdScore = FunctionUtils.getStringValue(arg2, env);

        System.out.printf("icdConvert call ruleCode is %s , icdScore is %s%n", ruleCode, icdScore);

        if (StringUtils.isBlank(icdScore)) {
            return new AviatorString("-1");
        }

        int point = icdScore.indexOf(".");
        icdScore = point >= 0 ? icdScore.replaceAll("0+$", "") : icdScore;


        String mappingScore = IcdConvertUtilsV2.getMappingScore(ruleCode, icdScore);

        System.out.printf("icdConvert after mapping , icdScore is %s,mappingScore is %s%n", icdScore, mappingScore);

        return new AviatorString(mappingScore);
    }


    public String getName() {
        return "icdConvert";
    }
}
