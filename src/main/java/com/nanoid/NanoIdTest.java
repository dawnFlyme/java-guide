package com.nanoid;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.MD5;
import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NanoIdTest {

    public static void main(String[] args) {

        String id = NanoIdUtils.randomNanoId(); // "ku-qLNv1wDmIS5_EcT3j7"




        final String beeTech = MD5.create().digestHex("BeeTech");

        System.out.println(beeTech);

        final char[] ALPHABET = ("0123456789").toCharArray();


        List<String> sentence = Collections.synchronizedList(new ArrayList<>());


        IntStream.range(0,10)
                .forEach(x -> sentence.add(NanoIdUtils.randomNanoId(NanoIdUtils.DEFAULT_NUMBER_GENERATOR,ALPHABET,12)));


        System.out.println(sentence);
        System.out.println(SecureUtil.hmacSha1("123adad").digestHex("sssssda1312312312"));



        IdcardUtil.Idcard idCardInfo = IdcardUtil.getIdcardInfo("413026199503180933");

        Integer gender = idCardInfo.getGender();

        String province = idCardInfo.getProvinceCode();


        System.out.println(gender);
        System.out.println(province);
        System.out.println(idCardInfo.getBirthDate().toDateStr());
        System.out.println(idCardInfo.getBirthDate().toString("yyyy/MM/dd"));

    }

}
