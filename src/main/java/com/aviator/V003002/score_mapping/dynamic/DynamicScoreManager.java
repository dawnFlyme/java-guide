package com.aviator.V003002.score_mapping.dynamic;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.google.common.collect.Tables;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DynamicScoreManager {

    /**
     * 核心存储结构
     * 外层 Map Key: ruleCode (如 life_lt)
     * Table RowKey: rowId (如 49.001)
     * Table ColumnKey: fullKey (如 life_lt_five)
     */
    private static final Map<String, Table<String, String, String>> tableRegistry = new ConcurrentHashMap<>();

    /**
     * 【取值接口】
     * 直接通过完整 Key 和 行标获取分值
     */
    public static String getScore(String fullKey, String rowId) {
        // 1. 从 fullKey 中截取 ruleCode (例如从 "life_lt_five" 截取 "life_lt")
        int lastUnderline = fullKey.lastIndexOf("_");
        if (lastUnderline <= 0) return "0.0";
        String ruleCode = fullKey.substring(0, lastUnderline);

        // 2. 从注册表中获取对应的 Guava Table
        Table<String, String, String> table = tableRegistry.get(ruleCode);

        if (table != null) {
            String score = table.get(rowId, fullKey);
            return score != null ? score : "0.0";
        }
        return "0.0";
    }

    /**
     * 【更新接口】
     * 使用新生成的 Table 替换旧 Table，实现热加载
     */
    public static void updateRegistry(String ruleCode, Table<String, String, String> newTable) {
        // 使用同步封装确保线程安全，或者直接替换引用
        tableRegistry.put(ruleCode, Tables.unmodifiableTable(newTable));
    }
}