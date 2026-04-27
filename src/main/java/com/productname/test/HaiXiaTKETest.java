package com.productname.test;

import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.encrypt.AesUtils;
import com.encrypt.SM4Helper;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class HaiXiaTKETest {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {

        List<People> peopleList = new ArrayList<>();
        JSONArray params = new JSONArray();


//        String aesKey = "a24RE6K_6TbUvJRe";//test
        String aesKey = "fq4Swlq_sTkvmZYJ";//prod

//        String sm4Key = "631B02AD47D3A54C"; //test
        String sm4Key = "8CFA3259A4DCA819"; //prod

        peopleList.add(People.builder()
                .name("蜂测壹").idCard("120223201309210094").phone("15201243425")
                .birthday("1954/03/18").insureProvince("14").sex("1").build());

        Company company = CompanyData.buildCompany("海峡保险", "prod", "A001001");
        String Url = CompanyData.getUrl(company, "prod");

        peopleList.forEach(people -> {
            JSONObject jsonObject = new JSONObject(true);
            jsonObject.putOpt("modelNumber", "MB");
            jsonObject.putOpt("aesVersion", "v1");

            jsonObject.putOpt("idMd5", MD5.create().digestHex(people.getIdCard()));
            jsonObject.putOpt("nameMd5", MD5.create().digestHex(people.getName()));

            jsonObject.putOpt("phoneMd5", MD5.create().digestHex(people.getPhone()));

            jsonObject.putOpt("timestamp", System.currentTimeMillis());
            try {
                jsonObject.putOpt("idAes", AesUtils.encrypt(people.getIdCard(), aesKey));
                jsonObject.putOpt("nameAes", AesUtils.encrypt(people.getName(), aesKey));
                jsonObject.putOpt("phoneAes", AesUtils.encrypt(people.getPhone(), aesKey));

            } catch (Exception ignored) {
            }
            String serialNo = GeneratorUtils.genSerialNo();
            jsonObject.putOpt("reqSerialNo", serialNo);
            jsonObject.putOpt("sex", people.getSex());
            jsonObject.putOpt("birthday", people.getBirthday());
            jsonObject.putOpt("productName", "beetest");
            jsonObject.putOpt("productCode", "beetest");
            jsonObject.putOpt("channelName", "bee");
            jsonObject.putOpt("partnerCode", "WeChat");
            jsonObject.putOpt("authorAgreementUrl", "https://web.bee-tech.cn/baoxiangongsi/yangguang/yszc.pdf");
            jsonObject.putOpt("insureProvince", people.getInsureProvince());
            jsonObject.putOpt("insureCity", people.getInsureCity());
            jsonObject.putOpt("insurePolicy", 100);

            //参数加签

            String finalUrl = Url.replaceAll("-X POST ", "") + "/Base";
            System.out.println(sm4Key);
            System.out.println(finalUrl);
            System.out.println(jsonObject.toStringPretty());

            String result = HttpRequest.post(finalUrl)
                    .body(SM4Helper.encrypt(jsonObject.toString(),sm4Key))//表单内容
                    .contentType("application/json")
//                    .contentType("text/plain")
                    .timeout(10000)//超时，毫秒
                    .execute().body();

            Console.log(result);
            Console.log(SM4Helper.decrypt(result,sm4Key));

        });


    }
}
