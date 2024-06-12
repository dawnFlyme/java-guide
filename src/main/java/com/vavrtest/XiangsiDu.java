package com.vavrtest;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.similarity.LevenshteinDistance;

import java.lang.reflect.Field;
import java.util.Optional;

@Data
public class XiangsiDu {

    private Integer insured_vol_effect_ann_medex;
    private Integer insured_vol_decline_all_medex;
    private Integer insured_vol_unstd_all_medex;
    private Integer insured_vol_claim_not_ann_medex;
    private Integer insured_vol_decclaim_not_ann_medex;
    private Integer insured_vol_unnorm_not_ann_medex;
    private Integer insured_medexam_decline_cnt_medex;
    private Integer insured_medexam__unstd_cnt_medex;
    private Integer insured_as_holder_vol_clm_all_medex;
    private Integer insured_as_holder_vol_decclm_all_medex;
    private Integer insured_as_holder_vol_unnorm_clm_all_medex;
    private Integer insured_days_earlest_med_medex;
    private Integer insured_days_last_med_medex;
    private Double agent_vol_decline_ci_rate_medex;
    private Double agent_vol_decline_med_rate_medex;
    private Double agent_vol_cancel_med_rate_medex;
    private Double agent_vol_12m_claim_med_rate_medex;
    private Double agent_vol_12m_claim_ci_rate_medex;
    private Double agent_vol_12m_claim_not_ann_rate_medex;
    private Double agent_vol_24m_claim_med_rate_medex;
    private Double agent_vol_24m_claim_ci_rate_medex;
    private Double agent_vol_24m_claim_not_ann_rate_medex;
    private Double agent_vol_36m_claim_med_rate_medex;
    private Double agent_vol_36m_claim_ci_rate_medex;
    private Double agent_vol_36m_claim_not_ann_rate_medex;
    private Double agent_vol_decclaim_med_rate_medex;
    private Double agent_vol_decclaim_not_ann_rate_medex;
    private Double agent_vol_claim_unnorm_med_rate_medex;
    private Double agent_insured_add_med_pol_rate_medex;
    private Double agent_insured_add_ci_pol_rate_medex;
    private Double agent_insured_add_pol_rate_medex;
    private Double agent_clm_insured_to_hospital_medex;
    private Double agent_clm_insured_to_disease_medex;
    private Double agent_clm_insured_to_hospital_and_disease_medex;

    public static void main(String[] args) {
        final Field[] fields = ReflectUtil.getFields(XiangsiDu.class);

        for (int i = 0; i < fields.length; i++) {
            final Field field = fields[i];
            final String name = field.getName();
            final String typeName = field.getGenericType().getTypeName();
            setModel(name, typeName);
        }

    }

    private static void setModel(String name, String typeName) {
        StringBuilder stringBuilder = new StringBuilder();

        final String s1 = Optional.ofNullable(StrUtil.toCamelCase(name))
                .filter(s -> !s.isEmpty())
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
                .orElse("");

        stringBuilder.append("set").append(s1);
        System.out.println(stringBuilder);
    }

    private static void dbPoColumn(String name, String typeName) {
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 =  new StringBuilder();
        stringBuilder2.append("@ColumnName(\"").append(name).append("\")");
        System.out.println(stringBuilder2);
        stringBuilder.append("public").append(" ").append(typeName).append(" ").append("get").append(Optional.ofNullable(StrUtil.toCamelCase(name))
                .filter(s -> !s.isEmpty())
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
                .orElse("")).append("(){return ").append(StrUtil.toCamelCase(name)).append(";}");
        System.out.println(stringBuilder);
    }
}
