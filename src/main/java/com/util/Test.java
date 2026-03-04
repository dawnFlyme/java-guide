package com.util;

import cn.hutool.core.lang.Pair;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {

        List<Pair<LocalDate, LocalDate>> hasTravelAppointments = Lists.newArrayList(
                new Pair<>(LocalDate.of(2025, 7, 28), LocalDate.of(2025, 8, 4)),
                new Pair<>(LocalDate.of(2025, 8, 2), LocalDate.of(2025, 8, 10)),
                new Pair<>(LocalDate.of(2025, 8, 8), LocalDate.of(2025, 8, 11)),
                new Pair<>(LocalDate.of(2025, 8, 12), LocalDate.of(2025, 8, 15))
        );

        List<Pair<LocalDate, LocalDate>> sortedIntervals = hasTravelAppointments.stream()
                .sorted(Comparator.comparing(Pair::getKey))
                .collect(Collectors.toList());

        // 4. 核心：合并区间
        List<Pair<LocalDate, LocalDate>> mergedList = new ArrayList<>();
        // 初始化第一个合并区间
        Pair<LocalDate, LocalDate> currentMerged = sortedIntervals.get(0);

        for (int i = 1; i < sortedIntervals.size(); i++) {
            Pair<LocalDate, LocalDate> current = sortedIntervals.get(i);
            LocalDate currentStart = current.getKey();
            LocalDate currentEnd = current.getValue();
            LocalDate mergedEnd = currentMerged.getValue();

            // 判断是否重叠/相邻/包含：当前区间的开始日期 <= 合并区间的结束日期 + 1天（相邻也合并）
            if (currentStart.isBefore(mergedEnd.plusDays(1))) {
                // 合并：结束日期取最大值
                LocalDate newEnd = mergedEnd.isAfter(currentEnd) ? mergedEnd : currentEnd;
                currentMerged = Pair.of(currentMerged.getKey(), newEnd);
            } else {
                // 无重叠，将当前合并区间加入列表，更新合并区间为当前区间
                mergedList.add(currentMerged);
                currentMerged = current;
            }
        }

        // 将最后一个合并区间加入列表
        mergedList.add(currentMerged);

        System.out.println(mergedList);


        System.out.println(mergedList);


        Pair<LocalDate, LocalDate> continuousPair = mergedList.get(mergedList.size() - 1);
        LocalDate continuousDate = continuousPair.getValue();

        //先判断订单中的预约天数累计是否超过30天
        long sum = ChronoUnit.DAYS.between(continuousPair.getKey(), continuousDate);


        System.out.println(sum);
        System.out.println(continuousDate);


    }

    private static String getCurrentQuarter() {
        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int quarter = (month - 1) / 3 + 1;
        return now.getYear() + "-" +quarter;
    }
}
