package com.encrypt;

import cn.hutool.core.codec.Base64;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.digest.MD5;
import cn.hutool.json.JSONUtil;
import com.nanoid.NanoIdTest;
import org.intellij.lang.annotations.Language;

import java.time.LocalDate;


public class Sm3Util {
    public static void main(String[] args) {

        /**
         * 姓名:二一，
         * 证件号码:120112195707171999，手机号:15212121212姓名:天天，
         * 证件号码:50023519960422863X，手机号:13049384592姓名:周一，
         * 证件号码:411122194611178406，
         * 证件号码:371524201006299538，手机号:13049384594姓名:周三，
         * 证件号码:650107199810081685，手机号:13049384595
         */

        System.out.println(SmUtil.sm3().digestHex("120112195707171999"));
        System.out.println(SmUtil.sm3().digestHex("50023519960422863X"));
        System.out.println(SmUtil.sm3().digestHex("411122194611178406"));
        System.out.println(SmUtil.sm3().digestHex("371524201006299538"));
        System.out.println(SmUtil.sm3().digestHex("650107199810081685"));


        System.out.println(LocalDate.of(2023,8,2).plusDays(120));


        System.out.println(LocalDate.now().isEqual(LocalDate.of(2023,8,3)));


    }
}
