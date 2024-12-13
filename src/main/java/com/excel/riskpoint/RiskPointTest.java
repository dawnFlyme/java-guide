package com.excel.riskpoint;

import cn.hutool.poi.excel.ExcelUtil;
import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;
import lombok.Data;

import java.util.List;

public class RiskPointTest {

    private static final RangeMap<Double, String> rangeMap = TreeRangeMap.create();

    @Data
    public static class RiskPoint {
        private String percent;
        private String ratio;
    }


    public static void main(String[] args) {
        final List<RiskPoint> riskPoints = ExcelUtil.getReader("E:\\ALearn\\java-guide\\src\\main\\java\\com\\excel\\riskpoint\\risk_point.xlsx").readAll(RiskPoint.class);

        //生成 RangeMap
        for (int i = riskPoints.size() - 1; i >= 0; i--) {
            if (i == 0) {
                final String percent = riskPoints.get(i).getPercent();
                final String ratio1 = riskPoints.get(i).getRatio();
                final String percentStr = String.format("%.1f", Double.parseDouble(percent) * 100) + "%";
                System.out.println("[" + ratio1 + ",+∞)" + " : " + percentStr);
                rangeMap.put(Range.atLeast(Double.parseDouble(ratio1)), percentStr);
            } else {
                final String percent = riskPoints.get(i).getPercent();
                final String ratio1 = riskPoints.get(i).getRatio();
                final String ratio2 = riskPoints.get(i - 1).getRatio();
                final String percentStr = String.format("%.1f", Double.parseDouble(percent) * 100) + "%";
                System.out.println("[" + ratio1 + "," + ratio2 + ")" + " : "+ percentStr);
                rangeMap.put(Range.closedOpen(Double.parseDouble(ratio1), Double.parseDouble(ratio2)), percentStr);
            }
        }

        System.out.println(rangeMap.get(1.0));
        System.out.println(rangeMap.get(0.02));
    }

}
