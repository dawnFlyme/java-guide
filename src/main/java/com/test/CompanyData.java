package com.test;

import java.util.HashMap;
import java.util.Map;

public class CompanyData {
    private static Map<String, Company> companyMap = new HashMap<>();


    static {

        //国富人寿
        String gfTestAppId = "IAvQIEuMy6qEfkf1";
        String gfTestAppKey = "z3T1EzHGa9JKNzamAfSpqfnIbrxcfLuq";

        Company company1Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("L001002"); // test
        Company company2Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("CI001002"); // test
        Company company3Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("MULTIPLE_LC"); // test
        Company company4Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("MULTIPLE_CM"); // test
        Company company5Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("L001001"); // test

        companyMap.put("guofu_test_" + company1Test.getApiNo(), company1Test);
        companyMap.put("guofu_test_" + company2Test.getApiNo(), company2Test);
        companyMap.put("guofu_test_" + company3Test.getApiNo(), company3Test);
        companyMap.put("guofu_test_" + company4Test.getApiNo(), company4Test);
        companyMap.put("guofu_test_" + company5Test.getApiNo(), company5Test);

        String gfProdAppId = "IABPOC5eNDI3ShDf";
        String gfProdAppKey = "ks9WcaAETrR8F1bLYYJvO6ud35sNUUbe";
        Company company1Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("L001002"); // prod
        Company company2Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("CI001002"); // prod
        Company company3Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("MULTIPLE_LC"); // prod
        Company company4Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("MULTIPLE_CM"); // prod
        companyMap.put("guofu_prod_" + company1Prod.getApiNo(), company1Prod);
        companyMap.put("guofu_prod_" + company2Prod.getApiNo(), company2Prod);
        companyMap.put("guofu_prod_" + company3Prod.getApiNo(), company3Prod);
        companyMap.put("guofu_prod_" + company4Prod.getApiNo(), company4Prod);


        //恒安标准
        String haTestAppId = "IAhMnjg6H6J8YGNq";
        String haTestAppKey = "4WXCuVEJT11BgMmocVumIuM3TaCnoiUf";
        Company companyHa3Test = new Company("test").setAppId(haTestAppId).setAppKey(haTestAppKey).setApiNo("MULTIPLE_LPCM");//test
        Company companyHa1Test = new Company("test").setAppId(haTestAppId).setAppKey(haTestAppKey).setApiNo("MULTIPLE_LPCM_V2");//test
        Company companyHa2Test = new Company("test").setAppId(haTestAppId).setAppKey(haTestAppKey).setApiNo("M001002");//test
        companyMap.put("hengan_test_" + companyHa2Test.getApiNo(), companyHa2Test);
        companyMap.put("hengan_test_" + companyHa1Test.getApiNo(), companyHa1Test);
        companyMap.put("hengan_test_" + companyHa3Test.getApiNo(), companyHa3Test);


        String haProdAppId = "IA1CQG0oGsQ5Jr4d";
        String haProdAppKey = "79ESI3Zu4vYpNIcoK4S110S1saqsiARb";
        Company companyHa1Prod = new Company("prod").setAppId(haProdAppId).setAppKey(haProdAppKey).setApiNo("MULTIPLE_LPCM_V2");//prod
        companyMap.put("hengan_prod_" + companyHa1Prod.getApiNo(), companyHa1Prod);


        //bee
        String beeTestAppId = "IAo81CP0UwpGESfr";
        String beeTestAppKey = "XkQdgnoHvxyJrJPhMokHT4AAW4PAMbeC";
        Company companyTest1 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("L001001");
        Company companyTest2 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("OP002001");
        Company companyTest3 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("L003001");
        Company companyTest4 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("CI003001");
        Company companyTest5 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("PA003001");
        Company companyTest6 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("M003001");
        companyMap.put("bee_test_" + companyTest1.getApiNo(), companyTest1);
        companyMap.put("bee_test_" + companyTest2.getApiNo(), companyTest2);
        companyMap.put("bee_test_" + companyTest3.getApiNo(), companyTest3);
        companyMap.put("bee_test_" + companyTest4.getApiNo(), companyTest4);
        companyMap.put("bee_test_" + companyTest5.getApiNo(), companyTest5);
        companyMap.put("bee_test_" + companyTest6.getApiNo(), companyTest6);


        String beeProdAppId = "IAd5113cf0";
        String beeProdAppKey = "36dd404047820177872f8f1d37b7730e";
        Company company0 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("L001001");
        Company company1 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("L001002");
        Company company3 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("MULTIPLE_LC");
        Company company4 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("MULTIPLE_CM");
        Company company5 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("MULTIPLE_LPCM_V2");
        Company company6 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("M001002");
        Company company7 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("L001001");
        Company company8 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("CI001002");
        Company company9 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("PA001002");

        Company company11 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("PA002001");
        Company company12 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("L002001");
        Company company13 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("CI002001");
        Company company14 = new Company("prod").setAppId(beeProdAppId).setAppKey(beeProdAppKey).setApiNo("M002001");

        companyMap.put("bee_prod_" + company0.getApiNo(), company0);
        companyMap.put("bee_prod_" + company1.getApiNo(), company1);
        companyMap.put("bee_prod_" + company3.getApiNo(), company3);
        companyMap.put("bee_prod_" + company4.getApiNo(), company4);
        companyMap.put("bee_prod_" + company5.getApiNo(), company5);
        companyMap.put("bee_prod_" + company6.getApiNo(), company6);
        companyMap.put("bee_prod_" + company7.getApiNo(), company7);
        companyMap.put("bee_prod_" + company8.getApiNo(), company8);
        companyMap.put("bee_prod_" + company9.getApiNo(), company9);
        companyMap.put("bee_prod_" + company11.getApiNo(), company11);
        companyMap.put("bee_prod_" + company12.getApiNo(), company12);
        companyMap.put("bee_prod_" + company13.getApiNo(), company13);
        companyMap.put("bee_prod_" + company14.getApiNo(), company14);


        //Iyunbao
        String iybTestAppId = "IAo4iX0j0zI0EwdP";
        String iybTestAppKey = "o2DN7eymCc8vIs6p1vPqvDhyyU7LJHSk";
        Company companyiyb1Test = new Company("test").setAppId(iybTestAppId).setAppKey(iybTestAppKey).setApiNo("PA001002");//test
        companyMap.put("iyunbao_test_" + companyiyb1Test.getApiNo(), companyiyb1Test);


        //阳光
        String sunTestAppId = "IAyCEwTjcgjjzz1V";
        String sunTestAppKey = "r3ehbErK6ydAMWdq4LeB9qnPYgVrc6lZ";
        Company companysun1Test = new Company("test").setAppId(sunTestAppId).setAppKey(sunTestAppKey).setApiNo("L001002");//test
        companyMap.put("yangguang_test_" + companysun1Test.getApiNo(), companysun1Test);


        //人保
        String piccTestAppId = "IAkaT9BwrrYxIg87";
        String piccTestAppKey = "bCiDyp3MLMeuEjzbBY38ERcpMSlCGGZi";
        Company companypicc1Test = new Company("test").setAppId(piccTestAppId).setAppKey(piccTestAppKey).setApiNo("CI001002");//test
        companyMap.put("picc_test_" + companypicc1Test.getApiNo(), companypicc1Test);
        companyMap.put("picc_dev_" + companypicc1Test.getApiNo(), companypicc1Test);


        String piccProAppId = "IAcmiZPcgGELJPcD";
        String piccProAppKey = "noRHLobfZB3MgDburG7YMUqJWUwICMSO";
        Company companypicc1Pro = new Company("prod").setAppId(piccProAppId).setAppKey(piccProAppKey).setApiNo("CI001002");//test
        companyMap.put("picc_prod_" + companypicc1Pro.getApiNo(), companypicc1Pro);


        String xysTestAppId = "IAU7wX73gjENadwT";
        String xysTestAppKey = "PQV2VS4hkxHoedqg2F9bPS2a9iqzOPLg";
        Company companyxys1Test = new Company("test").setAppId(xysTestAppId).setAppKey(xysTestAppKey).setApiNo("PA002001");//test
        Company companyxys1Dev = new Company("dev").setAppId(xysTestAppId).setAppKey(xysTestAppKey).setApiNo("PA002001");//test
        companyMap.put("xys_test_" + companyxys1Test.getApiNo(), companyxys1Test);
        companyMap.put("xys_test_L002001", companyxys1Test);
        companyMap.put("xys_test_CI002001", companyxys1Test);
        companyMap.put("xys_test_M002001", companyxys1Test);
        companyMap.put("xys_dev_" + companyxys1Test.getApiNo(), companyxys1Dev);


        String xysProdAppId = "IAZcXGhhXqucQ8Qi";
        String xysProdAppKey = "3pNigpWiC0CDIru200OrZVSC423MS5fr";
        Company companyxys1Prod = new Company("prod").setAppId(xysProdAppId).setAppKey(xysProdAppKey).setApiNo("PA002001");//test
        companyMap.put("xys_prod_CI002001", companyxys1Prod);
        companyMap.put("xys_prod_M002001", companyxys1Prod);


        //华贵
        Company huaguiTest = new Company("test").setAppId("IAo3uT4MYeS4dJwE").setAppKey("FFCCgY1uurBBCEjjPhKppSkOlcMxFNCp").setApiNo("L002001");//test
        Company huaguiPro = new Company("prod").setAppId("IAfduSsHHrAs3QAL").setAppKey("YzAGWOgWvzx5CqICbXshl89XNdIPOMYc").setApiNo("L002001");//test
        companyMap.put("huagui_test_" + huaguiTest.getApiNo(), huaguiTest);
        companyMap.put("huagui_prod_" + huaguiPro.getApiNo(), huaguiPro);


        //太平财
        Company taipingcaiTest = new Company("test").setAppId("IAJC0EKBPwXbNIiV").setAppKey("4Y33AZBegvbVkaPHc69UuXeKONiP8Akl").setApiNo("PA002001");//test
        Company taipingcaiPro = new Company("prod").setAppId("IAWINkFxiGZ2EadU").setAppKey("PBY4rZJeAirtbmhaAV1rROlldyk5RVBM").setApiNo("PA002001");//test
        companyMap.put("taipingcai_test_" + taipingcaiTest.getApiNo(), taipingcaiTest);
        companyMap.put("taipingcai_prod_" + taipingcaiPro.getApiNo(), taipingcaiPro);


        //乐橙
        Company lechengTest = new Company("test").setAppId("IATkwcEoUtjLGLFe").setAppKey("4H2KSky1bgKb4oPyB7f3VvALidtOfUAd").setApiNo("CI002001");//test
        Company lechengPro = new Company("prod").setAppId("IArhWlq6OOODLSDX").setAppKey("fFJOGz2LwJxKB2yOTPynePDCJ09UopHi").setApiNo("CI002001");//test
        companyMap.put("lecheng_test_" + lechengTest.getApiNo(), lechengTest);
        companyMap.put("lecheng_prod_" + lechengPro.getApiNo(), lechengPro);


        //爱心
        Company aixinTest = new Company("test").setAppId("IAZ3h8YFrsIJqqD5").setAppKey("3nDY5lbXN0zxF1FNCO2KTUwZsFkze4T7").setApiNo("L002001");//test
        Company aixinPro = new Company("prod").setAppId("IALQR8LvduEChA6i").setAppKey("mDkNv8Z5jjVbRu3tpCgPk9o3qLE0dYUs").setApiNo("L002001");//test
        companyMap.put("aixin_test_" + aixinTest.getApiNo(), aixinTest);
        companyMap.put("aixin_prod_" + aixinPro.getApiNo(), aixinPro);

        //恒安
        Company haslTest = new Company("test").setAppId("IARJHLc2iQ9teyiV").setAppKey("AUj3aZmTjVrcGrZavISwQmpm6jb2FNxr").setApiNo("CI002001");//test
        Company haslPro = new Company("prod").setAppId("IAePecRASPpob4la").setAppKey("An5IBZoqBPnwguHJgDRKGzl77xq8t5Wr").setApiNo("CI002001");//test
        companyMap.put("hasl_test_" + haslTest.getApiNo(), haslTest);
        companyMap.put("hasl_prod_" + haslPro.getApiNo(), haslPro);


    }

    public static Company buildCompany(String name, String env, String apiNo) {
        String key = name + "_" + env + "_" + apiNo;
        Company company = companyMap.get(key);
        company.setApiNo(apiNo);
        return company;
    }


    public static String getUrl(Company company, String env) {
        String UrlLocal = "-X POST http://localhost:9095/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlTest = "-X POST https://test.bee-tech.cn/api2/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlProd = "-X POST https://open.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        switch (env) {
            case "test":
                return UrlTest;
            case "prod":
                return UrlProd;
            default:
                return UrlLocal;
        }
    }

}
