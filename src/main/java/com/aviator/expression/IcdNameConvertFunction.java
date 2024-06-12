package com.aviator.expression;

import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.icdconvert.ClaimUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorRuntimeJavaType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class IcdNameConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(IcdNameConvertFunction.class);

    public IcdNameConvertFunction() {

    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2) {

        String hospitalIcdScore = FunctionUtils.getStringValue(arg1, env);
        String outpatientIcdScore = FunctionUtils.getStringValue(arg2, env);

        logger.info("icdNameConvert call hospitalIcdScore is {} , outpatientIcdScore is {}", hospitalIcdScore, outpatientIcdScore);

        Set<String> nameList = new HashSet<>();

        nameList.addAll(getIcdName(hospitalIcdScore));
        nameList.addAll(getIcdName(outpatientIcdScore));

        System.out.println("icdNameConvert after mapping,nameList is"+ nameList);

        return AviatorRuntimeJavaType.valueOf(nameList);
    }

    private static List<String> getIcdName(String icdScore) {
        if (StrUtil.isNotBlank(icdScore)) {
            //取数据
            final String[] split = icdScore.split("\\|");
            return Arrays.stream(split).limit(5).filter(StrUtil::isNotBlank).map(x -> Arrays.stream(x.split("/")).filter(StrUtil::isNotBlank).distinct().collect(Collectors.toList())).flatMap(List::stream).map(score -> {
                int point = score.indexOf(".");
                String dealScore = point >= 0 ? score.replaceAll("0+$", "") : score;
                return ClaimUtils.getIcdMappingScore(dealScore);
            }).filter(StrUtil::isNotBlank).distinct().collect(Collectors.toList());

        }
        return new ArrayList<>();
    }


    public String getName() {
        return "icdNameConvert";
    }
}
