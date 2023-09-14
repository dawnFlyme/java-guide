package com.aviator.expression;

import com.aviator.V003002.icdconvert.ClaimUtils;
import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorObject;
import com.googlecode.aviator.runtime.type.AviatorString;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class CostAmountConvertFunction extends AbstractFunction {

    private Logger logger = LoggerFactory.getLogger(CostAmountConvertFunction.class);

    public CostAmountConvertFunction() {

    }

    private static String convertToRange(String hospitalCost) {
        if (StringUtils.isNotBlank(hospitalCost)) {
            final Map<String, String> costMappingMap = ClaimUtils.getCostMappingMap();
            return Arrays.stream(hospitalCost.split("/", -1)).map(cost -> {
                if (StringUtils.isNotBlank(cost)) {
                    final double costD = Double.parseDouble(cost);
                    if (costD == 0.0) {
                        return "0";
                    }

                    if (costD > 1500000) {
                        return "99";
                    }

                    final Optional<String> rangeOptional = costMappingMap.values().stream().filter(x -> x.contains("-")).filter(x -> {
                        final String[] split = x.split("-");
                        String minStr = split[0];
                        String maxStr = split[1];
                        final double minD = Double.parseDouble(minStr);
                        final double maxD = Double.parseDouble(maxStr);
                        return costD > minD && costD <= maxD;
                    }).findFirst();
                    if (rangeOptional.isPresent()) {
                        return costMappingMap.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey)).get(rangeOptional.get());
                    }
                }
                return "-1";
            }).collect(Collectors.joining("/"));
        }
        return null;
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1) {

        String hospitalCost = FunctionUtils.getStringValue(arg1, env);

        final String rangeScore = convertToRange(hospitalCost);

        System.out.printf("costConvert call hospitalCost is %s,range is %s%n", hospitalCost, rangeScore);

        return new AviatorString(rangeScore);
    }

    public String getName() {
        return "costConvert";
    }
}
