package com.province;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import lombok.Data;
import org.bouncycastle.math.raw.Mod;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ReadCit {

    public static void main(String[] args) {

        final ExcelReader reader = ExcelUtil.getReader("E:\\ALearn\\java-guide\\src\\main\\java\\com\\province\\市级代码.xlsx");


        final List<Model> models = reader.readAll(Model.class);

        System.out.println(models);


        List<Integer> province = Lists.newArrayList(
                11,
                12,
                13,
                14,
                15,
                21,
                22,
                23,
                31,
                32,
                33,
                34,
                35,
                36,
                37,
                41,
                42,
                43,
                44,
                45,
                46,
                50,
                51,
                52,
                53,
                54,
                61,
                62,
                63,
                64,
                65,
                71,
                81,
                82,
                91);


        JSONObject jsonObject = new JSONObject(true);

        for (Integer integer : province) {

            final String pString = "" + integer;

            List<JSONObject> collect = models.stream().filter(x -> x.getCode().startsWith(pString)).map(x -> {
                final String code = x.getCode();
                final String city = x.getCity();
                JSONObject data = new JSONObject();
                if (StrUtil.isNotBlank(x.getCity())) {
                        data.putOpt("name", city);
                        data.putOpt("code", code);

                }else{

                        data.putOpt("name", x.getProvince());
                        data.putOpt("code", code);

                }


                return data;
            }).collect(Collectors.toList());


            final int size = collect.size();

            if (size > 1){
                collect = collect.stream().filter(x -> !x.getStr("code").equals(pString+"00")).collect(Collectors.toList());
            }

            jsonObject.putOpt(pString, collect);




        }

        System.out.println(jsonObject);



    }


    @Data
    public static class Model {
        private String province;
        private String city;
        private String code;

    }

}
