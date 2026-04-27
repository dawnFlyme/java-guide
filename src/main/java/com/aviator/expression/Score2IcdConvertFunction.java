package com.aviator.expression;

import com.aviator.V003002.icdconvert.DsIcdCodeAndScoreConvert;
import com.aviator.V003002.score_mapping.IcdConvertUtilsV2;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class Score2IcdConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(Score2IcdConvertFunction.class);

    public Score2IcdConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {

         String icdScore = FunctionUtils.getStringValue(arg1, env);


        if (StringUtils.isBlank(icdScore)) {
            return new AviatorString("");
        }


        String icdCode = DsIcdCodeAndScoreConvert.getIcdCodeByScore(icdScore);

        System.out.printf("scoreConvert after mapping , icdScore is %s,icdCode is %s%n", icdScore, icdCode);

        return new AviatorString(icdCode);
    }


    public String getName() {
        return "scoreConvert";
    }
}
