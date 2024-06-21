package com.productname.test;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.apache.commons.codec.digest.DigestUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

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


        Company company = CompanyData.buildCompany("经代1", "test", "A001001");


        String Url = CompanyData.getUrl(company, "real_test");



        //modelNumber=M;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=290928c786c311eda16e005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=8EB514139B5317BC708AF38C08A3AAE2;timestamp=1672240828;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/26f643ba86c311eda1cc005056bc439f/v1;
        //modelNumber=M;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=f9effc1986bd11ed92e9005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=3964DB24A08458AAC2E30EB685676879;timestamp=1672238601;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/f9c192a186bd11edb479005056bc439f/v1;


//        String str = "modelNumber=CI;idMd5=ac5e4e74800935f50c3ca36e8af317cc;socialIdentity=;nameMd5=13295dfeabe87aadd1d82e8190144f0a;phoneMd5=97f59513b784f1e7173208d318272ccf;sex=1;productName=恒安标准恒悦康健重大疾病保险;idAes=2iSB73ENNsmFVwftX+SRfPFvntvPyYWiC7UTwrYbOpU=;nameAes=UqacmJK9u7JZYA1CY8eVbA==;birthday=1982/04/19;phoneAes=nC2m6uq6hRwAaz0Xath8+K0sTRL9fflRHJwyCAKwcGs=;reqSerialNo=82a567d786bd11eda497005056bc439f;insurePolicy=;effectiveTime=;insureProvince=32;channel=1;channelName=个人业务;insureCity=3201;occupationName=;occupationGrade=;securityYearsLimit=;payYearsLimit=;digest=B7EFB391360AABFF04519DBD40B5526C;timestamp=1672238401;authorAgreementUrl=http://ai.ihasl.com/bservice/hasl/nb/risk/pdf/fz/8255773586bd11ed8c51005056bc439f/v1;";

//        String str = "idMd5=c9874f4185b4a1ad34b2818517ed9bea;nameMd5=fd8817e014b6fb7c921cb4f00dff81fd;phoneMd5=0a492bf2f9a345450b1fa1e9c24c8730;idAes=v9eOzya+sigfvOn/+qTjv+P5+5mEV0x7Vd2Flv6Ix7k=;nameAes=87VK7xIh1+6/FYcSnhjenA==;phoneAes=pl3YSB8s0x//ypADz2eNcg==;insuredIdMd5=dc72346d0cadb2b526d64d2ff81fd52d;insuredNameMd5=d542ae9fd8c5e47a516f149132c5c0d0;insuredPhoneMd5=0a492bf2f9a345450b1fa1e9c24c8730;insuredIdAes=Bf4pu7MA4/MTZrdS2MNm2Q==;insuredNameAes=R8ckfE0HUbf/FluU8cGAwA==;insuredPhoneAes=pl3YSB8s0x//ypADz2eNcg==;birthday=2022/09/05;sex=1;channel=6;channelName=山东全民安康保险销售有限公司临沂分公司;insureProvince=37;insureCity=3713;productName=安联附加安心常伴少儿重大疾病保险;timestamp=1677210096319;digest=582D2C5C925BCB3C083A9790766F1A8D;authorAgreementUrl=https://pts.allianz.com.cn/portal/Interface/iPad/PrintRdfUrl?urlparam=MODULE=NL6018,P_TRANS_ID=30&partner=AZCL&sign=4264895E40A32418C96FB5AF275C883E;";



//        String request = "aesVersion=v1;birthday=1992/02/11;channelName=慧择;digest=CF11AEBB9F2ACB967C5D4936614158DF;id=652828199202112419;idAes=OIDKeN0ZBXVrx/ytZgIlIL9oTul5rZx/BC6dfC4IaU0=;idMd5=4bd373e66671113fa174698220e82c1d;insureProvince=41;name=梁雨晨;nameAes=NL+oJK6oc54CqQMAqnIXzQ==;nameMd5=a65c7a61927d3fdb362d44879b958726;payYearsLimit=5;phoneAes=4m2btBWowCbjbgMQvNlXGg==;phoneMd5=ff282eefe27f3b540a57f19e476329b4;securityYearsLimit=3;sex=1;timestamp=1688474058871;authorAgreementUrl=https://lisprd.e-guofu.com/auth/AuthFile.jsp?authkey=800c69821b8b8647787be9fcda30939aae21170d;";
         String request = "birthday=1960/02/04;channel=3;channelName=网销业务;idAes=wJovHcS8MxjbF3BvdwJmZs1Vp5mWTkAs8uVjapHb3FE=;idMd5=241f1a72d2453a208ca57febcfe1cf53;insureProvince=11;nameAes=DqpB2cYgh8Z9Vfg2/Op3MQ==;nameMd5=ca01ccd050a8963ef864f010d85a297e;phoneAes=81S/eh447npiCbXMjZwAsw==;phoneMd5=645a8aca5a5b84527c57ee2f153f1946;productCode=20553;productName=20553;reqSerialNo=8c6b4b9a52df4fcba492c079beff7300;sex=1;timestamp=1715758410355;digest=05FE8C0C918C9607EB185C1C2EFD9316;authorAgreementUrl=https://mass.alipay.com/ins_claimportal/afts/imgmk/A*YilGSbet4ewAAAAAAAAAAAAACnh1AA/original?mk=t%2C5%2C80%2C%E4%B8%80%E8%9C%82%E7%A7%91%E6%8A%80%28%E5%B1%B1%E4%B8%9C%29-20240515%2CFFFFFF%2C40%2C7%2Cfalse%2C0&t=baYsfblCHNy8ZL_NAYzLDopPFugurKszy2lmfClAcckDBAAAZAAAdXhmRbbK;";





        JSONObject jsonObject = dealLogAccessDetail(request);


        String json = "{\"sex\":\"1\",\"idAes\":\"U2FsdGVkX1+3vDkp6v0Jrcp+WCgw+8isFB9oCk0qsXs+WGOnnu17gAx4VTx5NgsP\",\"idMd5\":\"ec772e04604b6734a5ee49060d6c3388\",\"digest\":\"7F21098B368065C67BD72B5BDFAC0911\",\"nameAes\":\"U2FsdGVkX1/PtHfcbvicYhPwbvwwxNY79qO7rREclJQ=\",\"nameMd5\":\"20006e0102fcc9550c612882470068e9\",\"birthday\":\"1974/10/01\",\"phoneAes\":\"U2FsdGVkX1/Jep540dioiPyWz/t6SgObX5ACOjSBiJM=\",\"phoneMd5\":\"9ca2cd09f5867503becb85e5aecc8678\",\"timestamp\":\"1718271011425\",\"modelNumber\":\"CI,M,L,PA,CA,CI-Sub\",\"authorContent\":\"本人同意众合保邦健康科技（青岛）有限公司向医疗机构、行政司法机关、单位和个人检索、调阅、摘抄、复印或其他方式获取任何本人或被保险人与投保中请相关的资料。本人谨此授权凡知道或拥有任何有关本人健康及其他情况的任何医疗机构、行政司法机关、单位或个人，均可将有关资料提供给众合保邦健康科技（青岛）有限公司。本人愿意承担由此产生的一切法律责任，此授权书的影印本也同样有效。\",\"insureProvince\":\"44\"}";
        jsonObject = JSONUtil.parseObj(json);
//
        jsonObject.remove("digest");


        StringBuilder stringBuilder = new StringBuilder();
        Object[] arr = jsonObject.keySet().toArray();
        Arrays.sort(arr);
        for (Object key : arr) {
            if (StrUtil.isNotBlank(String.valueOf(jsonObject.get(key))) && !"timestamp".equals(key) && !"authorAgreementFile".equals(key)) {
                stringBuilder.append(jsonObject.get(key)).append("_");
            }
        }
        stringBuilder.append(jsonObject.get("timestamp")).append("_").append(company.getAppKey());

        System.out.println(stringBuilder.toString());
        String signByMd5 = DigestUtils.md5Hex(stringBuilder.toString()).toUpperCase();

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
