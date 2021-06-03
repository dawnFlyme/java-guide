package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorNumber;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;

public class StrlengthFunction extends AbstractFunction {
    public StrlengthFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("strlen function call !");
        String left = FunctionUtils.getStringValue(arg1, env).toString();
        return AviatorNumber.valueOf(left.length());
    }

    public String getName() {
        return "strlen";
    }
}