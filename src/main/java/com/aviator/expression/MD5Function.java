package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;

import java.security.MessageDigest;
import java.util.Map;

public class MD5Function extends AbstractFunction {
    public MD5Function() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("md5 function call !");

        Object obj = FunctionUtils.getJavaObject(arg1, env);

        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(obj.toString().getBytes());

            byte[] b = messageDigest.digest();

            return new AviatorString(org.apache.commons.codec.digest.DigestUtils.md5Hex(b));
        } catch (Exception e) {
            return new AviatorString("null");
        }
    }

    public String getName() {
        return "md5";
    }
}
