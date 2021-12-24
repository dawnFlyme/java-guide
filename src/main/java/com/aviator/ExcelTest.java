package com.aviator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.aviator.expression.AviatorInit;
import com.aviator.model.BatchScoreData;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelTest {
    public static void main(String[] args) {


//        String name = "ci_v001002.av";
        String name = "life.av";
//        String name = "life_old.av";

        String av = FileUtil.
                readString("F:\\ALearn\\java-guide\\src\\main\\java\\com\\aviator\\" + name,
                        "utf-8");


        AviatorInit.Init();

        Map<String, Object> params = new HashMap<>();


        String  path = "C:\\Users\\Flyme\\Desktop\\life001001.xlsx";

        ExcelReader reader = ExcelUtil.getReader(new File(path));
        List<BatchScoreData> items = reader.readAll(BatchScoreData.class);


        List<String> list = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            BatchScoreData batchScoreData = items.get(i);
            Double[] yibao = {batchScoreData.getYibao()};
            Double[] jindou = {batchScoreData.getJindou1(), batchScoreData.getJindou2()};
            Double[] haisheng = {batchScoreData.getHaisheng1(), batchScoreData.getHaisheng2()};
            Double[] yikang = {batchScoreData.getYikang1(), batchScoreData.getYikang2()};
            Double[] br = {batchScoreData.getBairong1(), batchScoreData.getBairong2()};
            Double[] age = {Double.valueOf(batchScoreData.getAge())};
            params.put("yibao", yibao);
            params.put("age", age);
            params.put("yikang", yikang);
            params.put("jindou", jindou);
            params.put("bairong", br);
            params.put("haisheng", haisheng);
            Expression compile1 = AviatorEvaluator.compile(av);
            Object execute1 = compile1.execute(params);
            list.add("age:"+batchScoreData.getAge()+ "-------" + execute1);

        }

        list.stream().forEach(System.err::println);

    }
}
