package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class EngineTest2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("中意人寿", "test", "A001001");


        System.out.println(company.getAppId());

        String Url = CompanyData.getUrl(company, "real_test");



        JSONObject jsonObject=  new JSONObject();


        String json = "{\"birthday\":\"2024/06/25\",\"insureProvince\":61,\"authorContent\":\"投保人及所有被保险人声明与授权：本人授权贵公司基于为本人提供服务的需要及其他合法理由，处理上述已获得的本人个人信息，包括但不限于向保险、再保险、贵公司关联方和合作方提供本人个人信息用于数据处理及分析等事宜。为确保信息安全，贵公司及其合作机构应采取有效措施并承担保密义务。\",\"aesVersion\":\"v1\",\"phoneMd5\":\"248994286f583e0e356fd98d7938d222\",\"idAes\":\"M26jBmufkkSlhz/jv29oh93JM153u3vj4JL7n/ImdH8\",\"nameAes\":\"bgRFXEoZqGNFGI64vAfOzw\",\"sex\":0,\"reqSerialNo\":\"\",\"nameMd5\":\"75492c4994f9cbde4b5acc741b3abd0c\",\"phoneAes\":\"x6GRPac+SjKwrwbgcHkIng\",\"idMd5\":\"3631b7afde58dde7d8bd883ebd269bd1\",\"digest\":\"F8ED4FAD155BC8F4DF0F34AAFAE962CB\",\"modelNumber\":\"PA\",\"channelName\":\"GA\",\"insureCity\":6100,\"timestamp\":1729129635588}";
//
        jsonObject.putOpt("reportName","test");
        jsonObject.putOpt("reportContent",json);
        jsonObject.putOpt("timestamp",""+System.currentTimeMillis());
        jsonObject.putOpt("digest","");


        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank(String.valueOf(jsonObject.get(key))) && !"timestamp".equals(key) && !"reportContent".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


    }


}
