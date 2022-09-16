package com.productname.test;

import java.util.HashMap;
import java.util.Map;

public class CompanyData {
    private static Map<String, Company> companyMap = new HashMap<>();


    static {


        //国富人寿
        String gfTestAppId = "IAvQIEuMy6qEfkf1";
        String gfTestAppKey = "z3T1EzHGa9JKNzamAfSpqfnIbrxcfLuq";

        Company company1Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("L001002"); // test
        Company company2Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("CI003001"); // test
        Company company6Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("CI001002"); // test
        Company company3Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("MULTIPLE_LC"); // test
        Company company4Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("MULTIPLE_CM"); // test
        Company company5Test = new Company("test").setAppId(gfTestAppId).setAppKey(gfTestAppKey).setApiNo("L001001"); // test

        companyMap.put("guofu_test_" + company1Test.getApiNo(), company1Test);
        companyMap.put("guofu_test_" + company2Test.getApiNo(), company2Test);
        companyMap.put("guofu_test_" + company3Test.getApiNo(), company3Test);
        companyMap.put("guofu_test_" + company4Test.getApiNo(), company4Test);
        companyMap.put("guofu_test_" + company5Test.getApiNo(), company5Test);
        companyMap.put("guofu_test_" + company6Test.getApiNo(), company6Test);

        String gfProdAppId = "IABPOC5eNDI3ShDf";
        String gfProdAppKey = "ks9WcaAETrR8F1bLYYJvO6ud35sNUUbe";
        Company company1Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("L001002"); // prod
        Company company2Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("CI001002"); // prod
        Company company5Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("CI003001"); // prod
        Company company6Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("L003001"); // prod
        Company company3Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("MULTIPLE_LC"); // prod
        Company company4Prod = new Company("prod").setAppId(gfProdAppId).setAppKey(gfProdAppKey).setApiNo("MULTIPLE_CM"); // prod
        companyMap.put("guofu_prod_" + company1Prod.getApiNo(), company1Prod);
        companyMap.put("guofu_prod_" + company2Prod.getApiNo(), company2Prod);
        companyMap.put("guofu_prod_" + company3Prod.getApiNo(), company3Prod);
        companyMap.put("guofu_prod_" + company4Prod.getApiNo(), company4Prod);
        companyMap.put("guofu_prod_" + company5Prod.getApiNo(), company5Prod);
        companyMap.put("guofu_prod_" + company6Prod.getApiNo(), company6Prod);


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


        Company companyTest7 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("L003002");
        Company companyTest8 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("CI003002");
        Company companyTest9 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("PA003002");
        Company companyTest10 = new Company("test").setAppId(beeTestAppId).setAppKey(beeTestAppKey).setApiNo("M003002");
        companyMap.put("bee_test_" + companyTest1.getApiNo(), companyTest1);
        companyMap.put("bee_test_" + companyTest2.getApiNo(), companyTest2);
        companyMap.put("bee_test_" + companyTest3.getApiNo(), companyTest3);
        companyMap.put("bee_test_" + companyTest4.getApiNo(), companyTest4);
        companyMap.put("bee_test_" + companyTest5.getApiNo(), companyTest5);
        companyMap.put("bee_test_" + companyTest6.getApiNo(), companyTest6);
        companyMap.put("bee_test_" + companyTest7.getApiNo(), companyTest7);
        companyMap.put("bee_test_" + companyTest8.getApiNo(), companyTest8);
        companyMap.put("bee_test_" + companyTest9.getApiNo(), companyTest9);
        companyMap.put("bee_test_" + companyTest10.getApiNo(), companyTest10);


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
        Company companysun2Test = new Company("test").setAppId(sunTestAppId).setAppKey(sunTestAppKey).setApiNo("CI002001");//test
        companyMap.put("yangguang_test_" + companysun1Test.getApiNo(), companysun1Test);
        companyMap.put("yangguang_test_" + companysun2Test.getApiNo(), companysun2Test);


        String sunProdAppId = "IA61cSlFDnzhXG77";
        String sunProdAppKey = "YrFdSG7IJxxQCi0r13uqZ0KDZVTmSCfM";
        Company companysun1Prod = new Company("prod").setAppId(sunProdAppId).setAppKey(sunProdAppKey).setApiNo("L001002");//test
        Company companysun2Prod = new Company("prod").setAppId(sunProdAppId).setAppKey(sunProdAppKey).setApiNo("CI002001");//test


        companyMap.put("yangguang_prod_" + companysun1Prod.getApiNo(), companysun1Prod);
        companyMap.put("yangguang_prod_" + companysun2Prod.getApiNo(), companysun2Prod);


        //人保
        String piccTestAppId = "IAkaT9BwrrYxIg87";
        String piccTestAppKey = "bCiDyp3MLMeuEjzbBY38ERcpMSlCGGZi";
        Company companypicc1Test = new Company("test").setAppId(piccTestAppId).setAppKey(piccTestAppKey).setApiNo("CI001002");//test
        Company companypicc1Test2 = new Company("test").setAppId(piccTestAppId).setAppKey(piccTestAppKey).setApiNo("CI002001");//test
        companyMap.put("picc_test_" + companypicc1Test2.getApiNo(), companypicc1Test2);
        companyMap.put("picc_test_" + companypicc1Test.getApiNo(), companypicc1Test);
        companyMap.put("picc_dev_" + companypicc1Test.getApiNo(), companypicc1Test);


        String piccProAppId = "IAcmiZPcgGELJPcD";
        String piccProAppKey = "noRHLobfZB3MgDburG7YMUqJWUwICMSO";
        Company companypicc1Pro = new Company("prod").setAppId(piccProAppId).setAppKey(piccProAppKey).setApiNo("CI001002");
        Company companypicc1Pro1 = new Company("prod").setAppId(piccProAppId).setAppKey(piccProAppKey).setApiNo("CI002001");
        companyMap.put("picc_prod_" + companypicc1Pro.getApiNo(), companypicc1Pro);
        companyMap.put("picc_prod_" + companypicc1Pro1.getApiNo(), companypicc1Pro1);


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
        Company lechengTest2 = new Company("test").setAppId("IATkwcEoUtjLGLFe").setAppKey("4H2KSky1bgKb4oPyB7f3VvALidtOfUAd").setApiNo("PA003001");//test
        Company lechengPro = new Company("prod").setAppId("IArhWlq6OOODLSDX").setAppKey("fFJOGz2LwJxKB2yOTPynePDCJ09UopHi").setApiNo("CI002001");
        Company lechengPro2 = new Company("prod").setAppId("IArhWlq6OOODLSDX").setAppKey("fFJOGz2LwJxKB2yOTPynePDCJ09UopHi").setApiNo("PA003001");
        companyMap.put("lecheng_test_" + lechengTest.getApiNo(), lechengTest);
        companyMap.put("lecheng_test_" + lechengTest2.getApiNo(), lechengTest2);
        companyMap.put("lecheng_prod_" + lechengPro.getApiNo(), lechengPro);
        companyMap.put("lecheng_prod_" + lechengPro2.getApiNo(), lechengPro2);


        //爱心
        Company aixinTest = new Company("test").setAppId("IAZ3h8YFrsIJqqD5").setAppKey("3nDY5lbXN0zxF1FNCO2KTUwZsFkze4T7").setApiNo("L002001");//test
        Company aixinPro = new Company("prod").setAppId("IALQR8LvduEChA6i").setAppKey("mDkNv8Z5jjVbRu3tpCgPk9o3qLE0dYUs").setApiNo("L002001");//test
        companyMap.put("aixin_test_" + aixinTest.getApiNo(), aixinTest);
        companyMap.put("aixin_prod_" + aixinPro.getApiNo(), aixinPro);

        //恒安
        Company haslTest = new Company("test").setAppId("IARJHLc2iQ9teyiV").setAppKey("AUj3aZmTjVrcGrZavISwQmpm6jb2FNxr").setApiNo("CI002001");//test
        Company haslTest1 = new Company("test").setAppId("IARJHLc2iQ9teyiV").setAppKey("AUj3aZmTjVrcGrZavISwQmpm6jb2FNxr").setApiNo("CA003001");//test
        Company haslPro = new Company("prod").setAppId("IAePecRASPpob4la").setAppKey("An5IBZoqBPnwguHJgDRKGzl77xq8t5Wr").setApiNo("CI002001");//test
        Company haslPro1 = new Company("prod").setAppId("IAePecRASPpob4la").setAppKey("An5IBZoqBPnwguHJgDRKGzl77xq8t5Wr").setApiNo("CA003001");//test
        companyMap.put("hasl_test_" + haslTest.getApiNo(), haslTest);
        companyMap.put("hasl_test_" + haslTest1.getApiNo(), haslTest1);
        companyMap.put("hasl_prod_" + haslPro.getApiNo(), haslPro);
        companyMap.put("hasl_prod_" + haslPro1.getApiNo(), haslPro1);


        Company shuidiTest = new Company("test").setAppId("IAQMOI9GEIf4P1BB").setAppKey("XkCNVEHm7hlfAftNpHPuOFulv9ex10Rf").setApiNo("PA002001");//test
        Company shuidiPro = new Company("prod").setAppId("IAfruiihrh0x327M").setAppKey("tyKpbXiCOmBRroLnphQ0RIFcvIgCjcis").setApiNo("PA002001");//test
        companyMap.put("shuidi_test_" + shuidiTest.getApiNo(), shuidiTest);
        companyMap.put("shuidi_prod_" + shuidiPro.getApiNo(), shuidiPro);


        //长生
        Company changshengTest = new Company("test").setAppId("IAo81CP0UwpGESfr").setAppKey("XkQdgnoHvxyJrJPhMokHT4AAW4PAMbeC").setApiNo("L002001");//test
        Company changshengProd = new Company("prod").setAppId("IA6K07Am7IzJ8NB8").setAppKey("qNksu1apklZkZ6gpFCZyOw8wtZuON6LY").setApiNo("L002001");//test
        companyMap.put("changsheng_test_" + changshengTest.getApiNo(), changshengTest);
        companyMap.put("changsheng_prod_" + changshengProd.getApiNo(), changshengProd);


        //信美
        Company xinmeiTest = new Company("test").setAppId("IAMUphmmxShTACeS").setAppKey("sCCTfokImi1BRNbWYrQW7hrJvls3sTpg").setApiNo("L003001");//test
        Company xinmeiProd = new Company("prod").setAppId("IAm8GrwKhSgu8hIv").setAppKey("R7lRminqtbpKiolb3JyhGXocMCyTozdO").setApiNo("L003001");//test
        companyMap.put("xinmei_test_" + xinmeiTest.getApiNo(), xinmeiTest);
        companyMap.put("xinmei_prod_" + xinmeiProd.getApiNo(), xinmeiProd);


        //同方
        Company tongfangTest = new Company("test").setAppId("IAL5apRYTNe9w7K0").setAppKey("tlDQD9lJi9HzQ8MvqibIpECHPgHvQfUt").setApiNo("L003001");//test
        Company tongfangProd = new Company("prod").setAppId("IA0Jjp0JcO6d2t9C").setAppKey("QEIDrgtS4zoreUJofnwr8YcEiyCO8oTN").setApiNo("L003001");//test
        companyMap.put("tongfang_test_" + tongfangTest.getApiNo(), tongfangTest);
        companyMap.put("tongfang_prod_" + tongfangProd.getApiNo(), tongfangProd);


        //长城
        Company changchengTest = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("CI003002");//test
        Company changchengTest1 = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("L003002");//test
        Company changchengTest2 = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("PA003002");//test
        Company changchengTest3 = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("M003002");//test
        Company changchengTest4 = new Company("test").setAppId("IAQf1SLD9eFmxbiQ").setAppKey("Y4oodXwrAKBLQkGMtaX4Kv4CoIOi1XV5").setApiNo("CL001001");//test
        Company changchengProd = new Company("prod").setAppId("IAXcroKw2jn0hHK5").setAppKey("eaFbFKJ2P6AbxNhmewA1aSIMT0tr9QhW").setApiNo("CI003002");//test
        Company changchengProd1 = new Company("prod").setAppId("IAXcroKw2jn0hHK5").setAppKey("eaFbFKJ2P6AbxNhmewA1aSIMT0tr9QhW").setApiNo("CL001001");//test
        companyMap.put("changcheng_test_" + changchengTest.getApiNo(), changchengTest);
        companyMap.put("changcheng_test_" + changchengTest1.getApiNo(), changchengTest1);
        companyMap.put("changcheng_test_" + changchengTest2.getApiNo(), changchengTest2);
        companyMap.put("changcheng_test_" + changchengTest3.getApiNo(), changchengTest3);
        companyMap.put("changcheng_test_" + changchengTest4.getApiNo(), changchengTest4);
        companyMap.put("changcheng_test_" + changchengTest.getApiNo(), changchengTest);
        companyMap.put("changcheng_prod_" + changchengProd.getApiNo(), changchengProd);
        companyMap.put("changcheng_prod_" + changchengProd1.getApiNo(), changchengProd1);


        //横琴
        Company hengqinTest = new Company("test").setAppId("IAsJvAYy1R3DBzcx").setAppKey("5bbrktJUaeBDeP5UPSZXOnXzJHAAtyPt").setApiNo("CI003001");//test
        Company hengqinProd = new Company("prod").setAppId("IA16Hi68u7oVbG3V").setAppKey("1QDLeLgrFa5McETVvbu4qxdHI0e3ebOk").setApiNo("CI003001");//test
        companyMap.put("hengqin_test_" + hengqinTest.getApiNo(), hengqinTest);
        companyMap.put("hengqin_prod_" + hengqinProd.getApiNo(), hengqinProd);

        //guangfa
        Company guangfaTest = new Company("test").setAppId("IAgYvij6WkNy54J5").setAppKey("4t1GgaXSzHOt8QZcEm3SbruM2T7zioyP").setApiNo("PA002001");//test
        Company guangfaProd = new Company("prod").setAppId("IAdpzmZDc9FRhXoY").setAppKey("pUu3cl5nuibA7Xog6oN9kedIF7X8jpO3").setApiNo("PA002001");//test
        companyMap.put("guangfa_test_" + guangfaTest.getApiNo(), guangfaTest);
        companyMap.put("guangfa_prod_" + guangfaProd.getApiNo(), guangfaProd);


        //国寿
        Company chinaLifeTest = new Company("test").setAppId("IAFrV1sUi8jqSuuz").setAppKey("84Mi8qQMsXV98USntwlzKcPmqelN6pqo").setApiNo("CI003001");//test
        companyMap.put("chinalife_test_" + chinaLifeTest.getApiNo(), chinaLifeTest);


        Company chinaLifeProd = new Company("prod").setAppId("IAD0VlPemmGjn7Q5").setAppKey("ulkrglqGDfobhVRJTMjX7IGaoPSq8sev").setApiNo("CI003001");//test
        companyMap.put("chinalife_prod_" + chinaLifeProd.getApiNo(), chinaLifeProd);



        String guolianTestAppId = "IAymNvFsGHv2AB71";
        String guolianTestAppKey = "MQwLIfyq99Ls3TtkzeCAlhBFxcXgGx1h";

        String guolianProdAppId = "IAAeBMnJKXpqzBYW";
        String guolianProdAppKey = "h8dY7qJR4PBMAedrfxoo8FXaZAtUYWFC";
        Company guoliancompanyTest0 = new Company("test").setAppId(guolianTestAppId).setAppKey(guolianTestAppKey).setApiNo("PA002001");
        Company guoliancompanyTest1 = new Company("test").setAppId(guolianTestAppId).setAppKey(guolianTestAppKey).setApiNo("L002001");
        Company guoliancompanyTest3 = new Company("test").setAppId(guolianTestAppId).setAppKey(guolianTestAppKey).setApiNo("CI002001");
        Company guoliancompanyTest4 = new Company("test").setAppId(guolianTestAppId).setAppKey(guolianTestAppKey).setApiNo("M002001");


        Company guoliancompanyProd1 = new Company("prod").setAppId(guolianProdAppId).setAppKey(guolianProdAppKey).setApiNo("PA002001");
        Company guoliancompanyProd2 = new Company("prod").setAppId(guolianProdAppId).setAppKey(guolianProdAppKey).setApiNo("L002001");
        Company guoliancompanyProd3 = new Company("prod").setAppId(guolianProdAppId).setAppKey(guolianProdAppKey).setApiNo("CI002001");
        Company guoliancompanyProd4 = new Company("prod").setAppId(guolianProdAppId).setAppKey(guolianProdAppKey).setApiNo("M002001");

        companyMap.put("guolian_test_" + guoliancompanyTest0.getApiNo(), guoliancompanyTest0);
        companyMap.put("guolian_test_" + guoliancompanyTest1.getApiNo(), guoliancompanyTest1);
        companyMap.put("guolian_test_" + guoliancompanyTest3.getApiNo(), guoliancompanyTest3);
        companyMap.put("guolian_test_" + guoliancompanyTest4.getApiNo(), guoliancompanyTest4);
        companyMap.put("guolian_prod_" + guoliancompanyProd1.getApiNo(), guoliancompanyProd1);
        companyMap.put("guolian_prod_" + guoliancompanyProd2.getApiNo(), guoliancompanyProd2);
        companyMap.put("guolian_prod_" + guoliancompanyProd3.getApiNo(), guoliancompanyProd3);
        companyMap.put("guolian_prod_" + guoliancompanyProd4.getApiNo(), guoliancompanyProd4);


        String bohaiTestAppId = "IAwDj4dscXvuaNzZ";
        String bohaiTestAppKey = "sgEJXNYVT9jQWrUtdII3fVszAmQZXEon";

        Company bohaicompanyTest0 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("L003001");
        Company bohaicompanyTest1 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("M003001");
        Company bohaicompanyTest3 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("CI003001");
        Company bohaicompanyTest4 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("CL001001");
        Company bohaicompanyTest5 = new Company("test").setAppId(bohaiTestAppId).setAppKey(bohaiTestAppKey).setApiNo("PA003001");


        companyMap.put("bohai_test_" + bohaicompanyTest0.getApiNo(), bohaicompanyTest0);
        companyMap.put("bohai_test_" + bohaicompanyTest1.getApiNo(), bohaicompanyTest1);
        companyMap.put("bohai_test_" + bohaicompanyTest3.getApiNo(), bohaicompanyTest3);
        companyMap.put("bohai_test_" + bohaicompanyTest4.getApiNo(), bohaicompanyTest4);
        companyMap.put("bohai_test_" + bohaicompanyTest5.getApiNo(), bohaicompanyTest5);


        String bohaiProdAppId = "IAOuoqRwbVuPmsvd";
        String bohaiProdAppKey = "5wxdvKas3vBlFsTacxL3AQisCvD6Thii";

        Company bohaicompanyProd0 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("L003001");
        Company bohaicompanyProd1 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("M003001");
        Company bohaicompanyProd3 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("CI003001");
        Company bohaicompanyProd4 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("CL001001");
        Company bohaicompanyProd5 = new Company("prod").setAppId(bohaiProdAppId).setAppKey(bohaiProdAppKey).setApiNo("PA003001");


        companyMap.put("bohai_prod_" + bohaicompanyProd0.getApiNo(), bohaicompanyProd0);
        companyMap.put("bohai_prod_" + bohaicompanyProd1.getApiNo(), bohaicompanyProd1);
        companyMap.put("bohai_prod_" + bohaicompanyProd3.getApiNo(), bohaicompanyProd3);
        companyMap.put("bohai_prod_" + bohaicompanyProd4.getApiNo(), bohaicompanyProd4);
        companyMap.put("bohai_prod_" + bohaicompanyProd5.getApiNo(), bohaicompanyProd5);





        String taikangTestAppId  = "IAiD7PZaAsogFjm0";
        String taikangTestAppKey  = "rP0XB6rY4lZnvH1hxCRMUUpooalpuP99";


        String taikangProdAppId = "IA7NqIIzSpwBifJa";
        String  taikangProdAppKey= "1Zon47PpwRMMx7wpueAAi5v4CnVubTUm";

        Company taikangCompanyTest1 = new Company("test").setAppId(taikangTestAppId).setAppKey(taikangTestAppKey).setApiNo("CL002001");
        companyMap.put("taikang_test_" + taikangCompanyTest1.getApiNo(), taikangCompanyTest1);



        Company taikangCompanyProd1 = new Company("prod").setAppId(taikangProdAppId).setAppKey(taikangProdAppKey).setApiNo("CL002001");
        companyMap.put("taikang_prod_" + taikangCompanyProd1.getApiNo(), taikangCompanyProd1);




        String allianzTestAppId = "IA2lQrqOem9YTAW2";
        String allianzTestAppKey = "s1nzYAiqTh2mjdn9AliiCggxUxDYVvw2";

        Company allianzCompanyTest1 = new Company("test").setAppId(allianzTestAppId).setAppKey(allianzTestAppKey).setApiNo("CI003001D");
        companyMap.put("allianz_test_" + allianzCompanyTest1.getApiNo(), allianzCompanyTest1);


        String allianzProdAppId = "IA6JNHlIiyC4nNaD";
        String allianzProdAppKey = "idkHRbOtXdGRnDTtyPDIqvZou0mu5Hor";

        Company allianzCompanyProd1 = new Company("prod").setAppId(allianzProdAppId).setAppKey(allianzProdAppKey).setApiNo("CI003001D");
        companyMap.put("allianz_prod_" + allianzCompanyProd1.getApiNo(), allianzCompanyProd1);



        String zhongyingTestAppId = "IAv79wxMlZeRb4Gv";
        String zhongyingTestAppKey = "DjWYU9kJvuoIphdfpQISwgciFIdKeSDx";

        Company zhongyingCompanyTest1 = new Company("test").setAppId(zhongyingTestAppId).setAppKey(zhongyingTestAppKey).setApiNo("CA003001");
        companyMap.put("zhongying_test_" + zhongyingCompanyTest1.getApiNo(), zhongyingCompanyTest1);


        String zhongyingProdAppId = "IAF4uFY5dEVcSXPZ";
        String zhongyingProdAppKey = "D6NwvLMnBT9hfp4yGoE6LV3UlS0OPhPg";

        Company zhongyingCompanyProd1 = new Company("prod").setAppId(zhongyingProdAppId).setAppKey(zhongyingProdAppKey).setApiNo("CA003001");
        companyMap.put("zhongying_prod_" + zhongyingCompanyProd1.getApiNo(), zhongyingCompanyProd1);




        String junlongTestAppId = "IAF5tzKjteL2SakW";
        String junlongTestAppKey = "LaCEn7D7TorGmnvgNrWkpfNihYkNVH9b";

        Company junlongCompanyTest1 = new Company("test").setAppId(junlongTestAppId).setAppKey(junlongTestAppKey).setApiNo("CA003002");
        companyMap.put("junlong_test_" + junlongCompanyTest1.getApiNo(), junlongCompanyTest1);


        String junlongProdAppId = "IAAH7aqqStXlWP8s";
        String junlongProdAppKey = "MYBAiXdCtw21sV63vqs4jUDTbNhRiwVm";

        Company junlongCompanyProd1 = new Company("prod").setAppId(junlongProdAppId).setAppKey(junlongProdAppKey).setApiNo("CA003002");
        companyMap.put("junlong_prod_" + junlongCompanyProd1.getApiNo(), junlongCompanyProd1);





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

        String ReUrlTest = "-X POST https://test.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        String UrlProd = "-X POST https://open.bee-tech.cn/api/v1/risk/TKE/" + company.getApiNo() + "/appid/" + company.getAppId();

        switch (env) {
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
