package com.aviator.V008001;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.aviator.expression.AviatorInit;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.Expression;
import com.taiping.MedexDetailUtil;
import com.util.JacksonUtil;

import java.util.Collections;
import java.util.Map;

import static com.aviator.V008001.V008001_Test.toEnvMap;

public class RejectDataAnalysis {
    public static void main(String[] args) {
        String avPath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/aviator/V008001/lt_v008002_detail.av";
        AviatorInit.Init();
        Expression compile = AviatorEvaluator.compile(FileUtil.readUtf8String(avPath));


        //json path
        String excelPath = "/Users/xiaofei.zhang/Downloads/log_api_call_202604281413.xlsx";
        String jsonPath= "/Users/xiaofei.zhang/Downloads/log_api_call_202604281413.json";

        String json = FileUtil.readUtf8String(jsonPath);
        JSONObject data = JSONUtil.parseObj(json);
        JSONArray rejectData = data.getJSONArray("data");

        for (int i = 0; i < rejectData.size(); i++) {
            JSONObject jsonData = rejectData.getJSONObject(i);

            String dsParamInput = jsonData.getStr("ds_param_input");
            Map output = JacksonUtil.parseObject(dsParamInput, Map.class);

            if (!output.containsKey("medicalSummary")){
                output = MedexDetailUtil.flatMedexRuleParam(output);
            }

            Map map = Collections.emptyMap();
            try {

                 map = (Map) output.get("medicalSummary");
                System.out.println(map.get("DsDetail"));

            }catch (Exception e){
                System.out.println(map);
                System.err.println("Exception:"+e);
            }

            jsonData.putOpt("medicalSummary",JacksonUtil.toJsonStr(map.get("DsDetail")));

            Object execute1 = compile.execute(toEnvMap(output));
            jsonData.putAll(JacksonUtil.parseObject(execute1, Map.class));
            jsonData.remove("ds_param_input");
        }

        ExcelWriter writer = ExcelUtil.getWriter(excelPath);
        writer.write(rejectData);
        writer.close();

    }
}
