package com.vavrtest;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import cn.hutool.http.*;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class RequestDemo {
    public static void main(String[] args) {
        RequestDemo requestDemo = new RequestDemo();
        try {
            requestDemo.requestB();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public void requestA() {
        // 设置请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("host", "test-yxz.bee-tech.cn");

        HttpRequest request = HttpRequest.post("https://121.89.200.217/api/v10/YXZ/policy/center/insurance-channel/unionlife/policy-no");
        request.header(headers);
        request.body("");
        HttpResponse execute = request.execute();
        System.out.println(execute);
    }

    public void requestB() {
        try {
//            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");

            // 如果需要忽略SSL证书检查（仅开发环境）
            trustAllHttpsCertificates();
            HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

            URL url = new URL("https://121.89.200.217/api/v10/YXZ/policy/center/insurance-channel/unionlife/policy-no");
            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
            conn.setRequestMethod("POST");

            // 设置请求头
            conn.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            conn.setRequestProperty("Host", "test-yxz.bee-tech.cn");

            // 打印请求头信息
            Map<String, List<String>> requestHeaders = conn.getRequestProperties();
            for (Map.Entry<String, List<String>> entry : requestHeaders.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            // 启用输出流并写入空请求体
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write("{}".getBytes(StandardCharsets.UTF_8));  // 发送空JSON对象
            }

            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);


            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(responseCode >= 400 ? conn.getErrorStream() : conn.getInputStream(),
                            StandardCharsets.UTF_8))) {
                String line;
                StringBuilder response = new StringBuilder();
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                System.out.println("Response Body: " + response.toString());
            }

            conn.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 忽略所有SSL证书检查的方法（不推荐用于生产环境）
    private void trustAllHttpsCertificates() throws Exception {
        TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                        return null;
                    }

                    public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }

                    public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                    }
                }
        };

        SSLContext sc = SSLContext.getInstance("SSLv3");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
    }
}
