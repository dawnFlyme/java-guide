package com.date;

import com.util.JacksonUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MSTest {
    public static void main(String[] args) {
        String str = "肾脏B超规则树→有肾脏B超→异常B超→肾囊肿规则树→无囊肿→{\"life\": 0, \"ci\": 0, \"ad\": 0, \"medexhosp\": Infinity, \"medex_nonhosp\": Infinity, \"missdoc\": 0, \"nonstd\": 0}→肾结石规则树→肾结石→无肾积水→其他→单侧结石→{\"life\": 25, \"ci\": 25, \"ad\": 0, \"medexhosp\": Infinity, \"medex_nonhosp\": Infinity, \"missdoc\": 0, \"nonstd\": 0}→其他异常规则树→无其他异常→{\"life\": 0, \"ci\": 0, \"ad\": 0, \"medexhosp\": 0, \"medex_nonhosp\": 0, \"missdoc\": 0, \"nonstd\": 0}→肾脏内科规则树→没有肾脏内科报告→{\"life\": 0, \"ci\": 0, \"ad\": 0, \"medexhosp\": 0, \"medex_nonhosp\": 0, \"missdoc\": 0, \"nonstd\": 0}→肾功能规则树→没有肾功能报告→{\"life\": 0, \"ci\": 0, \"ad\": 0, \"medexhosp\": 0, \"medex_nonhosp\": 0, \"missdoc\": 0, \"nonstd\": 0}";


        if (str.contains("}→") && str.contains("→{")) {
            final String[] split = str.split("}→", -1);
            final List<String> collect = Arrays.stream(split).map(x -> x + "}").collect(Collectors.toList());
            final List<String> reason = collect.stream().map(x -> {
                final String[] split1 = x.split("→\\{", -1);
                final String re = split1[0];
                final String loading = "{" + split1[1].replaceAll("Infinity", "99999");
                final Map<String, Integer> map = JacksonUtil.parseObject(loading, Map.class);
                map.remove("medexhosp");
                map.remove("medex_nonhosp");
                if (!map.values().stream().allMatch(y -> y.equals(0))) {
                    return re;
                }
                return null;
            }).filter(Objects::nonNull).collect(Collectors.toList());
            System.out.println(reason);
        }
    }
}
