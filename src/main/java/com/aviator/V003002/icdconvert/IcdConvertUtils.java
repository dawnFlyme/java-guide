package com.aviator.V003002.icdconvert;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.score_mapping.IcdConvertUtilsV2;
import com.aviator.V003002.score_mapping.RuleSourceCodeV2;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IcdConvertUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(IcdConvertUtils.class);

    static String cleanStr(String str) {
        return str.replace("\r", "").replace("\t", "")
                .replace("\n", "").trim();
    }

    static Map<String, Map<String, String>> INSURANCE_ICD_MAP = new HashMap<>();

    static Table<String, String, String> INSURANCE_ICD_MAPV2 = HashBasedTable.create();


    static {

        for (RuleSourceCode value : RuleSourceCode.values()) {

            String ruleCode = value.getCode();
            String icdMapping = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003002\\icdconvert\\"+ruleCode+"_icd_convert.csv", StandardCharsets.UTF_8);


            String[] tmp = icdMapping.split("\n", -1);
            Map<String, String> icdMap = new LinkedHashMap<>(tmp.length);
            for (String tmp2 : tmp) {
                String[] tmp3 = tmp2.split("\t");
                String key = cleanStr(tmp3[0]);
                String val = cleanStr(tmp3[1]);
                icdMap.put(key, val);
            }
            LOGGER.info("[IcdConvertUtils] ruleCode is {}, map size is {}", ruleCode, icdMap.size());
            INSURANCE_ICD_MAP.put(ruleCode, icdMap);
        }

        for (RuleSourceCodeV2 value : RuleSourceCodeV2.values()) {
            String ruleCode = value.getCode();
            String icdMapping = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\V003002\\score_mapping\\"+ruleCode+"_icd_convert.csv", StandardCharsets.UTF_8);

            String[] tmp = icdMapping.split("\n", -1);
            //取第一行表头 过滤掉一列的key
            List<String> headerList = Arrays.stream(tmp[0].split("\t")).map(IcdConvertUtils::cleanStr).skip(1).collect(Collectors.toList());
            for (int i = 1; i < tmp.length; i++) {
                List<String> icdList = Arrays.stream(tmp[i].split("\t")).map(IcdConvertUtils::cleanStr).collect(Collectors.toList());

                //需要mapping的列
                final int total = icdList.size() - 1;
                for (int j = 0; j < total; j++) {
                    final String header = headerList.size() > j ? "_" + headerList.get(j) : "";
                    //第一列为icd key,其余列为mapping的值
                    INSURANCE_ICD_MAPV2.put(ruleCode + header, icdList.get(0), icdList.get(j + 1));
                }
            }
        }
        LOGGER.info("[IcdConvertUtilsV2] rowKeySet is {}, map size is {}", INSURANCE_ICD_MAPV2.rowKeySet(), INSURANCE_ICD_MAPV2.size());
    }

    public static void main(String[] args) {
        final Map<String, String> map1 = INSURANCE_ICD_MAP.get(RuleSourceCode.LIFE_THREE.getCode());
        final Map<String, String> map2 = INSURANCE_ICD_MAPV2.row(RuleSourceCode.LIFE_THREE.getCode());

        System.out.println(map1.size());
        System.out.println(map2.size());
        System.out.println(map1.equals(map2));
    }



    public static String getMappingScore(String ruleSourceCode, String keyScore) {
        return INSURANCE_ICD_MAP.get(ruleSourceCode).getOrDefault(keyScore, keyScore);
    }
}
