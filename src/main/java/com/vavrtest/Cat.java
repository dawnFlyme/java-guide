package com.vavrtest;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.IdcardUtil;

class Cat extends Animal {

    public static void main(String[] args) {

        IdcardUtil.Idcard idcardInfo = IdcardUtil.getIdcardInfo("413026199503180933");

        System.out.println(idcardInfo.getProvince());
        System.out.println(idcardInfo.getGender());
        System.out.println(IdcardUtil.getBirthDate("413026199503180933").toDateStr());
    }
    // 子类 Cat 的代码
}
