package com.baseLearning.guava;

import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;

public class RangeMapTest {
    public static void main(String[] args) {

        Double level4 = 30.0;
        Double level3 = 40.0;
        Double level2 = 50.0;
        Double level1 = 70.0;


        Double score = 20.0;

        System.out.println(getLevelDesc(score,level1,level2,level3,level4));

    }

    private static String getLevelDesc(Double score, double level1, double level2, double level3, double level4) {
        RangeMap<Double, String> rangeMap = TreeRangeMap.create();
        rangeMap.put(Range.lessThan(level4),"无风险");
        rangeMap.put(Range.closedOpen(level4,level3),"低风险");
        rangeMap.put(Range.closedOpen(level3,level2),"中低风险");
        rangeMap.put(Range.closedOpen(level2,level1),"中高风险");
        rangeMap.put(Range.atLeast(level1),"高风险");
        return rangeMap.get(score);
    }
}
