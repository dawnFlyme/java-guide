package com.aviator.V003002.icdconvert;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class ClaimConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(ClaimConvertFunction.class);

    public ClaimConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String score = FunctionUtils.getStringValue(arg2, env);


        if (StringUtils.isBlank(score)) {
            return new AviatorString(null);
        }


        logger.info("claimConvert call ruleCode is {} , score is {}", ruleCode, score);

        //cost score 存在小数点的情况
        if (ClaimConvertEnum.COST.getCode().equals(ruleCode)) {
            score = Double.valueOf(score).intValue() + "";
        } else if (ClaimConvertEnum.ICD.getCode().equals(ruleCode)) {
            score = score.replaceAll("0+$", "");
        }


        return new AviatorString(ClaimUtils.getMappingValue(ruleCode, score));
    }


    public String getName() {
        return "claimConvert";
    }
}
