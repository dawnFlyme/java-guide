package com.newlife;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.util.JacksonUtil;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class WoeSetValTest {
    public static void main(String[] args) throws Exception {

        modelParam();

    }





        public static void modelParam (){

        String str = "[\"INS_JY_woe\", \"cbaii_ci_specdiseasepayment_woe\", \"insured_relation_benef_group_woe\", \"product_basic_assured_woe\", \"holder_positive_disclosure_flag_woe\", \"insured_positive_disclosure_flag_woe\", \"AGT_ZB_woe\", \"insured_category_driver_woe\", \"INS_CLM_ALL_woe\", \"INS__CLM_woe\", \"AGT_ZH_woe\", \"insured_marriage_woe\", \"policy_mutual_flag_woe\", \"INS__CLM_PAR_woe\", \"INS_CLM_ALL_PAR_woe\", \"AGT_HB_woe\", \"agent_edu_change_woe\", \"AGT_IS_HB_INS_UNI_woe\", \"AGT__CLM_PAR_woe\", \"insured_year_income_woe\", \"agent_level_group_woe\", \"cbaii_ci_dense_woe\", \"first_year_comm_ratio_woe\", \"AGT_HB_CLM_DEC_woe\", \"INS_CLM_ALL_AMT_woe\", \"holder_age_apply_woe\", \"insured_relation_holder_group_woe\", \"holder_marriage_flag_woe\", \"INS_CLM_ALL_DEC_woe\", \"BRC_GROUP_woe\", \"agent_marriage_change_woe\", \"INS_HB_woe\", \"AGT_HB_CLM_woe\", \"insured_age_apply_woe\", \"INS_TJ_woe\", \"INS_TY_woe\", \"INS_ZH_woe\", \"is_smoke_insured_woe\", \"holder_category_driver_woe\", \"AGT_TJ_woe\", \"AGT_ZB_CLM_woe\", \"insured_bmi_woe\", \"cbaii_ci_majordiseasepayment_woe\", \"AGT_ZB_CLM_DEC_woe\", \"cbaii_ci_multicompany_woe\", \"INS_RH_woe\", \"insured_level_job_woe\", \"INS_AGT_UNI_woe\", \"AGT_JY_woe\", \"cbaii_pa_specdiseasepayment_woe\", \"INS_BRC_UNI_woe\", \"AGT_TYJB_woe\", \"AGT_RH_woe\", \"AGT__CLM_WIT_woe\", \"insured_social_security_flag_woe\"]";

        List<String> strings = JacksonUtil.parseList(str, String.class);

        String typeStr = "[\"brcGroupMap\",\"policyMutualFlagRangeMap\",\"isSmokeInsuredRangeMap\",\"productBasicAssuredRangeMap\",\"holderPositiveDisclosureFlagRangeMap\",\"insuredPositiveDisclosureFlagRangeMap\",\"firstYearCommRatioRangeMap\",\"insuredAgeApplyRangeMap\",\"insuredLevelJobMap\",\"insuredYearIncomeRangeMap\",\"insuredMarriageMap\",\"insuredCategoryDriverMap\",\"insuredBmiRangeMap\",\"insuredSocialSecurityFlagMap\",\"holderAgeApplyRangeMap\",\"holderMarriageFlagMap\",\"holderCategoryDriverMap\",\"insuredRelationHolderGroupMap\",\"insuredRelationBenefGroupMap\",\"agentLevelGroupMap\",\"agentMarriageChangeMap\",\"agentEduChangeMap\",\"cbaiiPaSpecdiseasepaymentMap\",\"cbaiiCiMajordiseasepaymentMap\",\"cbaiiCiMulticompanyMap\",\"cbaiiCiDenseMap\",\"cbaiiCiSpecdiseasepaymentMap\",\"insHbRangeMap\",\"insJyRangeMap\",\"insRhRangeMap\",\"insTjRangeMap\",\"insTyRangeMap\",\"insZhRangeMap\",\"insAgtUniRangeMap\",\"insBrcUniRangeMap\",\"insClmRangeMap\",\"insClmParRangeMap\",\"insClmAllRangeMap\",\"insClmAllAmtRangeMap\",\"insClmAllDecRangeMap\",\"insClmAllParRangeMap\",\"agtJyRangeMap\",\"agtRhRangeMap\",\"agtTjRangeMap\",\"agtZbRangeMap\",\"agtHbRangeMap\",\"agtTyjbRangeMap\",\"agtZhRangeMap\",\"agtIsHbInsUniRangeMap\",\"agtHbClmRangeMap\",\"agtHbClmDecRangeMap\",\"agtZbClmRangeMap\",\"agtZbClmDecRangeMap\",\"agtClmParRangeMap\",\"agtClmWitRangeMap\"]";
        List<String> typeList = JacksonUtil.parseList(typeStr, String.class);

        for (String string : strings) {
            StringBuilder stringBuilder = new StringBuilder();
            String camelCase = StrUtil.toCamelCase(string);

            String matchWoe = camelCase.replace("Woe", "");


            //首字符大写
            camelCase = StrUtil.upperFirst(camelCase);
            String withoutWoe = camelCase.replace("Woe", "");
            Optional<String> first = typeList.stream().filter(e -> e.startsWith(matchWoe)).findFirst();
            if (first.isPresent()) {
                String valMap = first.get();
                //ciModelParam.setAgtHbClmWoe(setModelValWithRangeMap(agentProcessData.getAgtHbClm(), agtHbClmRangeMap));
                if (valMap.contains("RangeMap")) {
                    stringBuilder
                            .append("medexModelParam.set").append(camelCase).append("(setModelValWithRangeMap(originalProcessData.get").append(withoutWoe)
                            .append("()").append(",").append(valMap).append("));").append("\n");
                }else{
                    stringBuilder
                            .append("medexModelParam.set").append(camelCase).append("(setModelValWithMap(originalProcessData.get").append(withoutWoe)
                            .append("()").append(",").append(valMap).append("));").append("\n");
                }

            }
            System.out.println(stringBuilder);



        }
    }


    @Data
    public static class CIBean{
        private String filed;
        private String desc;
    }
}
