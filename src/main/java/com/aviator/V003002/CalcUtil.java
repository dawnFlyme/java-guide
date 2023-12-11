package com.aviator.V003002;

import com.google.common.collect.Lists;
import com.productname.test.BoHaiDsEnum;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CalcUtil {
    private CalcUtil() {

    }


    public static Double calcScore(TkeCompositeScore compositeScore, String productCode) {

        final Double defaultScore = 5.0;

        if (compositeScore == null) {
            return defaultScore;
        }

        final Double healthScore = compositeScore.getHealthScore();
        final Double financialScore = compositeScore.getFinancialScore();
        final Double behaviorScore = compositeScore.getBehaviorScore();

        List<Double> scoreList = new ArrayList<>();


        final BoHaiDsEnum zeroEnum = BoHaiDsEnum.buildBoHaiDsEnum(BoHaiDsEnum.DsOrderEnum.ZERO, productCode);
        if (healthScore != null) {
            scoreList.add(healthScore * zeroEnum.getRatio());
        }

        final BoHaiDsEnum oneEnum = BoHaiDsEnum.buildBoHaiDsEnum(BoHaiDsEnum.DsOrderEnum.ONE, productCode);
        if (financialScore != null) {
            scoreList.add(financialScore * oneEnum.getRatio());
        }

        final BoHaiDsEnum twoEnum = BoHaiDsEnum.buildBoHaiDsEnum(BoHaiDsEnum.DsOrderEnum.TWO, productCode);
        if (behaviorScore != null) {
            scoreList.add(behaviorScore * twoEnum.getRatio());
        }

        return scoreList.stream().max(Comparator.comparing(x -> x)).orElse(defaultScore);
    }


    /**
     * calc 最大分数
     *
     * @param compositeScore 综合得分
     * @return {@code Double}
     */
    public static Double calcMaxScore(TkeCompositeScore compositeScore) {
        final Double defaultScore = 5.0;
        if (compositeScore == null) {
            return defaultScore;
        }
        List<Double> scoreList = Lists.newArrayList(compositeScore.getHealthScore(), compositeScore.getFinancialScore(), compositeScore.getBehaviorScore());
        return scoreList.stream().max(Comparator.comparing(x -> x)).orElse(defaultScore);
    }

    /**
     * 处理超出100的分数
     *
     * @param val 分数
     * @return {@code Double}
     */
    public static Double handleOver100(Double val) {
        //解决精度丢失问题
        final Double score = fixedPrecisionLoss(val);
        if (score != null && score > 100.0) {
            final BigDecimal decimalScore = BigDecimal.valueOf(score);
            final BigDecimal[] bigDecimals = decimalScore.divideAndRemainder(BigDecimal.ONE);
            final BigDecimal finalScore = bigDecimals[1].add(BigDecimal.valueOf(99.0));
            return finalScore.doubleValue();
        }
        return score;
    }

    public static Double fixedPrecisionLoss(Double score) {
        if (score == null) {
            return score;
        }
        return BigDecimal.valueOf(score).setScale(4, RoundingMode.HALF_UP).doubleValue();
    }


    /**
     * 处理aop over100
     *
     * @param info 信息
     * @return {@code Object}
     */
    public static Object handleAopOver100(Object info) {

        if (info instanceof Double) {
            return handleOver100((Double) info);
        }

        if (info instanceof TkeCompositeScore) {
            TkeCompositeScore tkeCompositeScore = (TkeCompositeScore) info;
            if (tkeCompositeScore.getHealthScore() != null) {
                final Double healthScore = tkeCompositeScore.getHealthScore();
                tkeCompositeScore.setHealthScore(handleOver100(healthScore));
            }
            return tkeCompositeScore;
        }
        return info;
    }
}
