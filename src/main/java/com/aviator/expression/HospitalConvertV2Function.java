package com.aviator.expression;

import com.aviator.V003002.mapping.HospitalConvertV2Utils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class HospitalConvertV2Function extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(HospitalConvertV2Function.class);

    public HospitalConvertV2Function() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String hospitalName = FunctionUtils.getStringValue(arg2, env);


        logger.info("hospitalConvertV2 call ruleCode:{}, hospitalName is {}",ruleCode , hospitalName);

        String s = HospitalConvertV2Utils.convertToScore(ruleCode, hospitalName);

        System.out.printf("hospitalConvertV2 call ruleCode:%s, hospitalName:%s, score = %s%n",ruleCode, hospitalName,s);

        return new AviatorString(s);
    }

    public String getName() {
        return "hospitalConvertV2";
    }
}
