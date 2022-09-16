package com.solemres;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.util.JacksonUtil;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SolemTest {
    public static void main(String[] args) {


        String str = "{\"Loading\":{\"life\":0.0,\"ci\":0.0,\"accidentaldeath\":99999,\"medexhosp\":99999,\"medexnonhosp\":99999},\"Details\":{\"VitaeImpairment\":{\"enum\":[{\"Build-bmi\":[\"(体重指数)\",25.34]},{\"BloodPressure-sbp\":[\"(收缩压)\",[140.0]]},{\"BloodPressure-dbp\":[\"(舒张压)\",[90.0]]},{\"BloodLipid-trigly\":[\"(甘油三酯)\",[[2.35],[0.3,2.3]]]}],\"Loading\":{\"life\":0.0,\"ci\":0.0,\"accidentaldeath\":99999,\"medexhosp\":99999,\"medexnonhosp\":99999}},\"Pass\":{\"enum\":[{\"BloodNormal-HCT\":[\"(红细胞压积)\",[[52.0],[40.0,50.0]]]},{\"BloodNormal-MXD\":[\"(中间细胞百分比)\",[[10.3],[3.0,10.0]]]}],\"Loading\":{\"life\":0,\"ci\":0,\"accidentaldeath\":0,\"medexhosp\":0,\"medexnonhosp\":0}},\"LiverImpairment\":{\"enum\":[{\"AntibodySpecial-HBsAb\":[\"(乙肝病毒表面抗体)\",[\"阳性\",null]]}],\"Loading\":{\"life\":0,\"ci\":0,\"accidentaldeath\":0,\"medexhosp\":0,\"medexnonhosp\":0}}}}";


        final SolemEngineResultDto solemEngineResultDto = JacksonUtil.parseObject(str, SolemEngineResultDto.class);


        System.out.println(buildRemoteSolemExceptionIndicator(solemEngineResultDto));

    }

    private static String buildRemoteSolemExceptionIndicator(SolemEngineResultDto resultDto) {
        final Map<String, Object> details = resultDto.getDetails();
        JSONArray exceptionArray = new JSONArray();
        for (String fKey : details.keySet()) {
            final Map<String, Object> exceptionMap = (Map<String, Object>) details.get(fKey);

            //加点值
            final Map<String, Object> loading = (Map<String, Object>) exceptionMap.get("Loading");


            final List<Map<String, Object>> enums = (List<Map<String, Object>>) exceptionMap.get("enum");
            for (Map<String, Object> anEnum : enums) {
                final Collection<Object> values = anEnum.values();
                for (Object value : values) {
                    List vList = (List) value;
                    String indicatorName;
                    String indicatorReason;

                    //正常情况下索引0 指标名 1异常值
                    if (vList.size() == 2){
                        indicatorName = (String) vList.get(0);
                        Object exceptionVal =  vList.get(1);
                        if (exceptionVal instanceof List){
                            List list = (List)exceptionVal;
                            list.remove(null);
                            indicatorReason =   list.toString();
                        }else {
                            indicatorReason = String.valueOf(exceptionVal);
                        }
                    }else{
                        indicatorName = vList.stream().filter(v -> (v instanceof String || v instanceof Double)).map(v -> {
                            String strV = String.valueOf(v);
                            return strV.replaceAll("\\(", "").replaceAll("\\)", "");
                        }).collect(Collectors.joining("-")).toString().replaceAll("\n", "");

                        indicatorReason = vList.stream().filter(v -> v instanceof List).map(v -> {
                            if (v instanceof List){
                                List reasons = (List) v;
                                reasons.remove(null);
                                return reasons.toString();
                            }else {
                                return String.valueOf(v);
                            }
                        }).collect(Collectors.joining("-")).toString();
                    }

                    //如果indicatorName 包含 - 截取前部分为指标名 后部分为异常名称
                    if (StrUtil.isBlank(indicatorReason) && indicatorName.contains("-")) {
                        final int index = indicatorName.indexOf("-");
                        indicatorReason = StrUtil.subSuf(indicatorName, index + 1);
                        indicatorName = StrUtil.subPre(indicatorName, index);
                    }

                    JSONObject exceptionJson = new JSONObject();
                    exceptionJson.putOpt("firstCategory", fKey);
                    exceptionJson.putOpt("name", indicatorName);
                    exceptionJson.putOpt("value", indicatorReason);
                    exceptionJson.putOpt("loading", loading);
                    exceptionArray.add(exceptionJson);
                }
            }
        }

        return exceptionArray.toString();
    }

}
