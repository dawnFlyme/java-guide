package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;

public class ConcatFunction extends AbstractFunction {
    public ConcatFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {
        System.out.println("concat function call !");
        String left = FunctionUtils.getStringValue(arg1, env).toString();
        String right = FunctionUtils.getStringValue(arg2, env).toString();
        return new AviatorString(left + right);
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2, AviatorObject arg3) {
        String s1 = FunctionUtils.getStringValue(arg1, env).toString();
        String s2 = FunctionUtils.getStringValue(arg2, env).toString();
        String s3 = FunctionUtils.getStringValue(arg3, env).toString();
        return new AviatorString(StringUtils.join(s1,s2,s3));
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2,
                              AviatorObject arg3, AviatorObject arg4) {
        String s1 = FunctionUtils.getStringValue(arg1, env).toString();
        String s2 = FunctionUtils.getStringValue(arg2, env).toString();
        String s3 = FunctionUtils.getStringValue(arg3, env).toString();
        String s4 = FunctionUtils.getStringValue(arg4, env).toString();
        return new AviatorString(StringUtils.join(s1,s2,s3,s4));
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2,
                              AviatorObject arg3, AviatorObject arg4,
                              AviatorObject arg5) {
        String s1 = FunctionUtils.getStringValue(arg1, env).toString();
        String s2 = FunctionUtils.getStringValue(arg2, env).toString();
        String s3 = FunctionUtils.getStringValue(arg3, env).toString();
        String s4 = FunctionUtils.getStringValue(arg4, env).toString();
        String s5 = FunctionUtils.getStringValue(arg5, env).toString();
        return new AviatorString(StringUtils.join(s1,s2,s3,s4,s5));
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2,
                              AviatorObject arg3, AviatorObject arg4,
                              AviatorObject arg5, AviatorObject arg6) {
        String s1 = FunctionUtils.getStringValue(arg1, env).toString();
        String s2 = FunctionUtils.getStringValue(arg2, env).toString();
        String s3 = FunctionUtils.getStringValue(arg3, env).toString();
        String s4 = FunctionUtils.getStringValue(arg4, env).toString();
        String s5 = FunctionUtils.getStringValue(arg5, env).toString();
        String s6 = FunctionUtils.getStringValue(arg6, env).toString();
        return new AviatorString(StringUtils.join(s1,s2,s3,s4,s5,s6));
    }

    public String getName() {
        return "concat";
    }
}