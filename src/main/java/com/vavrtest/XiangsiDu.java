package com.vavrtest;

import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.vavrtest.picc.UwModelLifeLogPo;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.similarity.LevenshteinDistance;

import java.lang.reflect.Field;
import java.util.Optional;

@Data
public class XiangsiDu {


    private String t_org_life;
    private String f_org_life;
    private Integer if_disease_life;
    private Integer if_family_hst_life;
    private Integer if_claim_denial_life;
    private Double  premium_installment_life;
    private Double  insured_amt_life;
    private Double  risk_score_life;

    private Integer insured_vol_decline_all_life;
    private Integer insured_vol_surrender_ann_life;
    private Integer insured_vol_claim_not_ann_life;
    private Integer insured_vol_decclaim_not_ann_life;
    private Integer insured_as_holder_vol_clm_all_life;
    private Integer insured_as_holder_vol_decclm_all_life;


    private Double agent_vol_decline_ci_rate_life;
    private Double agent_vol_decline_med_rate_life;
    private Double agent_vol_decline_life_rate_life;
    private Double agent_vol_decline_rate_life;
    private Double agent_vol_cancel_ci_rate_life;
    private Double agent_vol_12m_claim_med_rate_life;
    private Double agent_vol_12m_claim_life_rate_life;
    private Double agent_vol_12m_claim_not_ann_rate_life;
    private Double agent_vol_24m_claim_ci_rate_life;
    private Double agent_vol_24m_claim_med_rate_life;
    private Double agent_vol_24m_claim_life_rate_life;
    private Double agent_vol_24m_claim_not_ann_rate_life;
    private Double agent_vol_36m_claim_med_rate_life;
    private Double agent_vol_decclaim_med_rate_life;
    private Double agent_vol_decclaim_life_rate_life;
    private Double agent_vol_decclaim_not_ann_rate_life;
    private Double agent_insured_add_ci_pol_rate_life;
    private Double agent_insured_add_med_pol_rate_life;
    private Double agent_insured_add_liife_pol_rate_life;
    private Double agent_insured_add_pol_rate_life;
    private Double agent_clm_insured_to_hospital_life;
    private Double agent_clm_insured_to_disease_life;
    private Double agent_clm_insured_to_hospital_and_disease_life;

    public static void main(String[] args) {
        final Field[] fields = ReflectUtil.getFields(XiangsiDu.class);

        for (int i = 0; i < fields.length; i++) {
            final Field field = fields[i];
            final String name = field.getName();
            final String typeName = field.getGenericType().getTypeName().replace("java.lang.", "");
//            generateModelFiled(name, typeName);
//            dbPoColumn(name, typeName);
//            setModel(name, typeName);
        }

        buildSql();
    }

    private static void buildSql() {
        StringBuilder stringBuilder = new StringBuilder();
        final Field[] fields = ReflectUtil.getFields(UwModelLifeLogPo.class);
        for (int i = 0; i < fields.length; i++) {
            final Field field = fields[i];
            final String name = field.getName();
            stringBuilder.append(":").append(name).append(",");
        }
        System.out.println(stringBuilder);
    }

    private static void setModel(String name, String typeName) {
        final String s1 = Optional.ofNullable(StrUtil.toCamelCase(name)).filter(s -> !s.isEmpty()).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).orElse("");
        String str = "uwLifeModelParam.set"+s1+"(uwAgentPo.get"+s1+"() != null ? uwAgentPo.get"+s1+"() : 0.0D);";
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
        stringBuilder.append("private").append(" ").append(typeName).append(" ").append(StrUtil.toCamelCase(name)).append(";");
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
