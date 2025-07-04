package com.qixiangyun;

import com.alibaba.fastjson.JSONObject;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class QxyApiHttpDemo {
    // 对接地址apiHost
    private static final String url = "https://api.qixiangyun.com";
    private static final String AppKey = "10002757";//分配的appkey
    private static final String AppSecret = "52HV16N86Y345SCA28PTJB88F4F445MJ9B2278SU59352172";//分配的AppSecret
    private static String access_token = null;

    /**
     * 获取access_token
     * @return
     * @throws Exception
     */

    /**
     * http发送业务请求
     * @param path
     * @param body
     * @return
     * @throws Exception
     */
    private static void sendBusinessRequest(String path, String body) throws Exception {
        String fullUrl = url + path;
        String req_date = String.valueOf(System.currentTimeMillis());

        System.out.println(req_date);
        String contentMd5 = md5(body);

        System.out.println("contentMd5:" + contentMd5);

        // 生成待签名字符串并进行UTF-8编码
        String toSign = "POST_" + contentMd5 + "_" + req_date + "_" + access_token + "_" + AppSecret;
        byte[] toSignBytes = toSign.getBytes(StandardCharsets.UTF_8);
        String toSignUtf8 = new String(toSignBytes, StandardCharsets.UTF_8);

        System.out.println("toSign:" + toSign);

        // 生成MD5加密结果
        String md5Result = md5(toSignUtf8);

        System.out.println("md5Result:" + md5Result);


        // 生成Base64编码结果
        String base64Result = base64Encode(md5Result);

        // 生成req_sign
        String req_sign = "API-SV1:" + AppKey + ":" + base64Result;

        System.out.println("req_sign:" + req_sign);


        HttpURLConnection conn = (HttpURLConnection) new URL(fullUrl).openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
        conn.setRequestProperty("access_token", access_token);
        conn.setRequestProperty("req_date", req_date);
        conn.setRequestProperty("req_sign", req_sign);
        conn.setDoOutput(true);
        byte[] outputInBytes = body.getBytes(StandardCharsets.UTF_8);
        OutputStream os = conn.getOutputStream();
        os.write(outputInBytes);
        os.close();
        // 获取服务器响应代码
        int responseCode = conn.getResponseCode();
        // 读取服务器响应内容
        if (responseCode == HttpURLConnection.HTTP_OK) {
            String result = readResponse(conn);
            System.out.println("示例返回结果:"+result);
        }else {
            //异常处理
        }
        conn.disconnect();
    }
    private static void sendBusinessRequestV2(String path, String body) throws Exception {
        String fullUrl = url + path;
        String req_date = String.valueOf(System.currentTimeMillis());

        System.out.println(req_date);
        String contentMd5 = md5(body);

        System.out.println("contentMd5:" + contentMd5);

        // 生成待签名字符串并进行UTF-8编码
        String toSign = "POST_" + contentMd5 + "_" + req_date + "_" + access_token + "_" + AppSecret;
        byte[] toSignBytes = toSign.getBytes(StandardCharsets.UTF_8);
        String toSignUtf8 = new String(toSignBytes, StandardCharsets.UTF_8);

        System.out.println("toSign:" + toSign);

        // 生成MD5加密结果
        String md5Result = md5(toSignUtf8);

        System.out.println("md5Result:" + md5Result);


        // 生成Base64编码结果
        String base64Result = base64Encode(md5Result);

        // 生成req_sign
        String req_sign = "API-SV1:" + AppKey + ":" + base64Result;

        System.out.println("req_sign:" + req_sign);


        // 创建 HttpClient 实例
        HttpClient httpClient = HttpClients.createDefault();
        // 创建 HttpPost 请求
        HttpPost httpPost = new HttpPost(fullUrl);

        try {
            // 设置请求头
            httpPost.setHeader("Content-Type", "application/json;charset=UTF-8");
            httpPost.setHeader("access_token", access_token);
            httpPost.setHeader("req_date", req_date);
            httpPost.setHeader("req_sign", req_sign);

            // 设置请求体
            StringEntity entity = new StringEntity(body, "UTF-8");
            httpPost.setEntity(entity);

            // 执行请求
            HttpResponse response = httpClient.execute(httpPost);

            // 获取响应状态码
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                // 获取响应实体
                HttpEntity responseEntity = response.getEntity();
                if (responseEntity != null) {
                    // 读取响应内容
                    String result = EntityUtils.toString(responseEntity, "UTF-8");
                    System.out.println("示例返回结果:" + result);
                    // 确保实体内容被消耗，释放资源
                    EntityUtils.consume(responseEntity);
                }
            } else {
                // 异常处理
                System.err.println("请求失败，响应码: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("发生 I/O 异常: " + e.getMessage());
        } finally {
            // 可以在这里进行一些资源清理操作
        }
    }

    private static String readResponse(HttpURLConnection conn) throws Exception {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            return content.toString();
        }
    }

    private static String md5(String input) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
        return bytesToHex(digest);
    }

    private static String base64Encode(String input) {
        byte[] inputBytes = input.getBytes(StandardCharsets.UTF_8);
        return Base64.getEncoder().encodeToString(inputBytes);
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public static void main(String[] args) {
        try {
            // 1. 获取access_token
             access_token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJbLTEsLTEsLTEsMTAwLFwiXCIsMTAwMDI3NTcsbnVsbCxcIlwiLC0xLG51bGxdIiwiZXhwIjoxNzQ1NjQwMDcxLCJpYXQiOjE3NDQzNDQwNzF9.K4y-4hod8HSP70RZsoqlZ7TuNz7mqpwGdE8cFheF5WAGpVrNS7ET4kJvPd8Fb5_eM1on_K7KjObtWwimN8kY6Q";

            //这里获取到的access_token需要缓存到本地缓存中再使用，频繁请求login接口会被限制。
            // 2. 请求业务接口示例: 发票查验接口
            String path = "/v2/invoice/cy/czpjCy"; // 自定义业务接口路径
            String params = "{\"customReqId\":\"100027574d40daa2fd3f4c6e96242ec246d80e6a\",\"cyList\":[{\"fpdm\":\"36060225\",\"fphm\":\"0069562345\",\"kprq\":\"2025-01-26\",\"je\":\"15745.91\",\"jym\":\"7b40bf\"}]}";
            sendBusinessRequestV2(path, params); // 请求body参数
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
