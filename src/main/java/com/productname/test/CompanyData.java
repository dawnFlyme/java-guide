package com.productname.test;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CompanyData {
    private static Map<String, Company> companyMap = new HashMap<>();

    private static Map<String, List<Company>> companyMapV2 = new HashMap<>();


    static {


        //国富人寿
        String gfTestAppId = "IAvQIEuMy6qEfkf1";
        String gfTestAppKey = "z3T1EzHGa9JKNzamAfSpqfnIbrxcfLuq";

        Company company1Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("L001002"); // test
        companyMap.put("guofu_test", company1Test);


        String gfProdAppId = "IABPOC5eNDI3ShDf";
        String gfProdAppKey = "ks9WcaAETrR8F1bLYYJvO6ud35sNUUbe";
        Company company1Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("L001002"); // prod
        companyMap.put("guofu_prod", company1Prod);


        //恒安标准
        String haTestAppId = "IAhMnjg6H6J8YGNq";
        String haTestAppKey = "4WXCuVEJT11BgMmocVumIuM3TaCnoiUf";
        Company companyHa1Test = new Company("test").setAppId(haTestAppId).setAppKey(haTestAppKey).setApiNo("MULTIPLE_LPCM_V2");//test
        companyMap.put("hengan_test", companyHa1Test);


        String haProdAppId = "IA1CQG0oGsQ5Jr4d";
        String haProdAppKey = "79ESI3Zu4vYpNIcoK4S110S1saqsiARb";
        Company companyHa1Prod = new Company("prod").setAppId(haProdAppId).setAppKey(haProdAppKey).setApiNo("MULTIPLE_LPCM_V2");//prod
        companyMap.put("hengan_prod", companyHa1Prod);


        //bee
        String beeTestAppId = "IAo81CP0UwpGESfr";
        String beeTestAppKey = "XkQdgnoHvxyJrJPhMokHT4AAW4PAMbeC";
        Company companyTest1 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("L001001");

        companyMap.put("bee_test", companyTest1);


        String beeProdAppId = "IAd5113cf0";
        String beeProdAppKey = "36dd404047820177872f8f1d37b7730e";
        Company company0 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("L001001");
        companyMap.put("bee_prod", company0);


        //Iyunbao
        String iybTestAppId = "IAo4iX0j0zI0EwdP";
        String iybTestAppKey = "o2DN7eymCc8vIs6p1vPqvDhyyU7LJHSk";
        Company companyiyb1Test = new Company("test").setAppId(iybTestAppId).setAppKey(iybTestAppKey).setApiNo("PA001002");//test
        companyMap.put("iyunbao_test", companyiyb1Test);


        //阳光
        String sunTestAppId = "IAyCEwTjcgjjzz1V";
        String sunTestAppKey = "r3ehbErK6ydAMWdq4LeB9qnPYgVrc6lZ";
        Company companysun1Test = new Company("test").setAppId(sunTestAppId).setAppKey(sunTestAppKey).setApiNo("L001002");//test
        companyMap.put("yangguang_test", companysun1Test);


        String sunProdAppId = "IA61cSlFDnzhXG77";
        String sunProdAppKey = "YrFdSG7IJxxQCi0r13uqZ0KDZVTmSCfM";
        Company companysun1Prod = new Company("prod").setAppId(sunProdAppId).setAppKey(sunProdAppKey).setApiNo("L001002");//test

        companyMap.put("yangguang_prod", companysun1Prod);


        //人保
        String piccTestAppId = "IAkaT9BwrrYxIg87";
        String piccTestAppKey = "bCiDyp3MLMeuEjzbBY38ERcpMSlCGGZi";
        Company companypicc1Test = new Company("test").setAppId(piccTestAppId).setAppKey(piccTestAppKey).setApiNo("CI001002");//test
        companyMap.put("picc_test", companypicc1Test);


        String piccProAppId = "IAcmiZPcgGELJPcD";
        String piccProAppKey = "noRHLobfZB3MgDburG7YMUqJWUwICMSO";
        Company companypicc1Pro = new Company("prod").setAppId(piccProAppId).setAppKey(piccProAppKey).setApiNo("CI001002");
        companyMap.put("picc_prod", companypicc1Pro);


        String xysTestAppId = "IAU7wX73gjENadwT";
        String xysTestAppKey = "PQV2VS4hkxHoedqg2F9bPS2a9iqzOPLg";
        Company companyxys1Test = new Company("test").setAppId(xysTestAppId).setAppKey(xysTestAppKey).setApiNo("PA002001");//test
        companyMap.put("xys_test", companyxys1Test);


        String xysProdAppId = "IAZcXGhhXqucQ8Qi";
        String xysProdAppKey = "3pNigpWiC0CDIru200OrZVSC423MS5fr";
        Company companyxys1Prod = new Company("prod").setAppId(xysProdAppId).setAppKey(xysProdAppKey).setApiNo("PA002001");//test
        companyMap.put("xys_prod", companyxys1Prod);


        //华贵
        Company huaguiTest = new Company("test").setAppId("IAo3uT4MYeS4dJwE").setAppKey("FFCCgY1uurBBCEjjPhKppSkOlcMxFNCp").setApiNo("L002001");//test
        Company huaguiPro = new Company("prod").setAppId("IAfduSsHHrAs3QAL").setAppKey("YzAGWOgWvzx5CqICbXshl89XNdIPOMYc").setApiNo("L002001");//test
        companyMap.put("huagui_test", huaguiTest);
        companyMap.put("huagui_prod", huaguiPro);


        //太平财
        Company taipingcaiTest = new Company("test").setAppId("IAJC0EKBPwXbNIiV").setAppKey("4Y33AZBegvbVkaPHc69UuXeKONiP8Akl").setApiNo("PA002001");//test
        Company taipingcaiPro = new Company("prod").setAppId("IAWINkFxiGZ2EadU").setAppKey("PBY4rZJeAirtbmhaAV1rROlldyk5RVBM").setApiNo("PA002001");//test
        companyMap.put("taipingcai_test", taipingcaiTest);
        companyMap.put("taipingcai_prod", taipingcaiPro);


        //乐橙
        Company lechengTest = new Company("test").setAppId("IATkwcEoUtjLGLFe").setAppKey("4H2KSky1bgKb4oPyB7f3VvALidtOfUAd").setApiNo("CI002001");//test
        Company lechengPro = new Company("prod").setAppId("IArhWlq6OOODLSDX").setAppKey("fFJOGz2LwJxKB2yOTPynePDCJ09UopHi").setApiNo("CI002001");
        companyMap.put("lecheng_test", lechengTest);
        companyMap.put("lecheng_prod", lechengPro);


        //爱心
        Company aixinTest = new Company("test").setAppId("IAZ3h8YFrsIJqqD5").setAppKey("3nDY5lbXN0zxF1FNCO2KTUwZsFkze4T7").setApiNo("L002001");//test
        Company aixinPro = new Company("prod").setAppId("IALQR8LvduEChA6i").setAppKey("mDkNv8Z5jjVbRu3tpCgPk9o3qLE0dYUs").setApiNo("L002001");//test
        companyMap.put("aixin_test", aixinTest);
        companyMap.put("aixin_prod", aixinPro);

        //恒安
        Company haslTest = new Company("test").setAppId("IARJHLc2iQ9teyiV").setAppKey("AUj3aZmTjVrcGrZavISwQmpm6jb2FNxr").setApiNo("CI002001");//test
        Company haslPro = new Company("prod").setAppId("IAePecRASPpob4la").setAppKey("An5IBZoqBPnwguHJgDRKGzl77xq8t5Wr").setApiNo("CI002001");//test
        companyMap.put("hasl_test", haslTest);
        companyMap.put("hasl_prod", haslPro);


        Company shuidiTest = new Company("test").setAppId("IAQMOI9GEIf4P1BB").setAppKey("XkCNVEHm7hlfAftNpHPuOFulv9ex10Rf").setApiNo("PA002001");//test
        Company shuidiPro = new Company("prod").setAppId("IAfruiihrh0x327M").setAppKey("tyKpbXiCOmBRroLnphQ0RIFcvIgCjcis").setApiNo("PA002001");//test
        companyMap.put("shuidi_test", shuidiTest);
        companyMap.put("shuidi_prod", shuidiPro);


        //长生
        Company changshengTest = new Company("test").setAppId("IAo81CP0UwpGESfr").setAppKey("XkQdgnoHvxyJrJPhMokHT4AAW4PAMbeC").setApiNo("L002001");//test
        Company changshengProd = new Company("prod").setAppId("IA6K07Am7IzJ8NB8").setAppKey("qNksu1apklZkZ6gpFCZyOw8wtZuON6LY").setApiNo("L002001");//test
        companyMap.put("changsheng_test", changshengTest);
        companyMap.put("changsheng_prod", changshengProd);


        //信美
        Company xinmeiTest = new Company("test").setAppId("IAMUphmmxShTACeS").setAppKey("sCCTfokImi1BRNbWYrQW7hrJvls3sTpg").setApiNo("L003001");//test
        Company xinmeiProd = new Company("prod").setAppId("IAm8GrwKhSgu8hIv").setAppKey("R7lRminqtbpKiolb3JyhGXocMCyTozdO").setApiNo("L003001");//test
        companyMap.put("xinmei_test", xinmeiTest);
        companyMap.put("xinmei_prod", xinmeiProd);


        //同方
        Company tongfangTest = new Company("test").setAppId("IAL5apRYTNe9w7K0").setAppKey("tlDQD9lJi9HzQ8MvqibIpECHPgHvQfUt").setApiNo("L003001");//test

        Company tongfangProd = new Company("prod").setAppId("IA0Jjp0JcO6d2t9C").setAppKey("QEIDrgtS4zoreUJofnwr8YcEiyCO8oTN").setApiNo("L003001");
        companyMap.put("tongfang_test", tongfangTest);

        companyMap.put("tongfang_prod", tongfangProd);


        //长城
        Company changchengTest = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("CI003002");//test

        Company changchengProd = new Company("prod").setAppId("IAXcroKw2jn0hHK5").setAppKey("eaFbFKJ2P6AbxNhmewA1aSIMT0tr9QhW").setApiNo("CI003002");//test
        companyMap.put("changcheng_test", changchengTest);

        companyMap.put("changcheng_prod", changchengProd);


        //横琴
        Company hengqinTest = new Company("test").setAppId("IAsJvAYy1R3DBzcx").setAppKey("5bbrktJUaeBDeP5UPSZXOnXzJHAAtyPt").setApiNo("CI003001");//test
        Company hengqinProd = new Company("prod").setAppId("IA16Hi68u7oVbG3V").setAppKey("1QDLeLgrFa5McETVvbu4qxdHI0e3ebOk").setApiNo("CI003001");//test
        companyMap.put("hengqin_test", hengqinTest);
        companyMap.put("hengqin_prod", hengqinProd);

        //guangfa
        Company guangfaTest = new Company("test").setAppId("IAgYvij6WkNy54J5").setAppKey("4t1GgaXSzHOt8QZcEm3SbruM2T7zioyP").setApiNo("PA002001");//test
        Company guangfaProd = new Company("prod").setAppId("IAdpzmZDc9FRhXoY").setAppKey("pUu3cl5nuibA7Xog6oN9kedIF7X8jpO3").setApiNo("PA002001");//test
        companyMap.put("guangfa_test", guangfaTest);
        companyMap.put("guangfa_prod", guangfaProd);


        //国寿
        Company chinaLifeTest = new Company("test").setAppId("IAFrV1sUi8jqSuuz").setAppKey("84Mi8qQMsXV98USntwlzKcPmqelN6pqo").setApiNo("CI003001");//test
        companyMap.put("chinalife_test", chinaLifeTest);


        Company chinaLifeProd = new Company("prod").setAppId("IAD0VlPemmGjn7Q5").setAppKey("ulkrglqGDfobhVRJTMjX7IGaoPSq8sev").setApiNo("CI003001");//test
        companyMap.put("chinalife_prod", chinaLifeProd);


        String guolianTestAppId = "IAymNvFsGHv2AB71";
        String guolianTestAppKey = "MQwLIfyq99Ls3TtkzeCAlhBFxcXgGx1h";

        String guolianProdAppId = "IAAeBMnJKXpqzBYW";
        String guolianProdAppKey = "h8dY7qJR4PBMAedrfxoo8FXaZAtUYWFC";
        Company guoliancompanyTest0 = new Company("test").setAppId(guolianTestAppId).setAppKey(guolianTestAppKey).setApiNo("PA002001");
        Company guoliancompanyProd1 = new Company("prod").setAppId(guolianProdAppId).setAppKey(guolianProdAppKey).setApiNo("PA002001");

        companyMap.put("guolian_test", guoliancompanyTest0);
        companyMap.put("guolian_prod", guoliancompanyProd1);


        String bohaiTestAppId = "IAwDj4dscXvuaNzZ";
        String bohaiTestAppKey = "sgEJXNYVT9jQWrUtdII3fVszAmQZXEon";

        Company bohaicompanyTest0 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("L003001");
        companyMap.put("bohai_test", bohaicompanyTest0);


        String bohaiProdAppId = "IAOuoqRwbVuPmsvd";
        String bohaiProdAppKey = "5wxdvKas3vBlFsTacxL3AQisCvD6Thii";

        Company bohaicompanyProd0 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("L003001");

        companyMap.put("bohai_prod", bohaicompanyProd0);


        String taikangTestAppId = "IAiD7PZaAsogFjm0";
        String taikangTestAppKey = "rP0XB6rY4lZnvH1hxCRMUUpooalpuP99";


        String taikangProdAppId = "IA7NqIIzSpwBifJa";
        String taikangProdAppKey = "1Zon47PpwRMMx7wpueAAi5v4CnVubTUm";

        Company taikangCompanyTest1 = new Company("test").setAppId(taikangTestAppId).setAppKey(taikangTestAppKey).setApiNo("CL002001");
        companyMap.put("taikang_test", taikangCompanyTest1);


        Company taikangCompanyProd1 = new Company("prod").setAppId(taikangProdAppId).setAppKey(taikangProdAppKey).setApiNo("CL002001");
        companyMap.put("taikang_prod", taikangCompanyProd1);


        String allianzTestAppId = "IA2lQrqOem9YTAW2";
        String allianzTestAppKey = "s1nzYAiqTh2mjdn9AliiCggxUxDYVvw2";

        Company allianzCompanyTest1 = new Company("test").setAppId(allianzTestAppId).setAppKey(allianzTestAppKey).setApiNo("CI003001D");
        companyMap.put("allianz_test", allianzCompanyTest1);


        String allianzProdAppId = "IA6JNHlIiyC4nNaD";
        String allianzProdAppKey = "idkHRbOtXdGRnDTtyPDIqvZou0mu5Hor";

        Company allianzCompanyProd1 = new Company("prod").setAppId(allianzProdAppId).setAppKey(allianzProdAppKey).setApiNo("CI003001D");
        companyMap.put("allianz_prod", allianzCompanyProd1);


        String zhongyingTestAppId = "IAv79wxMlZeRb4Gv";
        String zhongyingTestAppKey = "DjWYU9kJvuoIphdfpQISwgciFIdKeSDx";

        Company zhongyingCompanyTest1 = new Company("test").setAppId(zhongyingTestAppId).setAppKey(zhongyingTestAppKey).setApiNo("CA003001");
        companyMap.put("zhongying_test", zhongyingCompanyTest1);


        String zhongyingProdAppId = "IAF4uFY5dEVcSXPZ";
        String zhongyingProdAppKey = "D6NwvLMnBT9hfp4yGoE6LV3UlS0OPhPg";

        Company zhongyingCompanyProd1 = new Company("prod").setAppId(zhongyingProdAppId).setAppKey(zhongyingProdAppKey).setApiNo("CA003001");
        companyMap.put("zhongying_prod", zhongyingCompanyProd1);


        String junlongTestAppId = "IAF5tzKjteL2SakW";
        String junlongTestAppKey = "LaCEn7D7TorGmnvgNrWkpfNihYkNVH9b";

        Company junlongCompanyTest1 = new Company("test").setAppId(junlongTestAppId).setAppKey(junlongTestAppKey).setApiNo("CA003002");
        companyMap.put("junlong_test", junlongCompanyTest1);


        String junlongProdAppId = "IAAH7aqqStXlWP8s";
        String junlongProdAppKey = "MYBAiXdCtw21sV63vqs4jUDTbNhRiwVm";

        Company junlongCompanyProd1 = new Company("prod").setAppId(junlongProdAppId).setAppKey(junlongProdAppKey).setApiNo("CA003002");
        companyMap.put("junlong_prod", junlongCompanyProd1);


        String huanghecaiTestAppId = "IAs17qcqXFobQsef";
        String huanghecaiTestAppKey = "MIaZP79moDmwDOmqO43H4IgYYoYB5lZO";

        Company huanghecaiCompanyTest1 = new Company("test").setAppId(huanghecaiTestAppId).setAppKey(huanghecaiTestAppKey).setApiNo("PA003001");
        companyMap.put("huanghecai_test", huanghecaiCompanyTest1);


        String huanghecaiProdAppId = "IAFJJRqacze9oEmF";
        String huanghecaiProdAppKey = "TQdBkrn6jfFSJkzHVrlRURq7aqSSi4zw";

        Company huanghecaiCompanyProd1 = new Company("prod").setAppId(huanghecaiProdAppId).setAppKey(huanghecaiProdAppKey).setApiNo("PA003001");
        companyMap.put("huanghecai_prod", huanghecaiCompanyProd1);


        String pingancaiTestAppId = "IAeDVzSkLJNYz8kw";
        String pingancaiTestAppKey = "6UuKnKldm2uShsByMuOn3RZcbwLiZXeF";

        Company pingancaiCompanyTest1 = new Company("test").setAppId(pingancaiTestAppId).setAppKey(pingancaiTestAppKey).setApiNo("PA003001");
        companyMap.put("pingancai_test", pingancaiCompanyTest1);


        String pingancaiProdAppId = "IAysXgrUN7PUGL5h";
        String pingancaiProdAppKey = "KedroCC5hlvnt2k2RoGaZH3Gio2jpQrx";

        Company pingancaiCompanyProd1 = new Company("prod").setAppId(pingancaiProdAppId).setAppKey(pingancaiProdAppKey).setApiNo("PA003001");
        companyMap.put("pingancai_prod", pingancaiCompanyProd1);


        String xiaokangTestAppId = "IAiD44uRBuYB0ubU";
        String xiaokangTestAppKey = "Npe5xfhoyrnLC5EAK6G07nFNnuGg5rDr";

        Company xiaokangCompanyTest1 = new Company("test").setAppId(xiaokangTestAppId).setAppKey(xiaokangTestAppKey).setApiNo("A001001");
        companyMap.put("xiaokang_test", xiaokangCompanyTest1);


        String xiaokangProdAppId = "IAmRhGT42YOSgIzF";
        String xiaokangProdAppKey = "ImkPm2QuSuc3nLnwBuQjqaoxljJiKR7Q";

        Company xiaokangCompanyProd1 = new Company("prod").setAppId(xiaokangProdAppId).setAppKey(xiaokangProdAppKey).setApiNo("PA003001");
        companyMap.put("xiaokang_prod", xiaokangCompanyProd1);


        String zhonghuiTestAppId = "IAvZcu4SCDiC0SD5";
        String zhonghuiTestAppKey = "2VSU3SUL3SiQVuo09YAKAap7sJg8nr2D";

        Company zhonghuiCompanyTest1 = new Company("test").setAppId(zhonghuiTestAppId).setAppKey(zhonghuiTestAppKey).setApiNo("A001001");
        companyMap.put("zhonghui_test", zhonghuiCompanyTest1);


        String zhonghuiProdAppId = "IAEzu9FqleqoqKt5";
        String zhonghuiProdAppKey = "tT6JoTloPbFxEU0cSudqK3Wvw3WfVK6b";

        Company zhonghuiCompanyProd1 = new Company("prod").setAppId(zhonghuiProdAppId).setAppKey(zhonghuiProdAppKey).setApiNo("A001001");
        companyMap.put("zhonghui_prod", zhonghuiCompanyProd1);


        String aigTestAppId = "IAmbaMJwZUIu1Qa5";
        String aigTestAppKey = "7YTspmt6eCnbJkoKAIkcRI47vgrfuu2k";

        Company aigCompanyTest1 = new Company("test").setAppId(aigTestAppId).setAppKey(aigTestAppKey).setApiNo("A001001");
        companyMap.put("aig_test", aigCompanyTest1);


        String taibaojianTestAppId = "IAGCTluwh7gmjUKC";
        String taibaojianTestAppKey = "lSipgy19x3Ki1O3XAbAZQWuHjHdSLp32";

        Company taibaojianCompanyTest1 = new Company("test").setAppId(taibaojianTestAppId).setAppKey(taibaojianTestAppKey).setApiNo("A001001");
        companyMap.put("taibaojiankang_test", taibaojianCompanyTest1);

        String taibaojianProdAppId = "IAn2o0UCo5uYKIjl";
        String taibaojianProdAppKey = "0j2fomzf3xwzvQkiIj6TDTuzGCSUtnQv";

        Company taibaojianCompanyProd1 = new Company("prod").setAppId(taibaojianProdAppId).setAppKey(taibaojianProdAppKey).setApiNo("A001001");
        companyMap.put("taibaojiankang_prod", taibaojianCompanyProd1);


        final JSONObject jsonObject = JSONUtil.parseObj(FileUtil.readUtf8String("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/productname/test/company.json"));


        companyMapV2.put("test", JacksonUtil.parseList(jsonObject.get("test"),Company.class));
        companyMapV2.put("prod", JacksonUtil.parseList(jsonObject.get("prod"),Company.class));

    }

    public static Company buildCompany(String name, String env, String apiNo) {
        List<Company> companyList = companyMapV2.get(env);
        final Optional<Company> first = companyList.stream().filter(x -> x.getCompanyName().contains(name)).findFirst();

        final Company company = first.get();
        company.setApiNo(apiNo);
        return company;
    }


    public static String getUrl(Company company, String env) {
        String UrlLocalTest = "-X POST http://localhost:19095/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlLocal = "-X POST http://localhost:9095/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlTest = "-X POST https://test.bee-tech.cn/api2/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String ReUrlTest = "-X POST https://test.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlProd = "-X POST https://open.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        switch (env) {
            case "dev_test":
                return UrlLocalTest;
            case "test":
                return UrlTest;
            case "real_test":
                return ReUrlTest;
            case "prod":
                return UrlProd;
            default:
                return UrlLocal;
        }
    }

}
