package com.yinshu;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

public class YinShuTest {
    public static void main(String[] args) {
//接口地址
        String url = "https://insureca.insbrain.cn/api/riskcontrolplus/beetech/uwandclaim";
//应用账号
        String appID = "CPNMEC7GDUJF";
//密钥 签名私钥key
        String appKey = "Ep8UAe7AgEpul8Cn";
//接口对应的原始参数
        String data = "{\"requestId\":\"20230912135442771-8tCgbI-0if3j-0000\",\"projectId\":\"PMMDYF001\",\"insuranceComId\":\"Z0001\",\"insuranceTime\":\"2023-09-12 00:00:00\",\"acceptTime\":\"2023-09-12 00:00:00\",\"companyCode\":\"Z0001\",\"insuranceNoise\":\"Z0001\",\"sex\":\"女\",\"idType\":\"SFZ\",\"name\":\"王浩\",\"idCard\":\"441421198108185530\",\"idCardType\":\"0\",\"organizationId\":\"Z0001\",\"organizationName\":\"一蜂科技\",\"modelflag\":\"01\",\"serverId\":\"HRM001\",\"serverName\":\"风险评估\",\"authFileWay\":\"2\",\"authFile\":null,\"authFileUrl\":\"https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf\",\"authFileType\":\"pdf\",\"busNo\":\"20230912135442771\",\"authNumber\":null,\"busOrderId\":\"20230906110\"}";
//版本号
        String version = "2.0";
//唯一值 请求随机标识
        String noise = ""+ System.currentTimeMillis();
// 1.Base64加密data串  对接口参数加密
        data = Base64.encodeBase64String(data.getBytes(Charset.forName("UTF-8")));
        // 2.拼接请求参数
        StringBuilder str = new StringBuilder();
        str.append("appid=").append(appID);
        str.append("&data=").append(data);
        str.append("&noise=").append(noise);
        str.append("&key=").append(appKey);
        str.append("&version=").append(version);
        // 3.MD5加密 生成sign
        String sign = DigestUtils.md5Hex(str.toString().getBytes(Charset.forName("UTF-8"))).toUpperCase();
        // 4、最终请求串
        Map<String, String> map = new HashMap<>();
        map.put("appid", appID);
        map.put("data", data);
        map.put("noise", noise);
        map.put("sign", sign);
        map.put("version", version);
        try {
            HttpPost httpPost = new HttpPost(url);
            CloseableHttpClient client = HttpClients.createDefault();
            String respContent = null;
//5.请求参数转JOSN字符串
            final String param = new ObjectMapper().writeValueAsString(map);
            System.out.println(param);
            StringEntity entity = new StringEntity(param, "utf-8");
            entity.setContentEncoding("UTF-8");
            entity.setContentType("application/json");
            httpPost.setEntity(entity);
            HttpResponse resp = client.execute(httpPost);
            if (resp.getStatusLine().getStatusCode() == 200) {
                String rev = EntityUtils.toString(resp.getEntity());
                System.out.println("返回串--》" + rev);
                Map result = new ObjectMapper().readValue(rev, Map.class);

                String rdata = result.get("data").toString();
                String rnoise = result.get("noise").toString();
                //1、拼接返回验签参数
                StringBuilder str1 = new StringBuilder();
                str1.append("appid=").append(appID);
                str1.append("&data=").append(rdata);
                str1.append("&noise=").append(rnoise);
                str1.append("&key=").append(appKey);
                str1.append("&version=").append(version);
                // 2.MD5加密 生成sign
                String rmd5 = DigestUtils.md5Hex(str1.toString().getBytes(Charset.forName("UTF-8"))).toUpperCase();
                String rsign = result.get("sign").toString();
                System.out.println("验签-》" + (StringUtils.equals(rsign, rmd5)));
                String busData = new String(Base64.decodeBase64(result.get("data").toString()), "UTF-8");
                System.out.println("返回业务数据--》" + busData);
                Map busDataMap = new ObjectMapper().readValue(busData, Map.class);
                System.out.println("业务信息解密--》" + new String(Base64.decodeBase64(busDataMap.get("message").toString()), "UTF-8"));
            } else {
                System.out.println("请求失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

