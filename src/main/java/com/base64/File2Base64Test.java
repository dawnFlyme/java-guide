package com.base64;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class File2Base64Test {
    public static void main(String[] args) throws Exception {

        String filePath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\base64\\test.PNG";

        //pdf文件转base64
        pdf2Base64(filePath);
    }


    public static String pdf2Base64(String filePath) throws Exception {
        byte[] Bytes = FileUtils.readFileToByteArray(new File(filePath));
        String BASE64 = new String(Base64.getEncoder().encode(Bytes), StandardCharsets.UTF_8);
        System.out.println(BASE64);
        return BASE64;
    }


}
