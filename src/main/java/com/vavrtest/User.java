package com.vavrtest;

import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.SecureUtil;
import lombok.Builder;
import lombok.Data;

/**
 * 用户信息
 */
@Data
@Builder
class User {
    private Integer id;
    private String name;
    private Integer age;

    public static void main(String[] args) {
        for (int i = 0; i < 9; i++) {
            System.out.println(IdUtil.fastSimpleUUID());
        }
    }
}