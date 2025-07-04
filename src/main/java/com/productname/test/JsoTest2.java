package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class JsoTest2 {
    public static void main(String[] args) {
        try {

            String sql = "select dept.id as dept_id, dept.name as dept_name,dept.company_id,dept.company_name,dept.app_id," +
                    " com.name_cn_all, com.name_cn_simple, com.name_en_simple from api_admin.department dept\n" +
                    "left join api_admin.company com on dept.company_id = com.id where dept.deleted = 0 and dept.app_id= ?";

            System.out.println(sql);
//            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("zhongying", "test", "A001001");


        String Url = CompanyData.getUrl(company, "test");


        String str = "{\"authorContent\":\"敏感个人信息授权书本人已认真阅读并理解《太平财产保险有限公司个人客户信息处理规则》，并已得知处理本人敏感个人信息的必要性以及对本人权益的影响（参见《中华人民共和国个人信息保护法》第三十条），同意授权太平财产保险有限公司、太平财产保险有限公司服务供应商按照《太平财产保险有限公司个人客户信息处理规则》处理本人敏感个人信息。本授权自本授权书签署时生效、具有独立法律效力，如保险合同不成立，本授权自动废止。\",\"birthday\":\"1990/03/07\",\"channel\":\"1\",\"digest\":\"6450CEB1AC4AF9C36ABBC13EB46F8889\",\"idAes\":\"Bu5MRosgg8u9C2dGZcC+9jftP3XGTyqDQVcVkxXzC/s=\",\"idMd5\":\"949b21604132daf40a6abdb40769a32f\",\"insureCity\":\"3501\",\"insureProvince\":\"35\",\"modelNumber\":\"L\",\"nameAes\":\"z5utnBMkcvzzQpZIiJikgA==\",\"nameMd5\":\"fef999255f9d2e30987c9ef3c42e6176\",\"phoneAes\":\"6qjesbe/VtwdBFnwHqGAeQ==\",\"phoneMd5\":\"128853149ae624502746bc4130aa9a04\",\"productName\":\"太平“住院保”医疗保险计划单\",\"sex\":\"0\",\"timestamp\":\"1694678907859\"}";


        final JSONObject jsonObject = JSONUtil.parseObj(str,true);


        jsonObject.remove("digest");
//        jsonObject.remove("name");
//        jsonObject.remove("id");




        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilderKey = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank((String) jsonObject.get(key)) && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
                stringBuilderKey.append(key).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder);
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        System.out.println(signByMd5);

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


        StringBuilder curlBuilder = new StringBuilder();

        for (Object key : jsonObject.keySet()) {
            try {
                curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append("&");
//                    curlBuilder.append(key).append("=").append(jsonObject.get(key).toString()).append("&");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        String curStr = "-d'" + curlBuilder.substring(0, curlBuilder.length() - 1) + "'";


        System.out.println("curl -k " + curStr + " " + Url + "/Base");
        System.out.println("--------------------");

//            params.add(jsonObject);


        //参数加签
//        String url = "https://test.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId() + "/Base";
//
//
//        String result = HttpRequest.post(url)
//                .form(jsonObject)//表单内容
//                .timeout(20000)//超时，毫秒
//                .execute().body();
//
//        Console.log(JSONUtil.toJsonPrettyStr(result));

//        System.out.println(params);
    }


}
