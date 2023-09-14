package com.vavrtest;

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
}