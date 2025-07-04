package com.aviator.expression;

import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.GroupDataMapping;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class MappingConvertFunction extends AbstractFunction {

    private final Logger logger = LoggerFactory.getLogger(MappingConvertFunction.class);

    public MappingConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String mapFlag = FunctionUtils.getStringValue(arg1, env);
        String key = FunctionUtils.getStringValue(arg2, env);

        logger.info("mappingConvert call code: {},key:{}", mapFlag, key);

        if (StrUtil.isBlank(mapFlag) || StrUtil.isBlank(key)) {
            return new AviatorString("");
        }

        String mappingVal = "";
        switch (mapFlag) {
            case "group_industry":
                mappingVal = GroupDataMapping.getHighRiskIndustryMap().getOrDefault(key, "0");
                break;
            case "group_area":
                mappingVal = GroupDataMapping.getHighRiskAreaMap().getOrDefault(key, "0");
                break;
            default:

        }
        logger.info("mappingConvert call code: {},key:{} ,mappingVal:{}", mapFlag, key, mappingVal);


        return new AviatorString(mappingVal);
    }

    public String getName() {
        return "mapConvert";
    }
}
