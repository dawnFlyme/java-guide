package com.qixiangyun;

import cn.hutool.core.text.UnicodeUtil;
import cn.hutool.http.HttpUtil;
import com.google.common.escape.UnicodeEscaper;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class HttpDemo {
    public static void main(String[] args) throws UnsupportedEncodingException {
        String url = "https://mashangpa.com/api/problem-detail/8/data/?page=2";

        String response = HttpUtil.createPost( url)
                .header("Cookie","Hm_lvt_0d2227abf9548feda3b9cb6fddee26c0=1760499140; HMACCOUNT=799B733864F761E6; sessionid=6ugc7jmk9te3k7n2nyyo0s7s4xwjb23v; Hm_lpvt_0d2227abf9548feda3b9cb6fddee26c0=1760510591;s=51b351b351b351b370b09050f0103050715130d0f0")
                .header("M","dedededededea0a6a59fa4a1a39fa7a7a49fa8a3")
                .header("T","MTc2MDUyNDA4ODUwOQ==")
                .body("{\"page\":\"2\"}")
                .execute().body();
        System.out.println(UnicodeUtil.toString(response));
    }
}
