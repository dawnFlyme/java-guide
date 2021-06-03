package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;

import java.util.Map;

public class StripPrefix extends AbstractFunction {
    public StripPrefix() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        System.out.println("stripPrefix function call !");
        String left = FunctionUtils.getStringValue(arg1, env).toString();
        String right = FunctionUtils.getStringValue(arg2, env).toString();
        if (left.startsWith(right)) {
            return new AviatorString(left.substring(right.length()));
        } else {
            return new AviatorString(left);
        }
    }

    public String getName() {
        return "stripPrefix";
    }
}