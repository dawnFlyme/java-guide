package com.encrypt;


import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.google.common.collect.Lists;
import org.apache.commons.codec.binary.Base64;


import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class StrTest {
    public static void main(String[] args){


        String str = "人保寿险粤港澳大湾区粤享无忧重大疾病保险（卓越版）（基本部分）";

        final ArrayList<String> strings = Lists.newArrayList(str);

        System.out.println(str.contains("粤港澳"));
        System.out.println(strings.stream().anyMatch(x -> x.contains("粤港澳")));


        System.out.println("2021/06/01".replaceAll("/","-"));


        System.out.println(MD5.create().digestHex16("BeeTech"));


        String idCardMd5 = "";

        idCardMd5 = idCardMd5.substring(0,32);


        System.out.println(idCardMd5);
    }

    public static String getSql_2(String appId, String format, String dateStr) {
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("select lac.company_name, lac.department_name,lac.app_id, to_char(create_date, '#format#') current_year,lac.api_type_name,count(1) api_call_num,\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50) END as \"refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '医疗') END as \"medex_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '财务') END as \"finance_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '行为')  END as \"behavior_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '行为')  END as \"behavior_refuse_num\",\n");
        sqlBuilder.append("       CASE WHEN count(1) = 0 THEN 0 else count(1) filter (where lac.score_info >= 50 and lac.score_dimension = '医疗' and (lac.icd_info like '%95.%' or lac.icd_info like '%96.%' or lac.icd_info like '%97.%' or lac.icd_info like '%98.%' or lac.icd_info like '%99.%')) END  as \"cancer_refuse_num\"\n");
        sqlBuilder.append("from log_api_call lac\n");
        sqlBuilder.append("where status_code = 0 and app_id = '#appId#'");
        if (StrUtil.isNotBlank(dateStr)) {
            sqlBuilder.append(" and to_char(create_date,'#format#') = '#dateStr#'\n");
        } else {
            sqlBuilder.append("\n");
        }
        sqlBuilder.append("group by current_year, api_type_name, company_name, department_name,  app_id\n");
        sqlBuilder.append("order by current_year, company_name, api_type_name");

        String sql = sqlBuilder.toString();

        sql = sql.replaceAll("#format#", format).replaceAll("#appId#", appId);

        if (StrUtil.isNotBlank(dateStr)) {
            sql = sql.replaceAll("#dateStr#", dateStr);
        }
        return sql;
    }

    public static String genAesSecret(){
        try {
            KeyGenerator kg = KeyGenerator.getInstance("AES");
            //下面调用方法的参数决定了生成密钥的长度，可以修改为128, 192或256
            kg.init(192);
            SecretKey sk = kg.generateKey();
            byte[] b = sk.getEncoded();
            String secret = Base64.encodeBase64String(b);
            return secret;
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new RuntimeException("没有此算法");
        }
    }
}
