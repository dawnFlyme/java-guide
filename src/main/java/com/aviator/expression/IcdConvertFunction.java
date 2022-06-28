package com.aviator.expression;

import com.aviator.V003002.icdconvert.IcdConvertUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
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


        logger.info("icdConvert call ruleCode is {} , icdScore is {}", ruleCode, icdScore);

        return new AviatorString(IcdConvertUtils.getMappingScore(ruleCode, icdScore));
    }


    public String getName() {
        return "icdConvert";
    }
}
