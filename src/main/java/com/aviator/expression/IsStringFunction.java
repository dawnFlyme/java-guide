package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;

public class IsStringFunction extends AbstractFunction {
    public IsStringFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("isString function call !");

        Object obj = FunctionUtils.getJavaObject(arg1, env);

        return AviatorBoolean.valueOf(String.class.isInstance(obj));
    }

    public String getName() {
        return "isString";
    }
}
