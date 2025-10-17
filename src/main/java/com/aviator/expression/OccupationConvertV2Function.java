package com.aviator.expression;

import com.aviator.V003002.mapping.OccupationNameMapping;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class OccupationConvertV2Function extends AbstractFunction {

    private final Logger logger = LoggerFactory.getLogger(OccupationConvertV2Function.class);

    public OccupationConvertV2Function() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String dsName = FunctionUtils.getStringValue(arg1, env);
        String code = FunctionUtils.getStringValue(arg2, env);

        logger.info("occupationConvertV2 call dsType is {},code is {}", dsName, code);

        if (StringUtils.isBlank(dsName) || StringUtils.isBlank(code)) {
            return new AviatorString("");
        }

        String mappingVal = "";

        switch (dsName) {
            case "OccupationalRiskGradation":
                mappingVal = OccupationNameMapping.getVal(code);
                break;
        }

        logger.info("occupationConvert after mapping ,mappingVal is {}", mappingVal);

        return new AviatorString(mappingVal);
    }

    public String getName() {
        return "occupationConvertV2";
    }
}
