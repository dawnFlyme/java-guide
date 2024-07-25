package com.vavrtest;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.vavrtest.picc.UwModelLifeLogPo;
import com.vavrtest.picc.UwModelPALogPo;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.similarity.LevenshteinDistance;

import java.lang.reflect.Field;
import java.util.Optional;

@Data
public class XiangsiDu {

    private String t_org_pa;
    private String f_org_pa;
    private Integer if_disease_pa;
    private Integer if_mult_uw_pa;
    private Integer if_ci_claim_hst_pa;
    private Integer if_disability_hst_pa;
    private Double risk_score_pa;


    private Integer insured_vol_decline_all_pa;
    private Integer insured_vol_unstd_all_pa;
    private Integer insured_vol_claim_not_ann_pa;
    private Integer insured_vol_decclaim_not_ann_pa;
    private Integer insured_vol_unnorm_not_ann_pa;
    private Integer insured_medexam_decline_cnt_pa;
    private Integer insured_medexam_unstd_cnt_pa;
    private Integer insured_as_holder_vol_clm_all_pa;
    private Integer insured_as_holder_vol_decclm_all_pa;
    private Integer insured_as_holder_vol_unnorm_clm_all_pa;

    private Double agent_vol_decline_ci_rate_pa;
    private Double agent_vol_decline_med_rate_pa;
    private Double agent_vol_decline_life_rate_pa;
    private Double agent_vol_decline_pa_rate_pa;
    private Double agent_vol_decline_all_rate_pa;
    private Double agent_vol_cancel_ci_rate_pa;
    private Double agent_vol_cancel_med_rate_pa;
    private Double agent_vol_cancel_life_rate_pa;
    private Double agent_vol_cancel_pa_rate_pa;
    private Double agent_vol_cancel_all_rate_pa;
    private Double agent_vol_12m_claim_med_rate_pa;
    private Double agent_vol_decclaim_ci_rate_pa;
    private Double agent_vol_decclaim_med_rate_pa;
    private Double agent_vol_decclaim_life_rate_pa;
    private Double agent_vol_decclaim_pa_rate_pa;
    private Double agent_vol_decclaim_not_ann_rate_pa;
    private Double agent_clm_insured_to_hospital_pa;
    private Double agent_clm_insured_to_disease_pa;
    private Double agent_clm_insured_to_hospital_and_disease_pa;


    public static void main(String[] args) {
        final Field[] fields = ReflectUtil.getFields(XiangsiDu.class);

        for (int i = 0; i < fields.length; i++) {
            final Field field = fields[i];
            final String name = field.getName();
            final String typeName = field.getGenericType().getTypeName().replace("java.lang.", "");
            generateFiled(name, typeName);
//            dbPoColumn(name, typeName);
//            generateModelFiled(name, typeName);
//            setModel(name, typeName);
        }

        buildSql();
    }

    private static void buildSql() {
        StringBuilder stringBuilder = new StringBuilder();
        final Field[] fields = ReflectUtil.getFields(UwModelPALogPo.class);
        for (int i = 0; i < fields.length; i++) {
            final Field field = fields[i];
            final String name = field.getName();
            stringBuilder.append(":").append(name).append(",");
        }
        System.out.println(stringBuilder);
    }

    private static void setModel(String name, String typeName) {
        final String s1 = Optional.ofNullable(StrUtil.toCamelCase(name)).filter(s -> !s.isEmpty()).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).orElse("");
        String str = "uwPAModelParam.set" + s1 + "(uwAgentPo.get" + s1 + "() != null ? uwAgentPo.get" + s1 + "() : 0);";
        System.out.println(str);
    }

    private static void generateFiled(String name, String typeName) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("private").append(" ").append(typeName).append(" ").append(StrUtil.toCamelCase(name)).append(";");
        System.out.println(stringBuilder);
    }

    private static void generateModelFiled(String name, String typeName) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("@ModelFiled(\"").append(name.toUpperCase()).append("\")").append("\n");
        stringBuilder.append("private").append(" ").append(typeName).append(" ").append(StrUtil.toCamelCase(name)).append(";").append("\n");
        System.out.println(stringBuilder);
    }

    private static void dbPoColumn(String name, String typeName) {
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("@ColumnName(\"").append(name).append("\")");
        System.out.println(stringBuilder2);
        stringBuilder.append("public").append(" ").append(typeName).append(" ").append("get").append(Optional.ofNullable(StrUtil.toCamelCase(name)).filter(s -> !s.isEmpty()).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).orElse("")).append("(){return ").append(StrUtil.toCamelCase(name)).append(";}");
        System.out.println(stringBuilder);
    }
}
