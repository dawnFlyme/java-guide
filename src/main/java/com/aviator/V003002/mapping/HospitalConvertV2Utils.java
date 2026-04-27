package com.aviator.V003002.mapping;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.aviator.V003002.score_mapping.HospitalRuleCode;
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
public class HospitalConvertV2Utils {

    private static final Logger LOGGER = LoggerFactory.getLogger(HospitalConvertV2Utils.class);
    static Table<String, String, String> HOSPITAL_MAP = HashBasedTable.create();

    static String defaultScore = "0.0";

    static {

        for (HospitalRuleCode value : HospitalRuleCode.values()) {
            String ruleCode = value.getCode();
            String  fileName = "hospital_" + ruleCode + "_convert.csv";
            String strMapping = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V003002/hospital/"+fileName, StandardCharsets.UTF_8);

            String[] tmp = strMapping.split("\n", -1);
            for (String s : tmp) {
                List<String> icdList = Arrays.stream(s.split("\t")).map(HospitalConvertV2Utils::cleanStr).collect(Collectors.toList());
                HOSPITAL_MAP.put(ruleCode, icdList.get(0), icdList.get(1));
            }
        }
        System.out.println(String.format("[HospitalConvertV2Utils] rowKeySet is %s, map size is %d", HOSPITAL_MAP.rowKeySet(), HOSPITAL_MAP.size()));
    }

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    public static String convertToScore(String ruleSourceCode, String hospitalName) {
        if (StrUtil.isBlank(ruleSourceCode) || StrUtil.isBlank(hospitalName)){
            return defaultScore;
        }
        Map<String, String> row = HOSPITAL_MAP.row(ruleSourceCode);
        Set<String> hospitalKey = row.keySet();


        //按医院名称模糊匹配
        String value = hospitalKey.stream().filter(hospitalName::contains).findFirst().map(row::get).orElse(null);

        if (value != null){
            return value;
        }

        //未匹配到将 将row中的key拆开为单个字符串 再进行contains匹配
//        for (String dKey : hospitalKey) {
//            List<String> singleCharList = dKey.chars().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.toList());
//            if (singleCharList.stream().allMatch(hospitalName::contains)) {
//                return row.get(dKey);
//            }
//        }
        return defaultScore;
    }

}
