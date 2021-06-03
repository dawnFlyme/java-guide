package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;

import java.util.Map;

public class SubstringFunction extends AbstractFunction {
    public SubstringFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2, AviatorObject arg3) {
        System.out.println("substr function call !");

        String str = FunctionUtils.getStringValue(arg1, env).toString();
        Integer startPos = FunctionUtils.getNumberValue(arg2, env).intValue();
        Integer endPos = FunctionUtils.getNumberValue(arg3, env).intValue();

        return new AviatorString(str.substring(startPos, endPos));
    }

    public String getName() {
        return "substr";
    }
}