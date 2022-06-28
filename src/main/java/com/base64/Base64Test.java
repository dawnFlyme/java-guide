package com.base64;

import cn.hutool.core.io.FileUtil;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Base64;

public class Base64Test {
    public static void main(String[] args) throws UnsupportedEncodingException {

        String base64 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\base64\\base64file.txt", StandardCharsets.UTF_8);


        System.out.println(base64.contains("%"));
        System.out.println(StandardCharsets.UTF_8.name());

        String decode = URLDecoder.decode(base64, StandardCharsets.UTF_8.name());

        System.out.println(decode);

        System.out.println(decryptByBase64(decode,"E:\\ALearn\\java-guide\\src\\main\\java\\com\\base64\\test.pdf"));


    }

    public static String decryptByBase64(String base64, String filePath) {
        if (base64 == null && filePath == null) {
            return "生成文件失败，请给出相应的数据。";
        }
        try {
            Files.write(Paths.get(filePath), Base64.getDecoder().decode(base64), StandardOpenOption.CREATE);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "指定路径下生成文件成功！";
    }
}
