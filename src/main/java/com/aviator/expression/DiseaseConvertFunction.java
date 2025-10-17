package com.aviator.expression;

import com.aviator.V003002.mapping.DiseaseConvertUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class DiseaseConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(DiseaseConvertFunction.class);

    public DiseaseConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String ruleCode = FunctionUtils.getStringValue(arg1, env);
        String diseaseName = FunctionUtils.getStringValue(arg2, env);


        String score = DiseaseConvertUtils.convertToScore(ruleCode, diseaseName);

        System.out.println(String.format("diseaseConvert call ruleCode :%s diseaseName:%s, score = %s",ruleCode, diseaseName,score));

        return new AviatorString(score);
    }


    public String getName() {
        return "diseaseConvert";
    }
}
