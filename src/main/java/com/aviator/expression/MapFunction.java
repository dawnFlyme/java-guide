//package com.aviator.expression;
//
//import cn.hutool.json.JSONObject;
//import com.googlecode.aviator.runtime.function.AbstractFunction;
//import com.googlecode.aviator.runtime.function.FunctionUtils;
//import com.googlecode.aviator.runtime.type.AviatorDouble;
//import com.googlecode.aviator.runtime.type.AviatorNumber;
//import com.googlecode.aviator.runtime.type.AviatorObject;
//import com.googlecode.aviator.runtime.type.AviatorString;
//import com.googlecode.aviator.runtime.type.AviatorStringBuilder;
//import org.apache.commons.lang.StringUtils;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class MapFunction extends AbstractFunction {
//    public MapFunction() {
//
//    }
//
//    @Override
//    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2,AviatorObject arg3) {
//        System.out.println("map function call !");
//        Number number1 = FunctionUtils.getNumberValue(arg1, env);
//        Number number2 = FunctionUtils.getNumberValue(arg2, env);
//        Number number3 = FunctionUtils.getNumberValue(arg3, env);
//        double val1 = number1.doubleValue();
//        double val2 = number2.doubleValue();
//        double val3= number3.doubleValue();
//
//        System.out.println(val1);
//        System.out.println(val2);
//        System.out.println(val3);
//
//        JSONObject  result = new JSONObject();
//
//        result.set("serIllness",val1);
//        result.set("lifeInsurance",val1);
//        result.set("accInsurance",val1);
//
//
//        return new AviatorString(result.toString());
//    }
//
//    public String getName() {
//        return "map";
//    }
//}
