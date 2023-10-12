package com.tkedetail;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;

import java.util.Arrays;
import java.util.Optional;

public class DealDetail {
    public static void main(String[] args) {
        String request = "birthday=1958/07/30;insureProvince=31;sex=1;nameMd5=60c87cfba09d902c09f271c87b70cce5;digest=EEECFAEE5CC6EB32670F5B7682FEEF8A;socialIdentity=0;timestamp=1662146364115;reqSerialNo=210028406188;occupationName=中国共产主义青年团负责人;OSSAccessKeyId=LTAI5tEq94V2Bzj1pWi71NBa;Signature=rt06rs6HeU%2FAWdBC0hyYTBHjs2s%3D;nameAes=QLu7Oaa+S7Fl+Pdb15npzQ==;insurePolicy=;channelName=专业保险中介;insureCity=;productCode=00011;payYearsLimit=6;idAes=lCBF+/F7+ndUxyIhtGvlLl5UZPNjTdzE8jLtXmagvJ0=;phoneAes=p2LLZIkObFxblwmeQ2Wapg==;aesVersion=v1;phoneMd5=d41d8cd98f00b204e9800998ecf8427e;securityYearsLimit=9;occupationGrade=1;effectiveTime=;productName=长城司马\n" +
                "台终身寿险（互联网专属）;channel=6;idMd5=75426079fe3caa4bb5ea313bc89075d6";


        String response = "status=0;serialNo=20220830164804094-HmPsl3-XVo6I-1938;reqSerialNo=0;timestamp=1661849285;error=null;info={TKE1022={status=0, riskScore=5.0}}";

        JSONObject data = dealLogAccessDetail(response);


        System.out.println(data.toStringPretty());


        System.out.println(Optional.ofNullable(null).orElse("123"));

    }

    private static JSONObject dealLogAccessDetail(String str) {
        JSONObject data = new JSONObject(true);
        Arrays.stream(str.split(";")).forEach(row -> {
            final int eqStrIndex = StrUtil.indexOf(row, '=');
            String key = StrUtil.sub(row, 0, eqStrIndex);
            String value = StrUtil.sub(row, eqStrIndex + 1, row.length());
            data.putOpt(key, value);
        });
        return data;
    }



}
