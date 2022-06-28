package com.aviator.V003002.icdconvert;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class HospitalConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(HospitalConvertFunction.class);

    public HospitalConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {

        String hospitalScore = FunctionUtils.getStringValue(arg1, env);


        logger.info("hospitalConvert call ruleCode hospitalScore is {}", hospitalScore);

        return new AviatorString(hospitalScore);
    }


    public String getName() {
        return "hospitalConvert";
    }
}
