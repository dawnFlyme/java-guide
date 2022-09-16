package com.aviator.CL001001;

import cn.hutool.core.io.FileUtil;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class TestCl {
    public static void main(String[] args) {

        String name = "cl_v001002.av";

        String av = FileUtil.
                readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\CL001001\\" + name,
                        "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();


        String json = "{\n" +
                "    \"lingtu\": null,\n" +
                "    \"leyue\": null,\n" +
                "    \"quyi\": null,\n" +
                "    \"jindou_v2\": {\n" +
                "        \"icdScore\": \"||||\",\n" +
                "        \"hospitalScore\": \"\",\n" +
                "        \"frequencyScore\": \"0/0/0/0/0\",\n" +
                "        \"costScore\": \"0.0/0.0/0.0/0.0/0.0\"\n" +
                "    },\n" +
                "    \"haisheng_v2\": null,\n" +
                "    \"baihang_alpha\": {\n" +
                "        \"daysLatestApprvQuery\": -1,\n" +
                "        \"queryCnt90\": -1,\n" +
                "        \"apprvQueryCnt270\": -1,\n" +
                "        \"xdgsQueryCnt90\": -1,\n" +
                "        \"jrgsQueryCnt270\": -1,\n" +
                "        \"queryOrgCnt270\": -1,\n" +
                "        \"lendAcctCntHis\": -1,\n" +
                "        \"lendAcctCnt180\": -1,\n" +
                "        \"lendOrgCnt180\": -1,\n" +
                "        \"qtjgLendAcctCntHis\": -1,\n" +
                "        \"lendAvgAmt90\": -1,\n" +
                "        \"xdgsLendSumAmt1080\": -1,\n" +
                "        \"jrgsLendSumAmt270\": -1,\n" +
                "        \"revolvLendAcctCntHis\": -1,\n" +
                "        \"noClosedLendAcctCnt\": -1,\n" +
                "        \"normLendSumAmt\": -1,\n" +
                "        \"normLendSumBal\": -1,\n" +
                "        \"paidLendGoodToBadCnt1080\": -1,\n" +
                "        \"daysLatestOverdue30Lend\": -1,\n" +
                "        \"bhGscore21\": -1,\n" +
                "        \"bhGscore23\": -1,\n" +
                "        \"bhGscore25\": -1,\n" +
                "        \"apprvQueryCnt360\": \"-1\",\n" +
                "        \"paidLendStatusCnt180\": \"-1\",\n" +
                "        \"normLendBalAmtRatio\": \"-1\",\n" +
                "        \"lendMinTerm270\": \"-1\",\n" +
                "        \"apprvQueryRatio360\": \"-1\",\n" +
                "        \"lendMinTerm90\": \"-1\",\n" +
                "        \"daysLatestOverdueLend\": \"-1\",\n" +
                "        \"paidLendSumRealPayAmt90\": \"-1\",\n" +
                "        \"queryOrgCnt540\": \"-1\",\n" +
                "        \"paidLendStatusCnt540\": \"-1\",\n" +
                "        \"paidLendGoodToBadRatio1080\": \"-1\",\n" +
                "        \"paidLendSumTargetPayAmt90\": \"-1\",\n" +
                "        \"paidLendStatusCnt90\": \"-1\",\n" +
                "        \"lendMaxTerm90\": \"-1\",\n" +
                "        \"realRate10Cnt90\": \"-1\",\n" +
                "        \"paidLendStatusCnt1080\": \"-1\",\n" +
                "        \"paidLendMaxTargetPayAmt180\": \"-1\",\n" +
                "        \"queryOrgTypeCnt720\": \"-1\",\n" +
                "        \"paidLendAcctCnt90\": \"-1\",\n" +
                "        \"paidLendSumBal90\": \"-1\",\n" +
                "        \"idProvince\": \"-1\",\n" +
                "        \"paidLendMaxBal90\": \"-1\",\n" +
                "        \"jrgsQueryCnt540\": \"-1\",\n" +
                "        \"queryCnt360\": \"-1\",\n" +
                "        \"lendMinTerm30\": \"-1\",\n" +
                "        \"lendAcctCnt180RatioNoClosed\": \"-1\",\n" +
                "        \"gender\": \"-1\",\n" +
                "        \"custSegment\": \"-1\",\n" +
                "        \"xdgsQueryCnt540\": \"-1\",\n" +
                "        \"noClosedLendMinRestTerm360\": \"-1\",\n" +
                "        \"lendAvgTerm1080\": \"-1\",\n" +
                "        \"queryOrgCnt360\": \"-1\",\n" +
                "        \"realRate10CntRatio180\": \"-1\",\n" +
                "        \"paidLendSumRatioMaxBal90\": \"-1\",\n" +
                "        \"queryOrgCnt90\": \"-1\",\n" +
                "        \"jrgsLendAcctCnt720\": \"-1\",\n" +
                "        \"daysOldestOverdueOpenLend\": \"-1\",\n" +
                "        \"paidLendDlq1AcctCnt90\": \"-1\",\n" +
                "        \"paidLendRealPayCnt270\": \"-1\",\n" +
                "        \"paidLendDlq1AccRatio90\": \"-1\",\n" +
                "        \"paidLendStatusCnt270\": \"-1\",\n" +
                "        \"daysOldestApprvQuery\": \"-1\",\n" +
                "        \"paidLendRealRatioTargetAmt90\": \"-1\",\n" +
                "        \"realRate10Cnt180\": \"-1\",\n" +
                "        \"paidLendRealRatioStatus270\": \"-1\",\n" +
                "        \"noClosedlendMaxRestTerm\": \"-1\",\n" +
                "        \"lendAvgTerm90\": \"-1\",\n" +
                "        \"paidLendDlq1SumBal90\": \"-1\",\n" +
                "        \"realRate10CntRatio90\": \"-1\",\n" +
                "        \"noClosedLendMaxRestTerm30\": \"-1\",\n" +
                "        \"age\": \"-1\"\n" +
                "    },\n" +
                "    \"baihang\": {\n" +
                "        \"person_credit_indices\": -1,\n" +
                "        \"person_cheat_indices\": -1,\n" +
                "        \"loan_active_indices\": -1,\n" +
                "        \"break_active_indices\": -1,\n" +
                "        \"gang_credit_label\": -1,\n" +
                "        \"gang_cheat_indices\": -1,\n" +
                "        \"gang_active_indices\": -1,\n" +
                "        \"gang_scale_indices\": -1,\n" +
                "        \"cheat_name_hit\": \"N\",\n" +
                "        \"risk_score\": -1\n" +
                "    },\n" +
                "    \"bairong_v2\": {\n" +
                "        \"bfscoreintegrated\": \"0\"\n" +
                "    },\n" +
                "    \"yikang_v2\": {\n" +
                "        \"icdScore\": \"0.0|0.0|0.0|0.0|0.0\",\n" +
                "        \"frequencyScore\": \"0/0/0/0/0\",\n" +
                "        \"hospitalScore\": \"\",\n" +
                "        \"costScore\": \"0/0/0/0/0\"\n" +
                "    }\n" +
                "}";


        Map map = JacksonUtil.parseObject(json, Map.class);


        Expression compile1 = AviatorEvaluator.compile(av);


        Object execute1 = compile1.execute(map);


        TkeClaimScore tkeClaimScore = JacksonUtil.parseObject(execute1, TkeClaimScore.class);

        System.out.println(tkeClaimScore);

    }
}
