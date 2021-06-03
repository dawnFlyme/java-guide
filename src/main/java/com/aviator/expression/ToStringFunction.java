package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;

import java.util.Map;

public class ToStringFunction extends AbstractFunction {
    public ToStringFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("toString function call !");

        Object obj = FunctionUtils.getJavaObject(arg1, env);

        return new AviatorString(obj.toString());
    }

    public String getName() {
        return "toString";
    }
}
