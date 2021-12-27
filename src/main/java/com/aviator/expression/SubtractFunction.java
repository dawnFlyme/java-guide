package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorDouble;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.math.BigDecimal;
import java.util.Map;

public class SubtractFunction extends AbstractFunction {
    public SubtractFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
//        System.out.println("subtract function call !");
        Number number1 = FunctionUtils.getNumberValue(arg1, env);
        Number number2 = FunctionUtils.getNumberValue(arg2, env);
        BigDecimal val1=BigDecimal.valueOf(number1.doubleValue());
        BigDecimal val2=BigDecimal.valueOf( number2.doubleValue());
        return new AviatorDouble(val1.subtract(val2).setScale(4, BigDecimal.ROUND_DOWN).doubleValue());
    }

    @Override
    public String getName() {
        return "subtract";
    }



}
