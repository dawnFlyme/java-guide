package com.qixiangyun;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.google.common.collect.Maps;
import com.util.JacksonUtil;
import org.apache.logging.log4j.util.Base64Util;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class QiXiangYunSigTest {

    public static void main(String[] args) {

        String body="{\"customReqId\":\"100027574d40daa2fd3f4c6e96242ec246d80e6a\",\"cyList\":[{\"fpdm\":\"36060225\",\"fphm\":\"0069562345\",\"kprq\":\"2025-01-26\",\"je\":\"15745.91\",\"jym\":\"7b40bf\"}]}";

        System.out.println(body);
        System.out.println(SecureUtil.md5(body));

        String req_date = "1744355669302";


        String access_token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJbLTEsLTEsLTEsMTAwLFwiXCIsMTAwMDI3NTcsbnVsbCxcIlwiLC0xLG51bGxdIiwiZXhwIjoxNzQ1NjQwMDcxLCJpYXQiOjE3NDQzNDQwNzF9.K4y-4hod8HSP70RZsoqlZ7TuNz7mqpwGdE8cFheF5WAGpVrNS7ET4kJvPd8Fb5_eM1on_K7KjObtWwimN8kY6Q";
        String AppSecret = "52HV16N86Y345SCA28PTJB88F4F445MJ9B2278SU59352172";
        String ss = "POST" + "_" + SecureUtil.md5(body) + "_" + req_date + "_" + access_token + "_" + AppSecret;

        System.out.println(ss);
        System.out.println("POST MD5 Sign:"+SecureUtil.md5(ss));
        String req_sign = "API-SV1:10002757:"+ Base64.encode(SecureUtil.md5(ss));
        System.out.println(req_sign);
    }
}
