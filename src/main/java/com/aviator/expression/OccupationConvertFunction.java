package com.aviator.expression;

import com.aviator.V003002.score_mapping.OccupationMapping;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBigInt;
import com.googlecode.aviator.runtime.type.AviatorObject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class OccupationConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(OccupationConvertFunction.class);

    public OccupationConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {

        String insA11 = FunctionUtils.getStringValue(arg1, env);

        logger.info("occupationConvert call cpusereva_insA11 is {}", insA11);

        if (StringUtils.isBlank(insA11)) {
            return new AviatorBigInt(0);
        }

        Integer mappingVal = OccupationMapping.getVal(insA11);

        System.out.printf("occupationConvert after mapping , insA11 is %s,mappingVal is %s%n", insA11, mappingVal);

        return new AviatorBigInt(mappingVal);
    }

    public String getName() {
        return "occupationConvert";
    }
}
