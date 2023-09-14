package com.vavrtest;


import com.google.common.collect.Lists;
import io.vavr.Tuple;
import io.vavr.Value;
import io.vavr.control.Option;
import lombok.var;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListTest {
    public static void main(String[] args) {

        User user1 = User.builder().id(1).age(18).name("张三1").build();
        User user2 = User.builder().id(2).age(28).name("张三2").build();
        User user3 = User.builder().id(3).age(28).name("张三3").build();
        User user4 = User.builder().id(4).age(48).name("张三4").build();
        User user5 = User.builder().id(5).age(48).name("张三5").build();
        User user6 = User.builder().id(6).age(68).name("张三6").build();

        List<User> users=  Lists.newArrayList(user1,user2,user3,user4,user5,user6);

        final Map<Integer, List<String>> collect = users.stream()
                .filter(u -> u.getAge() >= 28)
                .collect(Collectors.groupingBy(User::getAge, Collectors.mapping(User::getName,Collectors.toList())));

        System.out.println(collect);

        final Map<Integer, List<User>> integerListMap = io.vavr.collection.List.ofAll(users)
                .filter(u -> u.getAge() >= 28)
                .groupBy(User::getAge)
                .mapValues(Value::toJavaList)
                        .toJavaMap();

        System.out.println(integerListMap);

        final Option<User> users1 = io.vavr.collection.List.ofAll(users)
                .find(x -> x.getAge() == 28);


        List<String> result = Option.of("vavr hello world")
                .map(String::toUpperCase)
                .toJavaList();

        System.out.println(result);
    }
}
