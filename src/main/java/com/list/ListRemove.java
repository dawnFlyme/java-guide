package com.list;


import com.sun.javafx.fxml.builder.URLBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListRemove {
    public static void main(String[] args) {
        List<String> list = new ArrayList();
        list.add("1");
        list.add("2");
        list.add("3");
        list.add("4");
        list.add("5");
        list.add("6");

   
        String[] strings = list.toArray(new String[0]);


        System.out.println(Arrays.stream(strings).collect(Collectors.toList()));


    }
}
