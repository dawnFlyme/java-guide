package com.demo;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONUtil;

import java.security.SecureRandom;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class DemoTest {



    public static void main(String[] args) {


        //language=JSON
//        String json = "{\"age\": \"asdada\",\"name\": \"zxf\",\"phone\": \"152\"}\n";
//
//
//        Test test = JSONUtil.toBean(json, Test.class, true);
//
//
//        System.out.println(test.toString());


        DateTime date = DateUtil.date(1642521600);

        System.out.println(date.toString());

    }

    class Test{
        private String name;
        private String phone;
        private Long   age;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public Long getAge() {
            return age;
        }

        public void setAge(Long age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "Test{" +
                    "name='" + name + '\'' +
                    ", phone='" + phone + '\'' +
                    ", age=" + age +
                    '}';
        }
    }
}
