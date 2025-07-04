package com.newlife;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.google.common.collect.Lists;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NewLifeModelParamTest {
    public static void main(String[] args) throws Exception {

        ArrayList<String> strings = Lists.newArrayList("INS_MARRIAGE",
                "INS_DRIVER",
                "INS_SOCIAL",
                "INS_BMI",
                "OWN_DRIVER",
                "OWN_SOCIAL",
                "INS_OWN_REL",
                "AGT_AGE",
                "AGT_SERVICE",
                "AGT_EDU",
                "AGT_MARRIAGE",
                "AGT_ENTRYTYPE",
                "AGT_ENTRY",
                "AMT",
                "IS_TYTB",
                "IS_HB",
                "IS_XY",
                "IS_YX",
                "cbaii_pa_accuuw_amount",
                "cbaii_ci_abnormalcheck",
                "cbaii_ci_majordiseasepayment",
                "cbaii_ci_majordiseasemoney",
                "cbaii_ci_multicompany",
                "cbaii_ci_dense",
                "cbaii_ci_specdiseasepayment",
                "INS_JOB_GROUP",
                "AGT_CAREER_GROUP",
                "AGE_LEVEL_GROUP",
                "BRC_GROUP",
                "AGT_TEL_CHG",
                "AGT_LEVEL_CHG");

        ArrayList<String> medexList = Lists.newArrayList("BRC_GROUP",
                "policy_mutual_flag",
                "is_smoke_insured",
                "product_basic_assured",
                "holder_positive_disclosure_flag",
                "insured_positive_disclosure_flag",
                "first_year_comm_ratio",
                "insured_age_apply",
                "insured_level_job",
                "insured_year_income",
                "insured_marriage",
                "insured_category_driver",
                "insured_bmi",
                "insured_social_security_flag",
                "holder_age_apply",
                "holder_marriage_flag",
                "holder_category_driver",
                "insured_relation_holder_group",
                "insured_relation_benef_group",
                "AGE_LEVEL_GROUP",
                "agent_marriage_change",
                "agent_edu_change",
                "cbaii_pa_specdiseasepayment",
                "cbaii_ci_majordiseasepayment",
                "cbaii_ci_multicompany",
                "cbaii_ci_dense",
                "cbaii_ci_specdiseasepayment");

        strings.forEach(s -> {
            System.out.println(s+"=========="+StrUtil.upperFirst(StrUtil.toCamelCase(s)));;
        });

    }

    public static void modelTestParam() {
        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/newlife/test.xlsx");

        List<List<Object>> read = reader.read();



        Map<String, String> map = new LinkedHashMap<>();

        for (int i = 0; i < read.get(0).size(); i++) {
            Object key = read.get(0).get(i);
            Object val = read.get(2).get(i);

            map.put(key.toString(), val.toString());
        }

        System.out.println(JacksonUtil.toJsonStr(map));


    }





        public static void modelParam (){

        String str = "[\"INS_JY_woe\", \"cbaii_ci_specdiseasepayment_woe\", \"insured_relation_benef_group_woe\", \"product_basic_assured_woe\", \"holder_positive_disclosure_flag_woe\", \"insured_positive_disclosure_flag_woe\", \"AGT_ZB_woe\", \"insured_category_driver_woe\", \"INS_CLM_ALL_woe\", \"INS__CLM_woe\", \"AGT_ZH_woe\", \"insured_marriage_woe\", \"policy_mutual_flag_woe\", \"INS__CLM_PAR_woe\", \"INS_CLM_ALL_PAR_woe\", \"AGT_HB_woe\", \"agent_edu_change_woe\", \"AGT_IS_HB_INS_UNI_woe\", \"AGT__CLM_PAR_woe\", \"insured_year_income_woe\", \"agent_level_group_woe\", \"cbaii_ci_dense_woe\", \"first_year_comm_ratio_woe\", \"AGT_HB_CLM_DEC_woe\", \"INS_CLM_ALL_AMT_woe\", \"holder_age_apply_woe\", \"insured_relation_holder_group_woe\", \"holder_marriage_flag_woe\", \"INS_CLM_ALL_DEC_woe\", \"BRC_GROUP_woe\", \"agent_marriage_change_woe\", \"INS_HB_woe\", \"AGT_HB_CLM_woe\", \"insured_age_apply_woe\", \"INS_TJ_woe\", \"INS_TY_woe\", \"INS_ZH_woe\", \"is_smoke_insured_woe\", \"holder_category_driver_woe\", \"AGT_TJ_woe\", \"AGT_ZB_CLM_woe\", \"insured_bmi_woe\", \"cbaii_ci_majordiseasepayment_woe\", \"AGT_ZB_CLM_DEC_woe\", \"cbaii_ci_multicompany_woe\", \"INS_RH_woe\", \"insured_level_job_woe\", \"INS_AGT_UNI_woe\", \"AGT_JY_woe\", \"cbaii_pa_specdiseasepayment_woe\", \"INS_BRC_UNI_woe\", \"AGT_TYJB_woe\", \"AGT_RH_woe\", \"AGT__CLM_WIT_woe\", \"insured_social_security_flag_woe\"]";

        List<String> strings = JacksonUtil.parseList(str, String.class);

        for (String string : strings) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder
                    .append("@JsonProperty(\"").append(string).append("\")").append("\n")
                    .append("private Double ").append(StrUtil.toCamelCase(string)).append(";").append("\n");

            System.out.println(stringBuilder);

        }
    }


    @Data
    public static class CIBean{
        private String filed;
        private String desc;
    }
}
