package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;

public class StartWithFunction extends AbstractFunction {
    public StartWithFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        System.out.println("startWith function call !");
        String left = FunctionUtils.getStringValue(arg1, env).toString();
        String right = FunctionUtils.getStringValue(arg2, env).toString();
        return AviatorBoolean.valueOf(left.startsWith(right));
    }

    public String getName() {
        return "startWith";
    }
}