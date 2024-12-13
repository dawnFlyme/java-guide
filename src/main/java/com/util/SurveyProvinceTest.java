package com.util;

import cn.hutool.poi.excel.ExcelUtil;
import lombok.Data;

import java.text.Collator;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SurveyProvinceTest {
    public static void main(String[] args) {
        final List<AreaModel> areaModels = ExcelUtil.getReader("C:\\Users\\Administrator\\Desktop\\Citylist_v2.xlsx").readAll(AreaModel.class);
        
        //按省份分组
        final Map<String, List<AreaModel>> collect = areaModels.stream().collect(Collectors.groupingBy(AreaModel::getProvince));
        Comparator cmp = Collator.getInstance(java.util.Locale.CHINA);

        final List<String> collect1 = (List<String>) collect.keySet().stream().sorted(cmp).collect(Collectors.toList());


        for (int i = 0; i < collect1.size(); i++) {
            final String key = collect1.get(i);


            final List<AreaModel> areas = collect.get(key);

            final List<AreaModel> collect2 = (List<AreaModel>) areas.stream().sorted(Comparator.comparing(AreaModel::getCity,cmp)).collect(Collectors.toList());

            if (collect2.size() == 1){
                for (int j = 0; j < collect2.size(); j++) {
                    final AreaModel areaModel = collect2.get(j);
                    System.out.println((i+1)+"_C"+(j+1) +"  "+  areaModel.getCity()+"  "+areaModel.getLevel());
                }
            }

        }
    }


    @Data
    public static  class  AreaModel{
        private String provinceCode;
        private String province;
        private String cityCode;
        private String city;
        private String level;
    }

}
