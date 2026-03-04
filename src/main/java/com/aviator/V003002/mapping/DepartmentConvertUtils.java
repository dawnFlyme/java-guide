package com.aviator.V003002.mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.score_mapping.DepartmentRuleCode;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DepartmentConvertUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentConvertUtils.class);
    static Table<String, String, String> DEPARTMENT_MAP = HashBasedTable.create();

    static String defaultScore = "0.0";

    static {

        for (DepartmentRuleCode value : DepartmentRuleCode.values()) {
            String ruleCode = value.getCode();
            String  fileName = "department_" + ruleCode + "_convert.csv";
            String strMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/department/"+fileName, StandardCharsets.UTF_8);

            String[] tmp = strMapping.split("\n", -1);
            for (String s : tmp) {
                List<String> icdList = Arrays.stream(s.split("\t")).map(DepartmentConvertUtils::cleanStr).collect(Collectors.toList());
                DEPARTMENT_MAP.put(ruleCode, icdList.get(0), icdList.get(1));
            }
        }
        LOGGER.info("[DepartmentConvertUtils] rowKeySet is {}, map size is {}", DEPARTMENT_MAP.rowKeySet(), DEPARTMENT_MAP.size());
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    public static String convertToScore(String ruleSourceCode, String deptName) {
        if (StrUtil.isBlank(ruleSourceCode) || StrUtil.isBlank(deptName)){
            return defaultScore;
        }
        Map<String, String> row = DEPARTMENT_MAP.row(ruleSourceCode);
        Set<String> deptKey = row.keySet();

        //按科室名称模糊匹配
        String value = deptKey.stream().filter(deptName::contains).findFirst().map(row::get).orElse(null);
        if (value != null){
            return value;
        }

        //未匹配到将 将row中的key拆开为单个字符串 再进行contains匹配
//        for (String dKey : deptKey) {
//            List<String> singleCharList = dKey.chars().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.toList());
//            if (singleCharList.stream().allMatch(deptName::contains)) {
//                return row.get(dKey);
//            }
//        }
        return defaultScore;
    }

}
