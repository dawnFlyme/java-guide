package com.newlife;

import cn.hutool.core.net.url.UrlQuery;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.util.JacksonUtil;
import lombok.Data;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class XINHUACIJdbigen {
    public static void main(String[] args) throws Exception {

        String sqlAttr = "APPLY_CODE, AGENT_CODE, RISK_CODE, INSURED_NO, CREATE_DATE, ORIGINAL_DATA_RES,\n" +
                "                             BRC_GROUP, INS_MARRIAGE, INS_DRIVER, INS_SOCIAL, INS_BMI, OWN_DRIVER, OWN_SOCIAL,\n" +
                "                             INS_OWN_REL, AGT_AGE, AGT_SERVICE, AGT_EDU, AGT_MARRIAGE, AGT_ENTRYTYPE, AGT_ENTRY, AMT,\n" +
                "                             IS_TYTB, IS_HB, IS_XY, IS_YX, CBAII_PA_ACCUUW_AMOUNT, CBAII_CI_ABNORMALCHECK,\n" +
                "                             CBAII_CI_MAJORDISEASEPAYMENT, CBAII_CI_MAJORDISEASEMONEY, CBAII_CI_MULTICOMPANY,\n" +
                "                             CBAII_CI_DENSE, CBAII_CI_SPECDISEASEPAYMENT, INS_DATA_RES, INS_JOB_GROUP, INS_BRC, INS_RH,\n" +
                "                             INS_TJ, INS_TY, INS_XY, INS_YX, INS_CLM_ALL, INS_CLM_ALL_AMT, INS_CLM_ALL_DEC, INS_CLM_GRP,\n" +
                "                             INS_CLM_GRP_AMT, INS_CLM_GRP_A, INS_CLM_GRP_1, AGT_DATA_RES, AGT_CAREER_GROUP,\n" +
                "                             AGT_LEVEL_GROUP, AGT_TEL_CHG, AGT_LEVEL_CHG, AGT_JY, AGT_RH, AGT_TJ, AGT_TY, AGT_YX,\n" +
                "                             AGT_HB_CLM, AGT_CLM, AGT_CLM_PRO, MODEL_WOE_DATA, REQUEST_ID, RESPONSE_CODE,\n" +
                "                             RESPONSE_MESSAGE, RISK_RATIO, RISK_QUANTILE, RISK_FACTOR";

        sqlAttr = "APPLY_CODE,\n" +
                "AGENT_CODE,\n" +
                "RISK_CODE,\n" +
                "INSURED_NO,\n" +
                "CREATE_DATE,\n" +
                "ORIGINAL_DATA_RES,\n" +
                "BRC_GROUP,\n" +
                "POLICY_MUTUAL_FLAG,\n" +
                "IS_SMOKE_INSURED,\n" +
                "PRODUCT_BASIC_ASSURED,\n" +
                "HOLDER_POSITIVE_DISCLOSURE_FLAG,\n" +
                "INSURED_POSITIVE_DISCLOSURE_FLAG,\n" +
                "FIRST_YEAR_COMM_RATIO,\n" +
                "INSURED_AGE_APPLY,\n" +
                "INSURED_LEVEL_JOB,\n" +
                "INSURED_YEAR_INCOME,\n" +
                "INSURED_MARRIAGE,\n" +
                "INSURED_CATEGORY_DRIVER,\n" +
                "INSURED_BMI,\n" +
                "INSURED_SOCIAL_SECURITY_FLAG,\n" +
                "HOLDER_AGE_APPLY,\n" +
                "HOLDER_MARRIAGE_FLAG,\n" +
                "HOLDER_CATEGORY_DRIVER,\n" +
                "INSURED_RELATION_HOLDER_GROUP,\n" +
                "INSURED_RELATION_BENEF_GROUP,\n" +
                "AGE_LEVEL_GROUP,\n" +
                "AGENT_MARRIAGE_CHANGE,\n" +
                "AGENT_EDU_CHANGE,\n" +
                "CBAII_PA_SPECDISEASEPAYMENT,\n" +
                "CBAII_CI_MAJORDISEASEPAYMENT,\n" +
                "CBAII_CI_MULTICOMPANY,\n" +
                "CBAII_CI_DENSE,\n" +
                "CBAII_CI_SPECDISEASEPAYMENT,\n" +
                "INS_DATA_RES,\n" +
                "INS_HB,\n" +
                "INS_JY,\n" +
                "INS_RH,\n" +
                "INS_TJ,\n" +
                "INS_TY,\n" +
                "INS_ZH,\n" +
                "INS_AGT_UNI,\n" +
                "INS_BRC_UNI,\n" +
                "INS__CLM,\n" +
                "AGT_DATA_RES,\n" +
                "AGT_JY,\n" +
                "AGT_RH,\n" +
                "AGT_TJ,\n" +
                "AGT_ZB,\n" +
                "AGT_HB,\n" +
                "AGT_TYJB,\n" +
                "AGT_ZH,\n" +
                "AGT_IS_HB_INS_UNI,\n" +
                "AGT_HB_CLM,\n" +
                "AGT_HB_CLM_DEC,\n" +
                "AGT_ZB_CLM,\n" +
                "AGT_ZB_CLM_DEC,\n" +
                "AGT__CLM_PAR,\n" +
                "AGT__CLM_WIT,\n" +
                "MODEL_WOE_DATA,\n" +
                "REQUEST_ID,\n" +
                "RESPONSE_CODE,\n" +
                "RESPONSE_MESSAGE,\n" +
                "RISK_RATIO,\n" +
                "RISK_QUANTILE,\n" +
                "RISK_FACTOR";

        String[] encryptDTOList = sqlAttr.split(",");


        System.out.println(encryptDTOList.length);
        StringBuilder stringBuilder = new StringBuilder();

        for (String jsonFiled : encryptDTOList) {


            String camelCase = StrUtil.toCamelCase(jsonFiled).trim();



            stringBuilder
                    .append(":").append(camelCase).append(",");
//                    .append("@JsonProperty(\"").append(jsonFiled.trim()).append("\")").append("\n")
//                    .append("private String ").append(camelCase).append(";").append("\n");



        }

        System.out.println(stringBuilder);



    }

    public static void modelTestParam() {
        ExcelReader reader = ExcelUtil.getReader("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/excel/test.xlsx");

        List<List<Object>> read = reader.read();

        System.out.println(read.get(0));
        System.out.println(read.get(1));


        Map<String, String> map = new LinkedHashMap<>();

        for (int i = 0; i < read.get(0).size(); i++) {
            Object key = read.get(0).get(i);
            Object val = read.get(1).get(i);

            map.put(key.toString(), val.toString());
        }

        System.out.println(JacksonUtil.toJsonStr(map));


    }





        public static void modelParam (){

        String str = "[\"INS_MARRIAGE_woe\", \"INS_DRIVER_woe\", \"INS_SOCIAL_woe\", \"INS_BMI_woe\", \"OWN_DRIVER_woe\", \"OWN_SOCIAL_woe\", \"INS_OWN_REL_woe\", \"AGT_AGE_woe\", \"AGT_SERVICE_woe\", \"AGT_EDU_woe\", \"AGT_MARRIAGE_woe\", \"AGT_ENTRYTYPE_woe\", \"AGT_ENTRY_woe\", \"AMT_woe\", \"IS_TYTB_woe\", \"IS_HB_woe\", \"IS_XY_woe\", \"IS_YX_woe\", \"BRC_GROUP_woe\", \"INS_JOB_GROUP_woe\", \"AGT_CAREER_GROUP_woe\", \"AGT_LEVEL_GROUP_woe\", \"AGT_TEL_CHG_woe\", \"AGT_LEVEL_CHG_woe\", \"AGT_JY_woe\", \"AGT_RH_woe\", \"AGT_TJ_woe\", \"AGT_TY_woe\", \"AGT_YX_woe\", \"AGT_HB_CLM_woe\", \"AGT_CLM_woe\", \"INS_BRC_woe\", \"INS_RH_woe\", \"INS_TJ_woe\", \"INS_TY_woe\", \"INS_XY_woe\", \"INS_YX_woe\", \"INS_CLM_ALL_woe\", \"INS_CLM_ALL_AMT_woe\", \"INS_CLM_ALL_DEC_woe\", \"AGT_CLM_PRO_woe\", \"INS_CLM_GRP_woe\", \"INS_CLM_GRP_AMT_woe\", \"INS_CLM_GRP_A_woe\", \"INS_CLM_GRP_1_woe\", \"cbaii_pa_accuuw_amount_woe\", \"cbaii_ci_abnormalcheck_woe\", \"cbaii_ci_majordiseasepayment_woe\", \"cbaii_ci_majordiseasemoney_woe\", \"cbaii_ci_multicompany_woe\", \"cbaii_ci_dense_woe\", \"cbaii_ci_specdiseasepayment_woe\"]";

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
