package com.vavrtest;

import java.util.HashMap;
import java.util.Map;

public class GenericMapExample {
    public static void main(String[] args) {

        Map<String, ? extends Animal> animalMap = getDogMap();
        Map<String, Dog> dogMap = new HashMap(animalMap);

        System.out.println(dogMap);
        // 使用 dogMap 进行操作
    }

    public static Map<String, ? extends Animal> getDogMap() {
        Map<String, Animal> map = new HashMap<>();

        map.put("Dog", new Dog());
        map.put("Dog2", new Dog2());
        map.put("Cat", new Cat());

        return map;
    }
}
