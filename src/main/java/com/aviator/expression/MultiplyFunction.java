package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorDouble;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.math.BigDecimal;
import java.util.Map;

public class MultiplyFunction extends AbstractFunction {
    public MultiplyFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        Number number1 = FunctionUtils.getNumberValue(arg1, env);
        Number number2 = FunctionUtils.getNumberValue(arg2, env);
        BigDecimal val1 = BigDecimal.valueOf(number1.doubleValue());
        BigDecimal val2 = BigDecimal.valueOf(number2.doubleValue());

        //此时val1 应取整数部分进行计算 然后再加小数部分
        BigDecimal[] parts = val1.divideAndRemainder( BigDecimal.ONE );
        BigDecimal integerPart = parts[0] ;
        BigDecimal fractionPart = parts[1];

        //乘部分向上取证
        BigDecimal bigDecimal = integerPart.multiply(val2).setScale(0, BigDecimal.ROUND_UP);

        return new AviatorDouble(bigDecimal.add(fractionPart).doubleValue());
    }

    @Override
    public String getName() {
        return "multiply";
    }


}
