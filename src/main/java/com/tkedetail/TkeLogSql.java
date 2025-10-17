package com.tkedetail;

import cn.hutool.core.util.StrUtil;

public class TkeLogSql {

    public static void main(String[] args) {
        getStatisticsSql("IAd5113cf0", "yyyy-MM-dd", "yyyy-MM-dd", "2022-01-01");
    }

    public static String getStatisticsSql(String appId, String format, String conditionFormat, String dateStr) {
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("select lac.company_name, lac.department_name,lac.app_id, to_char(lac.create_date, '#format#') current_date_str,lac.api_type_name,count(1) api_call_num,\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50) END as \"refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '医疗') END as \"medex_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '财务') END as \"finance_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_info !=99.4401 and lac.score_info !=99.4402  and lac.score_dimension = '行为')  END as \"behavior_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '医疗' and (lac.icd_info like '%95.%' or lac.icd_info like '%96.%' or lac.icd_info like '%97.%' or lac.icd_info like '%98.%' or lac.icd_info like '%99.%')) END  as \"cancer_refuse_num\"\n");
        sqlBuilder.append("from log_api_call lac\n");
        sqlBuilder.append("where status_code = 0 and app_id = '#appId#'");
        if (StrUtil.isNotBlank(conditionFormat) && StrUtil.isNotBlank(dateStr)) {
            sqlBuilder.append(" and to_char(create_date,'#conditionFormat#') = '#dateStr#'\n");
        } else {
            sqlBuilder.append("\n");
        }
        sqlBuilder.append("group by current_date_str, api_type_name, company_name, department_name,  app_id\n");
        sqlBuilder.append("order by current_date_str, company_name, api_type_name");

        String sql = sqlBuilder.toString();

        sql = sql.replaceAll("#format#", format).replaceAll("#appId#", appId);

        if (StrUtil.isNotBlank(conditionFormat) && StrUtil.isNotBlank(dateStr)) {
            sql = sql.replaceAll("#conditionFormat#", conditionFormat).replaceAll("#dateStr#", dateStr);
        }

        System.out.println( sql);
        return sql;
    }
}
