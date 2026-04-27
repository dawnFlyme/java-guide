package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TKETest2 {
    public static void main(String[] args) {
        try {
            generatedigest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JSONObject dealLogAccessDetail(String str) {
        JSONObject data = new JSONObject(true);
        Arrays.stream(str.split(";")).forEach(row -> {
            final int eqStrIndex = StrUtil.indexOf(row, '=');
            String key = StrUtil.sub(row, 0, eqStrIndex);
            String value = StrUtil.sub(row, eqStrIndex + 1, row.length());
            data.putOpt(key, value);
        });
        return data;
    }

    public static void generatedigest() throws Exception {


        Company company = CompanyData.buildCompany("前海人寿", "test", "A001001");



        String Url = CompanyData.getUrl(company, "real_test");



        //modelNumber=M;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=290928c786c311eda16e005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=8EB514139B5317BC708AF38C08A3AAE2;timestamp=1672240828;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/26f643ba86c311eda1cc005056bc439f/v1;
        //modelNumber=M;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=f9effc1986bd11ed92e9005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=3964DB24A08458AAC2E30EB685676879;timestamp=1672238601;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/f9c192a186bd11edb479005056bc439f/v1;


//        String str = "modelNumber=CI;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=82a567d786bd11eda497005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=B7EFB391360AABFF04519DBD40B5526C;timestamp=1672238401;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/8255773586bd11ed8c51005056bc439f/v1;";

//        String str = "idMd5=c9874f4185b4a1ad34b2818517ed9bea;nameMd5=fd8817e014b6fb7c921cb4f00dff81fd;phoneMd5=0a492bf2f9a345450b1fa1e9c24c8730;idAes=v9eOzya+sigfvOn/+qTjv+P5+5mEV0x7Vd2Flv6Ix7k=;nameAes=87VK7xIh1+6/FYcSnhjenA==;phoneAes=pl3YSB8s0x//ypADz2eNcg==;insuredIdMd5=dc72346d0cadb2b526d64d2ff81fd52d;insuredNameMd5=d542ae9fd8c5e47a516f149132c5c0d0;insuredPhoneMd5=0a492bf2f9a345450b1fa1e9c24c8730;insuredIdAes=Bf4pu7MA4/MTZrdS2MNm2Q==;insuredNameAes=R8ckfE0HUbf/FluU8cGAwA==;insuredPhoneAes=pl3YSB8s0x//ypADz2eNcg==;birthday=2022/09/05;sex=1;channel=6;channelName=山东全民安康保险销售有限公司临沂分公司;insureProvince=37;insureCity=3713;productName=安联附加安心常伴少儿重大疾病保险;timestamp=1677210096319;digest=582D2C5C925BCB3C083A9790766F1A8D;authorAgreementUrl=https://pts.allianz.com.cn/portal/Interface/iPad/PrintRdfUrl?urlparam=MODULE=NL6018,P_TRANS_ID=30;partner=AZCL;sign=4264895E40A32418C96FB5AF275C883E;";



//        String request = "aesVersion=v1;birthday=1992/02/11;channelName=慧择;digest=CF11AEBB9F2ACB967C5D4936614158DF;id=652828199202112419;idAes=OIDKeN0ZBXVrx/ytZgIlIL9oTul5rZx/BC6dfC4IaU0=;idMd5=4bd373e66671113fa174698220e82c1d;insureProvince=41;name=梁雨晨;nameAes=NL+oJK6oc54CqQMAqnIXzQ==;nameMd5=a65c7a61927d3fdb362d44879b958726;payYearsLimit=5;phoneAes=4m2btBWowCbjbgMQvNlXGg==;phoneMd5=ff282eefe27f3b540a57f19e476329b4;securityYearsLimit=3;sex=1;timestamp=1688474058871;authorAgreementUrl=https://lisprd.e-guofu.com/auth/AuthFile.jsp?authkey=800c69821b8b8647787be9fcda30939aae21170d;";

        String request = "birthday=1985/06/25;insureProvince=43;phoneMd5=83d1ed81a36095d9e8f932054a6746e0;idAes=sGmiRIACP4KplvFDk8RneTNsQbQ7LuBg7ZN9j7Z/7IY=;effectiveTime=;authorAgreementUrl=https://appsit.qhins.com/mit-picture/yf/agreement/34a04485-954b-49de-ae9a-1ab105c3c176.png;occupationName=;channel=1;reqSerialNo=;policyNo=;productName=短期重疾险;nameMd5=b0fae41af7bbc74b299b702a3571faed;idMd5=29113fe98867dbe5cefe68fec9ef9d14;insurePolicy=;digest=800E82F0724F576E9621AD321B964A49;insureCity=4304;timestamp=1776823821474;aesVersion=v1;nameAes=61Qf2Q/LDT+DaFOVHn1arw==;occupationGrade=;sex=0;socialIdentity=9;securityYearsLimit=0;phoneAes=fUDMPLFWyli9sbrGIlWe3g==;productCode=QHMOBILE_MALL_SL105;payYearsLimit=0;modelNumber=CI;channelName=前海保";

        JSONObject jsonObject = dealLogAccessDetail(request);


        jsonObject.remove("digest");


        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank(String.valueOf(jsonObject.get(key))) && !"timestamp".equals(key) &&!"authorAgreementFile".equals(key)) {
                if (key.equals("insurePolicy")) {
                    stringBuilder.append(jsonObject.getBigDecimal((String) key).toPlainString()).append("_");
                }else{
                    stringBuilder.append(jsonObject.get(key)).append("_");
                }
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder.toString());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

        getDigest(jsonObject,company);

        jsonObject.putOpt("digest", signByMd5);

        System.out.println(jsonObject.toStringPretty());


        StringBuilder curlBuilder = new StringBuilder();

        for (Object key : jsonObject.keySet()) {
            try {

                curlBuilder.append(key).append("=").append(URLEncoder.encode(jsonObject.get(key).toString(), StandardCharsets.UTF_8.name())).append(";");


//                    curlBuilder.append(key).append("=").append(jsonObject.get(key).toString()).append(";");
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


    public static String getDigest(JSONObject reqJson,Company company) throws UnsupportedEncodingException {
        if (reqJson != null) {
            List<String> sortKey = new ArrayList<String>();
            sortKey.addAll(reqJson.keySet());
            Collections.sort(sortKey);
            String sortValue = "";
            for (int i = 0; i < sortKey.size(); i++) {
                if (!StringUtils.hasLength(reqJson.getStr(sortKey.get(i)))) continue;

                if (!"authFileBase64".equalsIgnoreCase(sortKey.get(i)) && !"timestamp".equalsIgnoreCase(sortKey.get(i))) {
                    if (!StringUtils.hasLength(sortValue)) {
                        sortValue = reqJson.getStr(sortKey.get(i));
                    } else {
                        sortValue += "_" + reqJson.getStr(sortKey.get(i));
                    }
                }
            }
            sortValue += "_" + reqJson.get("timestamp") + "_" + company.getAppKey();
            System.out.println(sortValue);
            String signByMd5 = DigestUtils.md5Hex((sortValue).getBytes(StandardCharsets.UTF_8)).toUpperCase();
            System.out.println(signByMd5);
            return signByMd5;
        }
        return "";
    }

}
