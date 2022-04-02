package com.productname;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DealProduct {
    public static void main(String[] args) {


        JSONObject json = JSONUtil.readJSONObject(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\productname\\product.json"), StandardCharsets.UTF_8);

        JSONArray jsonArray = json.getJSONArray("data");


        Set<Map<String, String>>  productSet = new HashSet<>();

        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject data = jsonArray.getJSONObject(i);
            String request = data.getStr("request");
            Map<String, String> product = Arrays.stream(request.split(";")).filter(r -> r.contains("product"))
                    .collect(Collectors.toMap(r -> r.split("=")[0], r -> r.split("=")[1]));

            String productCode = product.get("productCode");
            String productName = product.get("productName");


            if (StrUtil.isNotBlank(productName) && !"bee0001".equals(productCode)){
                Map<String, String> map = new HashMap<>();
                map.put("companyName",data.getStr("company_name"));
                map.put("productCode",productCode);
                map.put("productName",productName);
                productSet.add(map);
            }

        }
        System.out.println(JacksonUtil.toJsonStrWithFormat(productSet));

    }
}
