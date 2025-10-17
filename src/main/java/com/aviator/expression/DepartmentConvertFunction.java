package com.aviator.expression;

import com.aviator.V003002.mapping.DepartmentConvertUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class DepartmentConvertFunction extends AbstractFunction {

    private final Logger logger = LoggerFactory.getLogger(DepartmentConvertFunction.class);

    public DepartmentConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String department = FunctionUtils.getStringValue(arg2, env);

        logger.info("deptConvert call ruleCode :{} department:{}",ruleCode, department);

        String score = DepartmentConvertUtils.convertToScore(ruleCode, department);


        System.out.printf("deptConvert call ruleCode :%s deptConvertName:%s, score = %s%n",ruleCode, department,score);

        return new AviatorString(score);
    }

    public String getName() {
        return "deptConvert";
    }
}
