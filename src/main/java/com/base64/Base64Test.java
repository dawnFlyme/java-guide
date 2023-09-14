package com.base64;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Base64;

public class Base64Test {
    public static void main(String[] args) throws Exception {

        String base64 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\base64\\png.txt", StandardCharsets.UTF_8);

//        String base64 = FileUtil.readString("E:\\ALearn\\java-guide\\src\\main\\java\\com\\tkbase64.txt\\base64file.txt", StandardCharsets.UTF_8);

        base64 = base64.replaceAll("\\n", "").replaceAll("\\r", "");

        String decode = base64;
        if (base64.contains("%")) {
            decode = URLDecoder.decode(base64, StandardCharsets.UTF_8.name());
        }
//        System.out.println(decode);


        String filePath = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\base64\\feng.png";

        //下载文件
        decryptByBase64(decode, filePath);


    }

    public static String decryptByBase64(String base64, String filePath) {
        if (base64 == null && filePath == null) {
            return "生成文件失败，请给出相应的数据。";
        }
        try {

            final byte[] decode = Base64.getDecoder().decode(base64);

            final String s = checkBase64Format(decode);



            System.out.println("file type:" + s);

            Files.write(Paths.get(filePath), Base64.getDecoder().decode(base64), StandardOpenOption.CREATE);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "指定路径下生成文件成功！";
    }

    public static String pdf2Base64(String filePath) throws Exception {
        byte[] Bytes = FileUtils.readFileToByteArray(new File(filePath));
        String BASE64 = new String(Base64.getEncoder().encode(Bytes), StandardCharsets.UTF_8);
//        System.out.println(BASE64);
        return BASE64;
    }

    public static String checkBase64Format(byte[] b) {
        String type = "";
        if(b[0] == 0x25 && b[1] == 0x50 && b[2] == 0x44 && b[3] == 0x46){
            type = "pdf";
        } else if (0x424D == ((b[0] & 0xff) << 8 | (b[1] & 0xff))) {
            type = "bmp";
        } else if (0x8950 == ((b[0] & 0xff) << 8 | (b[1] & 0xff))) {
            type = "png";
        } else if (0xFFD8 == ((b[0] & 0xff) << 8 | (b[1] & 0xff))) {
            type = "jpg";
        }
        return type;
    }
}
