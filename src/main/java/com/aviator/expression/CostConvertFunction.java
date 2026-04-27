package com.aviator.expression;

import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.icdconvert.HuaTaiCostConvert;
import com.aviator.V003002.mapping.CostConvertUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorDouble;
import com.googlecode.aviator.runtime.type.AviatorObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class CostConvertFunction extends AbstractFunction {

    private static final String VERSION1 = "v1";

    private final Logger logger = LoggerFactory.getLogger(CostConvertFunction.class);

    public CostConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2, AviatorObject arg3) {

        String mapFlag = FunctionUtils.getStringValue(arg1, env);
        String version = FunctionUtils.getStringValue(arg2, env);
        Number key = FunctionUtils.getNumberValue(arg3, env);

        logger.info("CostConvertFunction call code: {},version: {},key:{} ", mapFlag, version, key);

        if (StrUtil.isBlank(mapFlag) || StrUtil.isBlank(version) || key == null) {
            return new AviatorDouble(-1.0);
        }

        Double mappingVal = -1.0;
        switch (mapFlag) {
            case "huatai":
                mappingVal = VERSION1.equals(version) ? HuaTaiCostConvert.convertToScoreV1(key.doubleValue()) : HuaTaiCostConvert.convertToScoreV2(key.doubleValue());
                break;
            default:
                mappingVal = CostConvertUtils.convertToScore(mapFlag, version, key.doubleValue());
                break;
        }
        System.out.println(String.format("CostConvertFunction call code: %s,version: %s,key:%s ,mappingVal:%s", mapFlag, version, key, mappingVal));

        return new AviatorDouble(mappingVal) {
        };
    }

    public String getName() {
        return "feeConvert";
    }
}
