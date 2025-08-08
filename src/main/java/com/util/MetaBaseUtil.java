package com.util;

import cn.hutool.core.lang.Pair;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MetaBaseUtil {
    private static final Logger log = LoggerFactory.getLogger(MetaBaseUtil.class);

    public static String digest(TkeDataVConfig dataVConfig, String appId) {
        long expire = (System.currentTimeMillis() / 1000) + dataVConfig.getExpireTime();
        String sessionId = getMetaBaseSessionId(dataVConfig);
        String gwUrl = dataVConfig.getPrefixUrl() + "/" + appId + "/" + sessionId;
        String md5 = Base64.encodeBase64URLSafeString(org.apache.commons.codec.digest.DigestUtils.md5(dataVConfig.getSecretKey() + gwUrl + expire));
        String outUrl = gwUrl + "?md5=" + md5 + "&expires=" + expire;
        System.out.println(outUrl);
        return outUrl;
    }


    public static Pair<String, String> generateMtUrl(TkeDataVConfig dataVConfig, String appId) {
        long expire = (System.currentTimeMillis() / 1000) + dataVConfig.getExpireTime();
        String sessionId = getMetaBaseSessionId(dataVConfig);
        String gwUrl = dataVConfig.getPrefixUwUrl() + "/" + appId + "/" + sessionId;
        String md5 = Base64.encodeBase64URLSafeString(org.apache.commons.codec.digest.DigestUtils.md5(dataVConfig.getSecretKey() + gwUrl + expire));
        String uwOutUrl = gwUrl + "?md5=" + md5 + "&expires=" + expire;

        String clUrl = dataVConfig.getPrefixClUrl() + "/" + appId + "/" + sessionId;
        String clMd5 = Base64.encodeBase64URLSafeString(org.apache.commons.codec.digest.DigestUtils.md5(dataVConfig.getSecretKey() + clUrl + expire));
        String clOutUrl = clUrl + "?md5=" + clMd5 + "&expires=" + expire;
        return new Pair<>(uwOutUrl, clOutUrl);
    }


    private static String getMetaBaseSessionId(TkeDataVConfig dataVConfig) {
        String param = "{\"username\": \"" + dataVConfig.getUserName() + "\", \"password\": \"" + dataVConfig.getPwd() + "\"}";
        log.info("getMetaBaseSessionId param : {}", param);
        try {
            final String metaBase = HttpUtil.post( dataVConfig.getMetaBaseUrl(), param);
            log.info("getMetaBaseSessionId metaBase : {}", metaBase);
            final JSONObject parse = JSONObject.parseObject(metaBase);
            return parse.getString("id");
        } catch (Exception e) {
            log.error("getMetaBaseSessionId error", e);
        }
        return "3c89384f-0e3c-4399-9517-6349885cc088";
    }

    public static void main(String[] args) {
        TkeDataVConfig tkeDataVConfig = new TkeDataVConfig();
        tkeDataVConfig.setPrefixUrl("/metabase/index/v2");
//        tkeDataVConfig.setPrefixUrl("/metabase/index/claim");
//        tkeDataVConfig.setPrefixUrl("/metabase/index");
//        tkeDataVConfig.setSecretKey("NvA5OTg3Mz8Y0Thk");
        tkeDataVConfig.setSecretKey("NDk0ZTRiN2UtOGIw");
        tkeDataVConfig.setExpireTime(360000000);
        tkeDataVConfig.setMetaBaseUrl("https://bi.bee-tech.cn:18080/api/session");
        tkeDataVConfig.setUserName("xiaofei.zhang@beetech.com");
        tkeDataVConfig.setPwd("rf0kfb7PYH36vn");
        digest(tkeDataVConfig, "IAd5113cf0");
    }
}
