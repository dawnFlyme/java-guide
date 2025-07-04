package com.aviator.V007001;

import cn.hutool.core.io.FileUtil;
import com.aviator.V003002.TkeScoreInfo;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.Map;

public class OCHV007001_Test {
    public static void main(String[] args) {


        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V007001/o_ch_v007001.av";


        AviatorInit.Init();


        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        Map<String, Map<String, Object>> insuredMap = new HashMap<>();



        String syr ="{\"yinshu_v3\":{\"DsDetail\":[{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"C53.900\",\"diagnosticName\":\"宫颈恶性肿瘤\",\"diagnosticScore\":\"95.004\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"\",\"diagnosticName\":\"免疫缺陷\",\"diagnosticScore\":\"72.006\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"D68.500\",\"diagnosticName\":\"原发性血栓形成倾向\",\"diagnosticScore\":\"76.003\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"N73.902\",\"diagnosticName\":\"女性盆腔炎\",\"diagnosticScore\":\"60.021\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"G47.900\",\"diagnosticName\":\"睡眠障碍\",\"diagnosticScore\":\"74.005\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"K59.101\",\"diagnosticName\":\"肠道菌群失调\",\"diagnosticScore\":\"45.005\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"R11.x02\",\"diagnosticName\":\"恶心\",\"diagnosticScore\":\"30.011\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"R52.900\",\"diagnosticName\":\"疼痛\",\"diagnosticScore\":\"30.048\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"E77.801\",\"diagnosticName\":\"低蛋白血症\",\"diagnosticScore\":\"70.008\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"E46.x00x003\",\"diagnosticName\":\"营养不良\",\"diagnosticScore\":\"59.007\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"E87.800x011\",\"diagnosticName\":\"电解质紊乱\",\"diagnosticScore\":\"70.016\"},{\"cost\":40349.43,\"dischDate\":\"2024-05-14\",\"clinicDate\":\"2024-05-06\",\"medicalType\":\"住院\",\"hospitalName\":\"四川省肿瘤医院\",\"diagnosticCode\":\"R05.x00\",\"diagnosticName\":\"咳嗽\",\"diagnosticScore\":\"30.006\"}],\"hospitalIcd\":\"C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00|C53.900/D84.900/D68.500/N73.902/G47.900/K59.101/R11.x02/R52.900/E77.801/E46.x00x003/E87.800x011/R05.x00\",\"outpatientIcd\":\"|||||||||\",\"hospitalIcdScore\":\"95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006|95.004/72.006/76.003/60.021/74.005/45.005/30.011/30.048/70.008/59.007/70.016/30.006\",\"hospitalCostScore\":\"40349.43/40349.43/40349.43/40349.43/40349.43/40349.43/40349.43/40349.43/40349.43/40349.43\",\"outpatientIcdScore\":\"|||||||||\",\"outpatientCostScore\":\"0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0/0.0\",\"hospitalHospitalScore\":\"四川省肿瘤医院\",\"hospitalFrequencyScore\":\"1/1/1/1/1/1/1/1/1/1\",\"outpatientHospitalScore\":\"\",\"outpatientFrequencyScore\":\"0/0/0/0/0/0/0/0/0/0\"}}";
        insuredMap  = JacksonUtil.parseObject(syr,Map.class);


        System.out.println(JacksonUtil.toJsonStrWithFormat(insuredMap));


        Object execute1 = compile1.execute(toEnvMap(insuredMap));


        final TkeScoreInfo tkeScoreInfo = JacksonUtil.parseObject(execute1, TkeScoreInfo.class);

        System.out.println(execute1);
        System.out.println(tkeScoreInfo);

    }

    public static Map<String, Object> toEnvMap(Map<String, Map<String, Object>> inMap) {
        Map<String, Object> outMap = new HashMap<>();
        inMap.forEach((key, value) -> {
            outMap.put(key, value.isEmpty() ? null : value);
        });
        return outMap;
    }


}
