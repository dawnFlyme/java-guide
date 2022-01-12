package com.aviator.v002;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class PAV001002_Test {
    public static void main(String[] args) {


        String name = "pa_v002001_s.av";

        String pa_v001002 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\v002\\" + name,
                "utf-8");


        AviatorInit.Init();


        boolean is_all = true;


        Map<String, Object> params = new HashMap<>();

        Map<String, Object> yibao = new HashMap<>();
        yibao.put("score1", 287.84);


        Map<String, Object> jindou = null;
        if (is_all){
            jindou = new HashMap<>();
            jindou.put("score1", 63.89);
            jindou.put("score2", 100);
        }


        Map<String, Object> yikang = null;
        if (!is_all){
            yikang = new HashMap<>();
            yikang.put("score1", 64.8898);
            yikang.put("score2", 97.9998);
        }

        Map<String, Object> baihang = new HashMap<>();
        baihang.put("person_credit_indices", 9);
        baihang.put("person_cheat_indices", 6);
        baihang.put("loan_active_indices", -1);
        baihang.put("break_active_indices", -1);
        baihang.put("gang_credit_label", 2);
        baihang.put("gang_cheat_indices", 5);
        baihang.put("gang_active_indices", 7);
        baihang.put("gang_scale_indices", -1);
        baihang.put("cheat_name_hit", "Y");
        baihang.put("risk_score", 1000);


        Map<String, Object> bairong = new HashMap<>();

        bairong.put("bfscoreintegrated", "95.6659");
        bairong.put("bftl_id_m6_nbank_passnum","13");
        bairong.put("bftl_id_m6_nbank_passorg","6");
        bairong.put("bftl_id_m6_nbank_passlendamt","101");
        bairong.put("bftl_cell_m6_nbank_passnum","1");
        bairong.put("bftl_cell_m6_nbank_passorg","1");
        bairong.put("bftl_cell_m6_nbank_passlendamt","2");


        Map<String, Object> baihang_alpha = new HashMap<>();
        baihang_alpha.put("bhGscore21", 150);
        baihang_alpha.put("bhGscore23", 180);
        baihang_alpha.put("bhGscore25", 130);
        baihang_alpha.put("daysLatestApprvQuery", 1);
        baihang_alpha.put("queryCnt90", 9);
        baihang_alpha.put("apprvQueryCnt270", 4);
        baihang_alpha.put("xdgsQueryCnt90", 10);
        baihang_alpha.put("jrgsQueryCnt270", 4);
        baihang_alpha.put("queryOrgCnt270", 6);
        baihang_alpha.put("lendAcctCntHis", 2);
        baihang_alpha.put("lendAcctCnt180", 9);
        baihang_alpha.put("lendOrgCnt180", 5);
        baihang_alpha.put("qtjgLendAcctCntHis", 1);
        baihang_alpha.put("lendAvgAmt90", 5);
        baihang_alpha.put("xdgsLendSumAmt1080", 2);
        baihang_alpha.put("jrgsLendSumAmt270", 10);
        baihang_alpha.put("revolvLendAcctCntHis", 9);
        baihang_alpha.put("noClosedLendAcctCnt", 2);
        baihang_alpha.put("normLendSumAmt", 7);
        baihang_alpha.put("normLendSumBal", 12708.2);
        baihang_alpha.put("paidLendGoodToBadCnt1080",8);
        baihang_alpha.put("daysLatestOverdue30Lend",8);


        Map<String, Object> tongdun = new HashMap<>();
        tongdun.put("score1", 70);


        params.put("yibao", yibao);
        params.put("jindou", jindou);
        params.put("yikang", yikang);
        params.put("bairong", bairong);
        params.put("baihang", baihang);
        params.put("baihang_alpha", baihang_alpha);
        params.put("tongdun", tongdun);
        Expression compile1 = AviatorEvaluator.compile(pa_v001002);






        Map<String, Object> stringMapMap = buildParam();

        Double execute1 = (Double) compile1.execute(stringMapMap);


        System.out.println("execute:"+execute1);


        System.out.println(JacksonUtil.toJsonStr(params));



    }

    public static Map<String,Object> buildParam(){
        String  json = "{\"tongdun\":null,\"baihang_alpha\":null,\"bairong_v2\":{\"bftl_cell_t10_nbank_num\":\"24\",\"bftl_cell_t5_nbank_lendamt\":\"101\",\"bftl_cell_t0_nbank_lendamt\":\"59\",\"bftl_id_t10_nbank_num\":\"25\",\"bftl_cell_t3_nbank_num\":\"21\",\"bftl_cell_m6_nbank_passorg\":\"1\",\"bftl_id_t9_nbank_lendamt\":\"101\",\"bftl_id_t4_nbank_lendamt\":\"101\",\"bftl_id_m6_nbank_passnum\":\"2\",\"bftl_id_t3_nbank_org\":\"11\",\"bftl_cell_t6_nbank_org\":\"11\",\"bftl_id_t10_nbank_lendamt\":\"101\",\"bftl_id_t11_nbank_num\":\"24\",\"bftl_cell_t2_nbank_num\":\"19\",\"bftl_id_t2_nbank_org\":\"10\",\"bftl_id_m3_nbank_passorg\":\"1\",\"bftl_cell_eletail_num\":\"4\",\"bftl_id_t9_nbank_org\":\"13\",\"bftl_id_t1_nbank_num\":\"17\",\"bftl_id_t2_nbank_reamt\":\"47\",\"bftl_id_t4_nbank_reamt\":\"46\",\"bftl_id_t3_nbank_reamt\":\"47\",\"bftl_cell_t9_nbank_num\":\"25\",\"bftl_id_t8_nbank_num\":\"27\",\"bftl_cell_t7_nbank_org\":\"11\",\"bftl_id_m12_nbank_passnum\":\"11\",\"bftl_id_t5_nbank_reamt\":\"46\",\"bftl_id_t6_nbank_reamt\":\"41\",\"bftl_cell_eletail_lasttime\":\"2021-07-29\",\"bftl_cell_t11_nbank_lendamt\":\"101\",\"bftl_id_m3_nbank_passlendamt\":\"2\",\"bftl_cell_t11_nbank_num\":\"24\",\"bftl_id_t1_nbank_lendamt\":\"101\",\"bftl_cell_t0_nbank_org\":\"3\",\"bftl_id_t6_nbank_num\":\"25\",\"bftl_cell_m9_nbank_passnum\":\"4\",\"bftl_cell_m9_nbank_passlendamt\":\"32\",\"bftl_cell_eletail_lasttype\":\"h\",\"bftl_id_t11_nbank_org\":\"11\",\"bftl_id_t1_nbank_org\":\"8\",\"bftl_cell_t8_nbank_reamt\":\"30\",\"bftl_id_m12_nbank_passlendamt\":\"91\",\"bftl_id_t1_nbank_reamt\":\"38\",\"bftl_cell_t8_nbank_org\":\"11\",\"bftl_cell_t7_nbank_reamt\":\"31\",\"bftl_cell_t2_nbank_lendamt\":\"101\",\"bftl_cell_t6_nbank_reamt\":\"32\",\"bftl_id_eletail_num\":\"6\",\"bftl_id_t0_nbank_reamt\":\"35\",\"bftl_cell_t4_nbank_reamt\":\"37\",\"bftl_id_m12_nbank_passorg\":\"4\",\"bftl_cell_t5_nbank_reamt\":\"37\",\"bftl_cell_t3_nbank_reamt\":\"37\",\"bftl_id_eletail_lasttype\":\"e\",\"bftl_id_t2_nbank_lendamt\":\"101\",\"bftl_id_t9_nbank_num\":\"26\",\"bftl_cell_t4_nbank_num\":\"22\",\"bftl_id_m9_nbank_passnum\":\"5\",\"bftl_cell_t10_nbank_org\":\"11\",\"bftl_cell_m12_nbank_passlendamt\":\"59\",\"bftl_id_t3_nbank_lendamt\":\"101\",\"bftl_cell_t9_nbank_reamt\":\"22\",\"bftl_id_t0_nbank_num\":\"11\",\"bftl_id_m6_nbank_passorg\":\"1\",\"bftl_cell_t3_nbank_lendamt\":\"101\",\"bftl_cell_t1_nbank_num\":\"15\",\"bftl_id_m6_nbank_passlendamt\":\"13\",\"bftl_cell_t5_nbank_org\":\"11\",\"bftl_id_t3_nbank_num\":\"23\",\"bftl_cell_m12_nbank_passorg\":\"3\",\"bftl_id_t4_nbank_org\":\"12\",\"bftl_id_m9_nbank_passorg\":\"3\",\"bftl_cell_m6_nbank_passlendamt\":\"10\",\"bftl_id_t7_nbank_org\":\"13\",\"bftl_cell_t9_nbank_org\":\"11\",\"bftl_cell_t2_nbank_org\":\"9\",\"bftl_cell_eletail_org\":\"2\",\"bftl_cell_t0_nbank_num\":\"9\",\"bftl_id_t11_nbank_lendamt\":\"101\",\"bftl_cell_t7_nbank_num\":\"25\",\"bftl_id_t0_nbank_org\":\"4\",\"bftl_cell_m12_nbank_passnum\":\"9\",\"bftl_cell_t4_nbank_lendamt\":\"101\",\"bfscoreintegrated\":\"98.5\",\"bftl_cell_t6_nbank_lendamt\":\"101\",\"bftl_id_t4_nbank_num\":\"24\",\"bftl_id_t0_nbank_lendamt\":\"91\",\"bftl_cell_t0_nbank_reamt\":\"23\",\"bftl_cell_t1_nbank_reamt\":\"26\",\"bftl_id_t6_nbank_org\":\"12\",\"bftl_cell_t2_nbank_reamt\":\"37\",\"bftl_id_t5_nbank_num\":\"25\",\"bftl_cell_t1_nbank_lendamt\":\"101\",\"bftl_cell_t9_nbank_lendamt\":\"101\",\"bftl_id_t5_nbank_lendamt\":\"101\",\"bftl_cell_t3_nbank_org\":\"10\",\"bftl_cell_m6_nbank_passnum\":\"1\",\"bftl_cell_t6_nbank_num\":\"24\",\"bftl_id_t5_nbank_org\":\"12\",\"bftl_id_t9_nbank_reamt\":\"23\",\"bftl_id_m3_nbank_passnum\":\"1\",\"bftl_id_m9_nbank_passlendamt\":\"61\",\"bftl_id_t7_nbank_reamt\":\"40\",\"bftl_id_t8_nbank_reamt\":\"39\",\"bftl_cell_t4_nbank_org\":\"11\",\"bftl_id_eletail_lasttime\":\"2021-11-15\",\"bftl_id_t6_nbank_lendamt\":\"101\",\"bftl_id_t10_nbank_reamt\":\"19\",\"bftl_id_t11_nbank_reamt\":\"16\",\"bftl_id_t8_nbank_org\":\"13\",\"bftl_id_t2_nbank_num\":\"21\",\"bftl_cell_t10_nbank_lendamt\":\"101\",\"bftl_cell_t8_nbank_lendamt\":\"101\",\"bftl_cell_t1_nbank_org\":\"6\",\"bftl_cell_t11_nbank_org\":\"11\",\"bftl_cell_t5_nbank_num\":\"23\",\"bftl_cell_t11_nbank_reamt\":\"16\",\"bftl_cell_t10_nbank_reamt\":\"19\",\"bftl_cell_m9_nbank_passorg\":\"2\",\"bftl_id_t7_nbank_num\":\"26\",\"bftl_id_t10_nbank_org\":\"12\",\"bftl_id_t7_nbank_lendamt\":\"101\",\"bftl_cell_t8_nbank_num\":\"25\",\"bftl_id_eletail_org\":\"2\",\"bftl_id_t8_nbank_lendamt\":\"101\",\"bftl_cell_t7_nbank_lendamt\":\"101\"}}";




        Map<String,Map<String,Object>> map = JacksonUtil.parseObject(json,Map.class);

        System.out.println(map);

        return toEnvMap(map);
    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value);
        });
        return outMap;
    }

}
