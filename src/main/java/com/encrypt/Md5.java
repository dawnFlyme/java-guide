package com.encrypt;

import com.demo.UrlTest;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.Locale;

public class Md5 {
    public static void main(String[] args) {

        String url  = "https://mpcoss-int.ygibao.com/mpc-doc-manage/fileApi/authAgreementDownload?orderNo=O1481878273135800002";

        String orderNo = UrlTest.getUrl(url, "orderNo");


        String cid = "FZ";
        String key = "e021447589a1fdb3616ba24e73642db7";

        String sign = DigestUtils.md5Hex(orderNo+cid+key).toLowerCase(Locale.ROOT);
        String finalUrl =  url + "&cid=" + cid + "&sign=" + sign;

        System.out.println( finalUrl);

    }
}
