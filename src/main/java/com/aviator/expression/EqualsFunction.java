package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorType;

import java.util.Map;

public class EqualsFunction extends AbstractFunction {
    public EqualsFunction() {

    }

    @Override
    public AviatorBoolean call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        System.out.println("equal function call !");

        if (!arg1.getAviatorType().equals(arg2.getAviatorType())) {
            return AviatorBoolean.valueOf(arg1.getValue(env).toString().equals(arg2.getValue(env).toString()));
        }

        if (arg1.getAviatorType().equals(AviatorType.Long) ||
                arg1.getAviatorType().equals(AviatorType.BigInt)) {
            long a1 = FunctionUtils.getNumberValue(arg1, env).longValue();
            long a2 = FunctionUtils.getNumberValue(arg2, env).longValue();
            return AviatorBoolean.valueOf(a1 == a2);
        }

        if (arg1.getAviatorType().equals(AviatorType.Decimal) ||
                arg1.getAviatorType().equals(AviatorType.Double)) {
            String a1 = FunctionUtils.getNumberValue(arg1, env).toString();
            String a2 = FunctionUtils.getNumberValue(arg2, env).toString();
            return AviatorBoolean.valueOf(a1.equalsIgnoreCase(a2));
        }

        String a1 = FunctionUtils.getStringValue(arg1, env);
        String a2 = FunctionUtils.getStringValue(arg2, env);
        return AviatorBoolean.valueOf(a1.equalsIgnoreCase(a2));
    }

    public String getName() {
        return "equals";
    }
}
