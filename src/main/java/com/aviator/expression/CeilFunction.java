package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorDouble;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;

public class CeilFunction extends AbstractFunction {
    public CeilFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("ceil function call !");
        Number left = FunctionUtils.getNumberValue(arg1, env);
        double val = left.doubleValue();
        return new AviatorDouble(Math.ceil(val));
    }

    public String getName() {
        return "ceil";
    }
}
