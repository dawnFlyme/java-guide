package com.newlife;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.util.JacksonUtil;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WoeMappingConvert {






    public static void main(String[] args) {

        String path = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/newlife/CI_WOE.xlsx";

        List<WoeMapping> woeMappings = ExcelUtil.getReader(path).readAll(WoeMapping.class);

        mapBuild(woeMappings);
    }


    public static void declareBuild(List<WoeMapping> woeMappings) {
        List<String> typeList = new ArrayList<>();

        //按变量名分组 linkedhashmap
        Map<String, List<WoeMapping>> variableMap = woeMappings.stream()
                .collect(Collectors.groupingBy(WoeMapping::getVariable, LinkedHashMap::new, Collectors.toList()));

        variableMap.forEach((key, value) -> {

            String variable = key;
            String camelCase = StrUtil.toCamelCase(variable);

            //判断是否为 range
            if (value.stream().anyMatch(w -> w.getBin().contains("inf"))){
                /**
                 * 被保人BMI
                 * [-inf,0.0)	-1.222965448
                 * [0.0,20.0)	-0.15608285
                 * [20.0,25.0)	0.552563721
                 * [25.0,inf)	0.719538661
                 */
                String type = camelCase+"RangeMap";
                typeList.add(type);
                String declare = "public final static RangeMap<Double, Double> "+type+";";

                String rangeMap = type+" = ImmutableRangeMap.<Double, Double>builder()";
                String variableName = value.get(0).getVariableName();


                StringBuilder noteBuilder = new StringBuilder();
                noteBuilder.append("/**\n").append(" * ").append(camelCase).append("   ").append(variableName).append("\n").append("*/\n").append(declare);
                System.out.println(noteBuilder);
                System.out.println();
//
            }else {
                /**
                 * 被保人职业等级	n
                 * 被保人职业等级	3%,%4%,%5%,%6%,%1
                 * 被保人职业等级	2%,%z
                 */
                //单个变量值
                String type = camelCase+"Map";

                typeList.add(type);

                String declare = "public final static Map<List<String>, Double> "+type+";";
                String rangeMap = type+" = ImmutableMap.<List<String>, Double>builder()";
                String variableName = value.get(0).getVariableName();

                StringBuilder noteBuilder = new StringBuilder();
                noteBuilder.append("/**\n").append(" * ").append(camelCase).append("   ").append(variableName).append("\n").append("*/\n").append(declare);
                System.out.println(noteBuilder);
                System.out.println();

            }

        });


    }
    public static void mapBuild(List<WoeMapping> woeMappings) {
        List<String> typeList = new ArrayList<>();

        //按变量名分组 linkedhashmap
        Map<String, List<WoeMapping>> variableMap = woeMappings.stream()
                .collect(Collectors.groupingBy(WoeMapping::getVariable, LinkedHashMap::new, Collectors.toList()));

        variableMap.forEach((key, value) -> {

            String variable = key;
            String camelCase = StrUtil.toCamelCase(variable);

            //判断是否为 range
            if (value.stream().anyMatch(w -> w.getBin().contains("inf"))){
                /**
                 * 被保人BMI
                 * [-inf,0.0)	-1.222965448
                 * [0.0,20.0)	-0.15608285
                 * [20.0,25.0)	0.552563721
                 * [25.0,inf)	0.719538661
                 */
                String type = camelCase+"RangeMap";
                typeList.add(type);
                String declare = "public final static RangeMap<Double, Double> "+type+";";

                String rangeMap = type+" = ImmutableRangeMap.<Double, Double>builder()";
                String variableName = value.get(0).getVariableName();

                StringBuilder stringBuilder = new StringBuilder(rangeMap);
                StringBuilder noteBuilder = new StringBuilder("/**\n");
                for (WoeMapping woeMapping : value) {
                    String[] split = woeMapping.getBin().split(",");
                    split[0] = split[0].replace("[", "");
                    split[1] = split[1].replace(")", "");
                    if (woeMapping.getBin().startsWith("[-inf")) {
                        stringBuilder.append(".put(Range.lessThan(").append(split[1]).append("),").append(woeMapping.getWoe().toPlainString()).append(")");
                    }else if (woeMapping.getBin().endsWith("inf)")) {
                        stringBuilder.append(".put(Range.atLeast(").append(split[0]).append("),").append(woeMapping.getWoe().toPlainString()).append(")");
                    }else {
                        //.put(closedOpen(10000.0, 60000.0), 0.714597878)
                        stringBuilder.append(".put(Range.closedOpen(").append(split[0]).append(",").append(split[1]).append("),").append(woeMapping.getWoe().toPlainString()).append(")");
                    }
                    noteBuilder.append(" * ").append(camelCase).append("   ").append(variableName).append("  ").append(woeMapping.getBin()).append("  ").append(woeMapping.getWoe().toPlainString()).append("\n");
                }
                stringBuilder.append(".build();");
                noteBuilder.append("*/\n");

//                StringBuilder noteBuilder = new StringBuilder();
//                noteBuilder.append("/**\n").append(" * ").append(camelCase).append("   ").append(variableName).append("\n").append("*/\n").append(declare);
//                System.out.println(noteBuilder);
                System.out.println();
//
                System.out.println(noteBuilder.append(stringBuilder));
            }else {
                /**
                 * 被保人职业等级	n
                 * 被保人职业等级	3%,%4%,%5%,%6%,%1
                 * 被保人职业等级	2%,%z
                 */
                //单个变量值
                String type = camelCase+"Map";

                typeList.add(type);

                String declare = "public final static Map<List<String>, Double> "+type+";";
                String rangeMap = type+" = ImmutableMap.<List<String>, Double>builder()";
                StringBuilder stringBuilder = new StringBuilder(rangeMap);
                StringBuilder noteBuilder = new StringBuilder("/**\n");
                String variableName = value.get(0).getVariableName();
                for (WoeMapping woeMapping : value) {
                    List<String> split = Arrays.stream(woeMapping.getBin().replaceAll("%","").split(",")).collect(Collectors.toList());

                    //.put(ImmutableList.of("C1", "C2", "C3", "C4", "C1E"), 0.264477921)
                    stringBuilder.append(".put(ImmutableList.of(").append(split.stream().map(s -> "\""+s+"\"").collect(Collectors.joining(","))).append("),").append(woeMapping.getWoe().toPlainString()).append(")");

                    noteBuilder.append(" * ").append(camelCase).append("   ").append(variableName).append("  ").append(woeMapping.getBin()).append("  ").append(woeMapping.getWoe().toPlainString()).append("\n");

                }
                stringBuilder.append(".build();");
                noteBuilder.append("*/\n");


//                StringBuilder noteBuilder = new StringBuilder();
//                noteBuilder.append("/**\n").append(" * ").append(camelCase).append("   ").append(variableName).append("\n").append("*/\n").append(declare);
//                System.out.println(noteBuilder);
                System.out.println();
                System.out.println(noteBuilder.append(stringBuilder));

            }

        });


    }

    @Data
    public class WoeMapping{
        private String variable;
        private String variableName;
        private String bin;
        private BigDecimal woe;
    }

    public final static RangeMap<Double, Double> policyMutualFlagRangeMap;
    public final static RangeMap<Double, Double> productBasicAssuredRangeMap;

    static {
        policyMutualFlagRangeMap = ImmutableRangeMap .<Double, Double>builder().put(Range.lessThan(1.0),-0.00357262438426891).put(Range.atLeast(1.0),0.148310684307312).build();
        productBasicAssuredRangeMap = ImmutableRangeMap.<Double, Double>builder()
                .put(Range.lessThan(5000.0), 0.517124179554397)
                .put(Range.closedOpen(5000.0, 10000.0), -0.947403329896722)
                .put(Range.closedOpen(10000.0, 20000.0), 0.467121308890606)
                .put(Range.closedOpen(20000.0, 200000.0), 1.17523386849695)
                .put(Range.closedOpen(200000.0, 3000000.0), -0.248755280501002)
                .put(Range.atLeast(3000000.0), -0.527632569986188).build();

    }
}
