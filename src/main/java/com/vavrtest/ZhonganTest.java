package com.vavrtest;

import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.aspose.pdf.Id;
import com.util.JacksonUtil;

import java.util.LinkedHashMap;
import java.util.Map;

public class ZhonganTest {
    public static void main(String[] args) {

        System.out.println(IdUtil.fastSimpleUUID());
        System.out.println(IdUtil.fastSimpleUUID());

        String aesKey = "UePjBg1PQJ944nSsk3NOY1s882VDe63V";
        String secretKey = "tqTzOeRjzeSktGp5PWYd2U2se48HJALw";

        String request = "{\"info\":{\"healthInfo\":[{\"clinicDate\":\"2022-04-30\",\"cost\":\"0.0\",\"dischDate\":\"2022-04-30\",\"hospitalName\":\"厦门市第五医院\",\"icdName\":\"结膜炎\",\"medicalType\":\"门诊\"},{\"clinicDate\":\"2022-05-29\",\"cost\":\"0.0\",\"dischDate\":\"2022-05-29\",\"hospitalName\":\"厦门市第五医院\",\"icdName\":\"肺部阴影\",\"medicalType\":\"门诊\"},{\"clinicDate\":\"2022-06-13\",\"cost\":\"0.0\",\"dischDate\":\"2022-06-13\",\"hospitalName\":\"厦门市第五医院\",\"icdName\":\"不寐病\",\"medicalType\":\"门诊\"}]},\"reqSerialNo\":\"19be63f848b14d1596e35843b15bfbd8\",\"serialNo\":\"20250320180918868-T6BpAe-iJ87X-6517\",\"status\":0,\"timestamp\":1742539188}";

        Long timestamp = 1742539188L;

        System.out.println("jackson 字符串------");
        String digest = makeDigest(JacksonUtil.parseObject(request,Map.class), timestamp.toString(), secretKey);

        System.out.println(digest);

        System.out.println("fastjson 字符串------");
        System.out.println(makeDigest(JSONObject.parseObject(request, Map.class), timestamp.toString(), secretKey));


    }

    public static String makeDigest(Map<String, Object> paramMap,
                                    String timestamp,
                                    String secret) {
        String sortValue = paramMap.entrySet().stream()
                .filter(e -> !e.getKey().equals("timestamp")
                        && !e.getKey().equals("digest")
                        && e.getValue() != null
                        && !"".equals(e.getValue())
                        && !"null".equals(e.getValue()))
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .reduce("", (a, b) -> a + b.toString() + "_") + timestamp + "_" + secret;

        System.out.println(sortValue);

        return
                org.apache.commons.codec.digest.DigestUtils.md5Hex(sortValue).toUpperCase();
    }
}
