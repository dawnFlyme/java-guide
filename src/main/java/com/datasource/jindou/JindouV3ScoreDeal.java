package com.datasource.jindou;

import cn.hutool.core.util.RandomUtil;
import com.datasource.DsUnifiedDetail;
import com.datasource.leyue.DataDTO;
import com.datasource.util.DsDetailDealUtil;
import com.datasource.util.IcdCodeAndScoreConvertUtils;
import com.util.JacksonUtil;
import org.apache.commons.lang3.StringUtils;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JindouV3ScoreDeal {


    private static List<DsUnifiedDetail> buildDsUnifiedDetail(List<DataV3> dataDTOS) {
        List<DsUnifiedDetail> unifiedDetailList = new ArrayList<>();
        dataDTOS.forEach(s -> {
            DsUnifiedDetail dsUnifiedDetail = new DsUnifiedDetail();

            final String icdScore = IcdCodeAndScoreConvertUtils.getIcdScoreByCode(s.getIcd());
            dsUnifiedDetail.setClinicDate(s.getIndate());
            dsUnifiedDetail.setMedicalType(s.getVtype());
            dsUnifiedDetail.setDischDate(s.getSdate());
            dsUnifiedDetail.setDiagnosticName(s.getIcdname());
            dsUnifiedDetail.setDiagnosticCode(s.getIcd());
            dsUnifiedDetail.setDiagnosticScore(icdScore);
            dsUnifiedDetail.setHospitalName(s.getName());
            dsUnifiedDetail.setCost(s.getFee());
            unifiedDetailList.add(dsUnifiedDetail);
        });

        return unifiedDetailList;
    }


    public static void main(String[] args) {


        String str = "[\n" +
                "    {\n" +
                "        \"clinicDate\": \"2021-08-29\",\n" +
                "        \"dischDate\": \"2021-08-30\",\n" +
                "        \"medicalType\": \"住院\",\n" +
                "        \"diagnosticName\": \"肠的其他疾病\",\n" +
                "        \"diagnosticCode\": \"K63\",\n" +
                "        \"diagnosticScore\": \"45.009\",\n" +
                "        \"hospitalName\": \"南通大学附属医院\",\n" +
                "        \"hospitalCode\": null,\n" +
                "        \"cost\": 2485.95\n" +
                "    },\n" +
                "    {\n" +
                "        \"clinicDate\": \"2021-07-28\",\n" +
                "        \"dischDate\": \"2021-08-01\",\n" +
                "        \"medicalType\": \"住院\",\n" +
                "        \"diagnosticName\": \"神经系统的结核\",\n" +
                "        \"diagnosticCode\": \"A17\",\n" +
                "        \"diagnosticScore\": \"49.013\",\n" +
                "        \"hospitalName\": \"南通大学附属医院\",\n" +
                "        \"hospitalCode\": null,\n" +
                "        \"cost\": 9325.73\n" +
                "    }\n" +
                "]";


        List<DataV3> yiLianZhongScores = JacksonUtil.parseList(str, DataV3.class);


        final List<DsUnifiedDetail> unifiedDetailList = JacksonUtil.parseList(str, DsUnifiedDetail.class) ;//buildDsUnifiedDetail(yiLianZhongScores);


        System.out.println(JacksonUtil.toJsonStr(unifiedDetailList));

        final DsDetailDealUtil.DsV3UnifiedRuleParam unifiedRuleParam = DsDetailDealUtil.buildUnifiedRuleParam(unifiedDetailList);


        System.out.println(JacksonUtil.toJsonStr(unifiedRuleParam));
        System.out.println(JacksonUtil.parseObject(unifiedRuleParam,Map.class));


     }


}