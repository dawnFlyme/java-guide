package com.aviator.expression;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorLong;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class UnixTimestampFunction extends AbstractFunction {
    public UnixTimestampFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {
        System.out.println("unix_timestamp function call !");

        Object obj = FunctionUtils.getJavaObject(arg1, env);

        SimpleDateFormat dateFormat = null;
        // include hour, minute, second
        if (obj.toString().split(" ").length > 1) {
            dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        } else {
            dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        }

        try {
            Date date = dateFormat.parse(obj.toString());
            long timestamp = date.getTime();
            return AviatorLong.valueOf(timestamp);
        } catch (ParseException e) {
            e.printStackTrace();
            return AviatorLong.valueOf(0);
        }
    }

    public String getName() {
        return "unix_timestamp";
    }
}
