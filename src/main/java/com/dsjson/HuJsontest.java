package com.dsjson;

import cn.hutool.json.JSONUtil;
import com.beetech.model.EntityBase;
import com.beetech.model.ScoreInfo;
import com.beetech.util.ModelScoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.util.JacksonUtil;

import java.util.List;


public class HuJsontest {
    public static void main(String[] args) throws JsonProcessingException {


        String sd = "{\"records\":[{\"medical_type\":\"3\",\"disease_info\":[{\"disease_code\":\"A00.100\",\"disease_name\":\"霍乱，由于O1群霍乱弧菌，埃尔托生物型所致\"},{\"disease_code\":\"A01.100\",\"disease_name\":\"副伤寒甲\"}],\"in_time\":\"2020-05-01\",\"out_time\":\"2020-06-20\",\"org_name\":\"宜昌第一医院\",\"fee\":5000},{\"medical_type\":\"10\",\"disease_info\":[{\"disease_code\":\"J44.900\",\"disease_name\":\"慢性阻塞性肺病\"},{\"disease_code\":\"J44.805\",\"disease_name\":\"慢性细支气管炎\"}],\"in_time\":\"2021-05-01\",\"out_time\":\"2021-07-20\",\"org_name\":\"宜昌市第二医院\",\"fee\":10000}]}";


        final EntityBase entityBase = JSONUtil.toBean(sd, EntityBase.class);

        System.out.println(JacksonUtil.toJsonStr(
                entityBase
        ));

        final List<ScoreInfo> modelScore = ModelScoreUtil.getModelScore(entityBase);

        System.out.println(modelScore);

    }

}
