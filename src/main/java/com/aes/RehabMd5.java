package com.aes;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.demo.UrlTest;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Locale;

public class RehabMd5 {
    public static void main(String[] args) {


        String appId = "IAd5113cf0";
        String secret = "36dd404047820177872f8f1d37b7730e";
        String timestamp = "12345678";
        String effectiveDate = "2021-11-08";
        String policyNo = "111";
        String insureStatus = "11";


        JSONObject jsonObject = new JSONObject(true);

        JSONArray jsonArray = new JSONArray();

        for (int i = 1; i <= 50 ; i++) {
            String customerId = "scor"+String.format("%03d",i);

            String orgStr = StringUtils.join(new String[]{appId,customerId,
                    effectiveDate,insureStatus,
                    policyNo, timestamp+"", secret}, "_");

            String md5 = org.apache.commons.codec.digest.DigestUtils.md5Hex(orgStr).toUpperCase();

            jsonObject.putOpt(customerId,md5);
            jsonArray.add(customerId);
        }

        System.out.println(jsonObject.toStringPretty());
        System.out.println(jsonArray.toString());


        String orgStr = StringUtils.join(new String[]{appId,"beetest",
                effectiveDate,insureStatus,
                policyNo, timestamp+"", secret}, "_");

        String md5 = org.apache.commons.codec.digest.DigestUtils.md5Hex(orgStr).toUpperCase();

        System.out.println(md5);
    }
}
