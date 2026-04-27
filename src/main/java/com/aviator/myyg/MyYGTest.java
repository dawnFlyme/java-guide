package com.aviator.myyg;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.util.JacksonUtil;

import java.util.Map;

import static com.aviator.V008001.V008001_Test.toEnvMap;

public class MyYGTest {


    public static void main(String[] args) {

        String avPath =  "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/djbx_life_v008001_v1.av";


        AviatorInit.Init();

        Expression compile1 = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));

        String path= "/Users/xiaofei.zhang/Downloads/log_api_call_202604232138.json";


        String json = FileUtil.readString(path, "utf-8");

        JSONArray objects = JSONUtil.parseArray(json);

        for (int i = 0; i < objects.size(); i++) {
            JSONObject jsonObject = objects.getJSONObject(i);

            String dsParamInput = jsonObject.getStr("ds_param_input");

            Map output = JacksonUtil.parseObject(dsParamInput, Map.class);

            Map map = (Map) output.get("medicalSummary");
            System.out.println(map.get("DsDetail"));

            Object execute1 = compile1.execute(toEnvMap(output));

            System.out.println(JacksonUtil.toJsonStr(execute1));

            jsonObject.putOpt("medicalSummary",JacksonUtil.toJsonStr(map.get("DsDetail")));

            jsonObject.remove("ds_param_input");
            jsonObject.putAll(JacksonUtil.parseObject(execute1, Map.class));
        }

        ExcelWriter writer = ExcelUtil.getWriter("/Users/xiaofei.zhang/Downloads/log_api_call_202604232138_out.xlsx");
        writer.write(objects);
        writer.close();

    }
}
