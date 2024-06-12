package com.productname.test;

import cn.hutool.core.lang.Console;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.encrypt.AesUtils;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TkeAsyncResTest {
    public static void main(String[] args) {

        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("蚂蚁保", "prod", "CL006001");

        JSONObject jsonObject = new JSONObject(true);

        jsonObject.putOpt("idMd5", "241f1a72d2453a208ca57febcfe1cf53");
        jsonObject.putOpt("serialNo", "20240516164956494-aN3uQj-ISZkK-0087");
        jsonObject.putOpt("timestamp", System.currentTimeMillis());

        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (jsonObject.get(key) != null && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);


//        String domain = "http://localhost:9095";
//        String domain = "http://localhost:19095";
//        String domain = "https://test.bee-tech.cn";
        String domain = "https://open.bee-tech.cn";

        String url = domain + "/api/v1/risk/TKE/appid/" + company.getAppId() + "/resultQuery";

        System.out.println(jsonObject);

        String result = HttpRequest.post(url)
                .body(jsonObject.toString())//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();

        Console.log(result);

    }
}
