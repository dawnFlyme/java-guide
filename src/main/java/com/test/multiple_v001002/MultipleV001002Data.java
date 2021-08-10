package com.test.multiple_v001002;

import com.test.People;

import java.util.ArrayList;
import java.util.List;

public class MultipleV001002Data {

    public static List<People> peopleList = new ArrayList<>();


    public static List<People> guoFuList = new ArrayList<>();


    static {

        //福建数据
//        peopleList.add(new People().setIdMd5("7cf60a1a57d236cf4dc366487980418c").setNameMd5("65641ff4c50767898de3dbfa57b1f947")
//                .setPhoneMd5("5a0eb9705d051bdf11cd1c6bb98f516b").setBirthday("1985/09/23").setInsureProvince("35").setQueryTime("2019/10/20").setSex("0"));

        //四川数据
        peopleList.add(new People().setIdMd5("0192ef3eb6f0ef58a82a2fff5f3726cf").setNameMd5("00ec211e680669a0cc74aced9a7f1bdc")
                .setPhoneMd5("41cb904be7971e7cfae7837aca3c356a").setBirthday("1970/12/01").setInsureProvince("51").setQueryTime("2019/11/28").setSex("1"));

        //重庆数据
        peopleList.add(new People().setIdMd5("85886dd9d2cc98b1e4211f40fa513801").setNameMd5("f935520bc5b32e881d02fffdc4cd8ba9")
                .setPhoneMd5("64db7f38e0d1b15fe637e1bdaba43c7a").setBirthday("1988/10/08").setInsureProvince("50").setQueryTime("2019/11/28").setSex("0"));


        //非当地数据源数据
//        peopleList.add(new People().setIdMd5("4787f8c19b17b43b1fbb85160ad257e4").setNameMd5("3321e36178307fedc6caf77186efbf06")
//                .setPhoneMd5("e7154deb0e73396847fd2806e2e22b90").setBirthday("1990/05/06").setInsureProvince("14").setQueryTime("2020/04/01").setSex("0"));
//
//        peopleList.add(new People().setIdMd5("9ae78dc6e31ba6027d89b9a89bb8cfef").setNameMd5("3cc684e811b3c6d721f260baa4eddb6a")
//                .setPhoneMd5("2e0197da9c036d08c99306f886b203c5").setBirthday("1985/10/02").setInsureProvince("21").setQueryTime("2019/10/09").setSex("0"));
//
//
//      peopleList.add(new People().setIdMd5("0eee1b6c81f59dcdd3b112c5587aacd9").setNameMd5("8a94a53ba4a3aecbb58641b6597fa77e")
//                .setPhoneMd5("12ad18318586ef497cceee2076545600").setBirthday("1981/08/04").setInsureProvince("44").setQueryTime("2019/7/19").setSex("0"));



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
