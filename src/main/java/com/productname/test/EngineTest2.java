package com.productname.test;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class EngineTest2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("中意人寿", "test", "A001001");


        System.out.println(company.getAppId());

        String Url = CompanyData.getUrl(company, "real_test");



        JSONObject jsonObject=  new JSONObject();


        String json = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/productname/TkEngineParam.txt", StandardCharsets.UTF_8);
//
        jsonObject.putOpt("reportName","test"+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        jsonObject.putOpt("reportContent",json);
        jsonObject.putOpt("timestamp",""+System.currentTimeMillis());
        jsonObject.putOpt("digest","");


        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank(String.valueOf(jsonObject.get(key))) && !"timestamp".equals(key) && !"reportContent".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder);
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


    }


}
