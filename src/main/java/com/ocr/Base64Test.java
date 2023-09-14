package com.ocr;

public class Base64Test {
    public static void main(String[] args) {


        String replace = "data:image/jpeg;tkbase64.txt,/9j/4AAQSkZJRgABAQAAAQA".replaceAll("^data:image/([A-Za-z0-9_]);base64,$", "");


        System.out.println(replace);

    }
}
