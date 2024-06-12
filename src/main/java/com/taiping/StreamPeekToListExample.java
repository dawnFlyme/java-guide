package com.taiping;

import cn.hutool.json.JSONUtil;
import com.util.JacksonUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPeekToListExample {
    public static void main(String[] args) {
        List<User> originalList = Arrays.asList(new User("Alice"), new User("Bob"), new User("Charlie"));


//        final List<User> users = JSONUtil.toList(JacksonUtil.toJsonStr(originalList), User.class);

        final List<User> users = new ArrayList<>(5);
        users.addAll(originalList);
        System.out.println("Original List: " + originalList.hashCode());


        // 使用peek修改流中的User对象的名字，并通过toList收集到新的List中
        List<User> modifiedList = users.stream()
                .map(user -> {
                    User user2 = new User("");
                    user2.setName("Modified");
                    return user2;
                }) // 这里修改了User对象的状态
                .collect(Collectors.toList());

        System.out.println("Modified List: " + modifiedList.hashCode());

        System.out.println("Original List: " + originalList);
        System.out.println("Modified List: " + modifiedList);
    }
   static class User {
        String name;

        User(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    '}';
        }
    }
}
