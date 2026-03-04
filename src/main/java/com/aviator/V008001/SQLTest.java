package com.aviator.V008001;

public class SQLTest {
    public static void main(String[] args) {

        String startDate = "2026-01-18";
        String endDate = "2026-01-18";
        String sql = "WITH cleaned_base_data AS (\n" +
                "    SELECT \n" +
                "        serial_no,\n" +
                "        province_name,\n" +
                "        city_name,\n" +
                "        (SELECT string_agg(val, ',') \n" +
                "         FROM unnest(string_to_array(COALESCE(call_data_source, ''), ',')) val\n" +
                "         WHERE val NOT IN ('tkeParam', 'medicalSummary','bairong_v2','bairong_v2_portrait','bairong_v2_insurance','shujubao_label_fifty')) AS cleaned_call_data_source,\n" +
                "        (SELECT string_agg(val, ',') \n" +
                "         FROM unnest(string_to_array(COALESCE(has_info_data_source, ''), ',')) val\n" +
                "         WHERE val NOT IN ('bairong_v2','bairong_v2_portrait','bairong_v2_insurance','shujubao_label_fifty')) AS cleaned_has_info_data_source\n" +
                "    FROM log_api_call\n" +
                "    WHERE \n" +
                "       to_char(create_date,'YYYY-MM-DD') between  '" + startDate + "' and '" + endDate + "' and call_data_source not like '%policy%'\n" +
                "),\n" +
                "split_data AS (\n" +
                "    SELECT \n" +
                "        serial_no,\n" +
                "        province_name,\n" +
                "        city_name,\n" +
                "        call_data_item AS split_call_data_source,\n" +
                "        cleaned_has_info_data_source\n" +
                "    FROM cleaned_base_data\n" +
                "    CROSS JOIN unnest(\n" +
                "        string_to_array(COALESCE(cleaned_call_data_source, ''), ',')\n" +
                "    ) AS call_data_item\n" +
                "    WHERE call_data_item != ''\n" +
                "),\n" +
                "statistic_data AS (\n" +
                "    SELECT \n" +
                "        province_name,\n" +
                "        split_call_data_source,\n" +
                "        COUNT(*) AS total_records, \n" +
                "        SUM(\n" +
                "            CASE WHEN \n" +
                "                string_to_array(COALESCE(cleaned_has_info_data_source, ''), ',') \n" +
                "                @> ARRAY[split_call_data_source]\n" +
                "            THEN 1 ELSE 0 END\n" +
                "        ) AS success_records\n" +
                "    FROM split_data\n" +
                "    GROUP BY province_name, split_call_data_source\n" +
                ")\n" +
                "SELECT \n" +
                "    province_name,\n" +
                "    split_call_data_source,\n" +
                "    total_records,\n" +
                "    success_records,\n" +
                "    CASE WHEN total_records > 0 THEN \n" +
                "        CONCAT(ROUND((success_records::NUMERIC / total_records) * 100, 2), '%')\n" +
                "    ELSE '0.00%' END AS query_success_rate_str\n" +
                "FROM statistic_data\n" +
                "ORDER BY province_name, split_call_data_source;";


        System.out.println( sql);
    }
}
