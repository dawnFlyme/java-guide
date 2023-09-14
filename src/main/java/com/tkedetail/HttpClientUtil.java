package com.tkedetail;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.productname.test.Company;
import com.productname.test.CompanyData;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLContextBuilder;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class HttpClientUtil {

    public static void main(String[] args) {

        Company company = CompanyData.buildCompany("taikang", "test", "CL002001");


//        String str = "birthday=1974/10/12;insureProvince=11;phoneMd5=77e6789426d131e4d862ecac4c7d0c5d;idAes=HhKxz3xBAoSIVAtHQtdeDepsus2KnDldADjSLl2jmg8=;nameAes=1UuJ7nvebtKlRJHGgagRvw==;effectiveTime=2022/08/02;sex=1;reqSerialNo=2650c0fb-2438-4039-a699-596f3bda13d1;productName=TKRS;nameMd5=a778e012ffcd300c8441e10e9c5e9171;phoneAes=4U/ITmdRLbbUW1EOLHFWcg==;productCode=TKRS;idMd5=0d49b50ab03246e006b921300b97deef;digest=246A06F03F126FB1DD199D281E47158A;insureCity=1100;timestamp=1663558434712;";
        String str = "birthday=1975/10/12&\n" +
                "insureProvince=11&\n" +
                "phoneMd5=77e6789426d131e4d862ecac4c7d0c5d&\n" +
                "idAes=HhKxz3xBAoSIVAtHQtdeDepsus2KnDldADjSLl2jmg8=&\n" +
                "nameAes=1UuJ7nvebtKlRJHGgagRvw==&\n" +
                "effectiveTime=2022/08/02&\n" +
                "sex=1&\n" +
                "reqSerialNo=2650c0fb-2438-4039-a699-596f3bda13d1&\n" +
                "productName=TKRS&\n" +
                "nameMd5=a778e012ffcd300c8441e10e9c5e9171&\n" +
                "phoneAes=4U/ITmdRLbbUW1EOLHFWcg==&\n" +
                "productCode=TKRS&\n" +
                "idMd5=0d49b50ab03246e006b921300b97deef&\n" +
                "digest=4F579035A50A0AA99256F1563C78AB3C&\n" +
                "insureCity=1100&\n" +
                "timestamp=1663557915964&";


        final Map<String, String> jsonObject = dealLogAccessDetail(str);

        jsonObject.remove("digest");
        jsonObject.put("productCode","bee0001");

        String base64 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\tkedetail\\tkbase64.txt", StandardCharsets.UTF_8);

        jsonObject.put("authorAgreementFile",base64);


        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank((String) jsonObject.get(key)) && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder.toString());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.put("digest", signByMd5);



        // https://test.bee-tech.cn/api/v1/risk/TKE/

        // https://test.bee-tech.cn/api/v1/risk/TKE/CL002001/appid/IAiD7PZaAsogFjm0/Base

        String Url = "http://localhost:9095/api/v1/risk/TKE/CL002001/appid/IAiD7PZaAsogFjm0/Base";
        String Host = "test.bee-tech.cn";

//        String Url = "https://39.103.213.143/api/v1/risk/TKE/CL002001/appid/IA7NqIIzSpwBifJa/Base";
//        String Host = "open.bee-tech.cn";
//


        try {
            doPostToQly(Url,jsonObject,Host);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private static Map<String, String> dealLogAccessDetail(String str) {
        Map<String, String> data = new HashMap<>();
        str =  str.replaceAll("\n","");
        Arrays.stream(str.split("&")).forEach(row -> {
            final int eqStrIndex = StrUtil.indexOf(row, '=');
            String key = StrUtil.sub(row, 0, eqStrIndex);
            String value = StrUtil.sub(row, eqStrIndex + 1, row.length());
            data.put(key, value);
        });
        return data;
    }

    public static String doPostToQly(String url, Map<String, String> param, String host) throws Exception {
        // 创建Httpclient对象
//		CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String result = "";
        try {
            SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(null, new TrustStrategy() {
                public boolean isTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                    return true;
                }
            }).build();
            HostnameVerifier hostnameVerifier = NoopHostnameVerifier.INSTANCE;
            SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslContext, hostnameVerifier);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(sslsf).build();

            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
            // 设置请求头
//            httpPost.setHeader("Host", host);

            // 创建参数列表
            if (param != null) {
                List<NameValuePair> paramList = new ArrayList<>();
                for (String key : param.keySet()) {
                    paramList.add(new BasicNameValuePair(key, param.get(key)));
                }
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity(paramList);
                httpPost.setEntity(entity);
                System.out.println("千里眼请求参数：" + param);
            }
            // 执行http请求
            response = httpClient.execute(httpPost);
            result = EntityUtils.toString(response.getEntity(), "utf-8");
            System.out.println("千里眼请求结果：" + result);
        } catch (Exception e) {
            log.error("千里眼请求异常。", e);
            throw e;
        } finally {
            if (response != null) {
                try {
                    response.close();
                } catch (IOException e) {
                    log.error("", e);
                }
            }
        }
        return result;
    }
}
