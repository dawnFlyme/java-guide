package com.test.multiple_v001002;

import com.test.People;

import java.util.ArrayList;
import java.util.List;

public class MultipleV001002Data {

    public static List<People> peopleList = new ArrayList<>();

    public static List<People> lingtuTestList = new ArrayList<>();


    public static List<People> guoFuList = new ArrayList<>();


    static {

        //福建数据
        peopleList.add(new People().setIdMd5("7cf60a1a57d236cf4dc366487980418c").setNameMd5("65641ff4c50767898de3dbfa57b1f947")
                .setPhoneMd5("5a0eb9705d051bdf11cd1c6bb98f516b").setBirthday("1985/09/23").setInsureProvince("35").setQueryTime("2019/10/20").setSex("0"));

        //四川数据
        peopleList.add(new People().setIdMd5("0192ef3eb6f0ef58a82a2fff5f3726cf").setNameMd5("00ec211e680669a0cc74aced9a7f1bdc")
                .setPhoneMd5("41cb904be7971e7cfae7837aca3c356a").setBirthday("1990/12/01").setInsureProvince("51").setQueryTime("2019/11/28").setSex("1"));

        //重庆数据
        peopleList.add(new People().setIdMd5("85886dd9d2cc98b1e4211f40fa513801").setNameMd5("f935520bc5b32e881d02fffdc4cd8ba9")
                .setPhoneMd5("64db7f38e0d1b15fe637e1bdaba43c7a").setBirthday("1988/10/08").setInsureProvince("50").setQueryTime("2019/11/28").setSex("0"));


        //非当地数据源数据
        peopleList.add(new People().setIdMd5("4787f8c19b17b43b1fbb85160ad257e4").setNameMd5("3321e36178307fedc6caf77186efbf06")
                .setPhoneMd5("e7154deb0e73396847fd2806e2e22b90").setBirthday("1990/05/06").setInsureProvince("14").setQueryTime("2020/04/01").setSex("0"));

        peopleList.add(new People().setIdMd5("9ae78dc6e31ba6027d89b9a89bb8cfef").setNameMd5("3cc684e811b3c6d721f260baa4eddb6a")
                .setPhoneMd5("2e0197da9c036d08c99306f886b203c5").setBirthday("1985/10/02").setInsureProvince("21").setQueryTime("2019/10/09").setSex("0"));


        peopleList.add(new People().setIdMd5("0eee1b6c81f59dcdd3b112c5587aacd9").setNameMd5("8a94a53ba4a3aecbb58641b6597fa77e")
                .setPhoneMd5("12ad18318586ef497cceee2076545600").setBirthday("1981/08/04").setInsureProvince("44").setQueryTime("2019/7/19").setSex("0"));

//
//        lingtuTestList.add(new People().setIdMd5("8e98cca44a9655aa632632c2f99969e4").setNameMd5("5fffacd2f76534661c278f9d98cb772a")
//                .setPhoneMd5("5fffacd2f76534661c278f9d98cb772a").setBirthday("1981/04/08").setInsureProvince("51").setQueryTime("2019/7/19").setSex("0"));
//
//
//        lingtuTestList.add(new People().setIdMd5("ab66f57400a66d4cabe152b7ff165ba9").setNameMd5("b0293f20f330286392213be4db7c256f")
//                .setPhoneMd5("b0293f20f330286392213be4db7c256f").setBirthday("1981/04/08").setInsureProvince("51").setQueryTime("2019/7/19").setSex("0"));
//
//
//        lingtuTestList.add(new People().setIdMd5("7db659e03a73db9de31e194053f6474d").setNameMd5("ef0f9165639a6ad10dbda4e7e2b6d766")
//                .setPhoneMd5("ef0f9165639a6ad10dbda4e7e2b6d766").setBirthday("1981/04/08").setInsureProvince("42").setQueryTime("2019/7/19").setSex("0"));
//
//
//        lingtuTestList.add(new People().setIdMd5("db6a31b9104897029b3e005de9c31390").setNameMd5("f077e592b4707087bf5a21b2ac6136a7")
//                .setPhoneMd5("f077e592b4707087bf5a21b2ac6136a7").setBirthday("1981/04/08").setInsureProvince("42").setQueryTime("2019/7/19").setSex("0"));


//        lingtuTestList.add(new People().setIdMd5("3884578ed9a69e305868fcce79476f34").setNameMd5("d77f9b9c50f290763e01fed28e3fa0e7")
//                .setPhoneMd5("d77f9b9c50f290763e01fed28e3fa0e7").setBirthday("1981/04/08").setInsureProvince("12").setQueryTime("2019/7/19").setSex("0"));
//
//        lingtuTestList.add(new People().setIdMd5("b9e27de2add34bf27cb4db8029c61f24").setNameMd5("f87d1e155d761c6d0174ac7faa8f89b0")
//                .setPhoneMd5("f87d1e155d761c6d0174ac7faa8f89b0").setBirthday("1981/04/08").setInsureProvince("12").setQueryTime("2019/7/19").setSex("0"));


//         lingtuTestList.add(new People().setIdMd5("952251bac8cced16c6f21d706dd35332").setNameMd5("890dd17731ba367f0bdd238a0c88cc92")
//                .setPhoneMd5("890dd17731ba367f0bdd238a0c88cc92").setBirthday("1981/04/08").setInsureProvince("15").setQueryTime("2019/7/19").setSex("0"));
//
//        lingtuTestList.add(new People().setIdMd5("36ba48cf7c09f39ac624e38d7cb45207").setNameMd5("40118879302b80e061b3e96fd034a6bc")
//                .setPhoneMd5("40118879302b80e061b3e96fd034a6bc").setBirthday("1981/04/08").setInsureProvince("15").setQueryTime("2019/7/19").setSex("0"));


//         lingtuTestList.add(new People().setIdMd5("125d23ae06b556b553035c1bc3ce55d5").setNameMd5("396184372b22c1cfb5310ba6bb729b1a")
//                .setPhoneMd5("396184372b22c1cfb5310ba6bb729b1a").setBirthday("1981/04/08").setInsureProvince("21").setQueryTime("2019/7/19").setSex("0"));
//
//        lingtuTestList.add(new People().setIdMd5("50a88ada067535833318501b9e2cf994").setNameMd5("bd8596b2ac06392daee8b83a75b74fe0")
//                .setPhoneMd5("bd8596b2ac06392daee8b83a75b74fe0").setBirthday("1981/04/08").setInsureProvince("21").setQueryTime("2019/7/19").setSex("0"));

//    lingtuTestList.add(new People().setIdMd5("2c5ed6404cb3b17ee95d5564939ac7d3").setNameMd5("c8f51bc626b85a544f5b7427a2ca2f5c")
//                .setPhoneMd5("c8f51bc626b85a544f5b7427a2ca2f5c").setBirthday("1981/04/08").setInsureProvince("41").setQueryTime("2019/7/19").setSex("0"));
//
//        lingtuTestList.add(new People().setIdMd5("6ac11e4d9a4ac9c2058f22ef899ae30c").setNameMd5("c763f1d9d88094b640ceccb209c8dd71")
//                .setPhoneMd5("c763f1d9d88094b640ceccb209c8dd71").setBirthday("1981/04/08").setInsureProvince("41").setQueryTime("2019/7/19").setSex("0"));
//

//    lingtuTestList.add(new People().setIdMd5("4d3bbf2615224a6c63f4cf4d629bcea7").setNameMd5("6631a5349e45a2008ce3423594685594")
//                .setPhoneMd5("6631a5349e45a2008ce3423594685594").setBirthday("1981/04/08").setInsureProvince("45").setQueryTime("2019/7/19").setSex("0"));
//
//        lingtuTestList.add(new People().setIdMd5("213927292afa9376a2d3fe2a6751f353").setNameMd5("5a22d370f64e1da9ebc0f8865494c3ff")
//                .setPhoneMd5("5a22d370f64e1da9ebc0f8865494c3ff").setBirthday("1981/04/08").setInsureProvince("45").setQueryTime("2019/7/19").setSex("0"));

        lingtuTestList.add(new People().setIdMd5("bcd86010282a565c2f5375f142ef7d51").setNameMd5("52a4a7ccb81366f4995a3318fdf59bfa")
                .setPhoneMd5("52a4a7ccb81366f4995a3318fdf59bfa").setBirthday("1981/04/08").setInsureProvince("50").setQueryTime("2019/7/19").setSex("0"));

        lingtuTestList.add(new People().setIdMd5("2c79ad14a385a03e3139578e9b540bda").setNameMd5("dd3be13a7408d902a8cd25cddd8a3eb1")
                .setPhoneMd5("dd3be13a7408d902a8cd25cddd8a3eb1").setBirthday("1981/04/08").setInsureProvince("50").setQueryTime("2019/7/19").setSex("0"));





        //福建数据
        guoFuList.add(new People().setIdMd5("7cf60a1a57d236cf4dc366487980418c").setNameMd5("65641ff4c50767898de3dbfa57b1f947")
                .setPhoneMd5("5a0eb9705d051bdf11cd1c6bb98f516b").setBirthday("1985/09/23").setInsureProvince("35").setQueryTime("2019/10/20").setSex("0"));

        //四川数据
        guoFuList.add(new People().setIdMd5("78795345622e17536c581ec21d267eb2").setNameMd5("eff95a1211d77ffc7140bf938816ad82")
                .setPhoneMd5("458bd9de57d0ea9e361a7361c26b0a65").setBirthday("1981/05/14").setInsureProvince("51").setQueryTime("2017/04/08").setSex("0"));

        //重庆数据
        guoFuList.add(new People().setIdMd5("85886dd9d2cc98b1e4211f40fa513801").setNameMd5("f935520bc5b32e881d02fffdc4cd8ba9")
                .setPhoneMd5("64db7f38e0d1b15fe637e1bdaba43c7a").setBirthday("1988/10/08").setInsureProvince("50").setQueryTime("2019/11/28").setSex("0"));


        //非当地数据源数据
        guoFuList.add(new People().setIdMd5("2a4f8704d3febe0e52b005954a007e8d").setNameMd5("441cbe950e87bdcc2519e6ce44625b8d")
                .setPhoneMd5("931da33a20dc46004983bd2e2361e2ac").setBirthday("1971/12/11").setInsureProvince("44").setQueryTime("2019/07/27").setSex("0"));

    }
}
