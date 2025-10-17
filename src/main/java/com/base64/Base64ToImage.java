package com.base64;

import cn.hutool.core.io.FileUtil;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Base64ToImage {


    /**
     * 将Base64字符串转换为图片并保存到指定路径（包含格式修复）
     * @param base64Str Base64编码字符串（可含前缀）
     * @param imagePath 图片保存路径（如：D:/images/test.png）
     * @return 是否转换成功
     */
    public static boolean convert(String base64Str, String imagePath) {
        // 校验参数
        if (base64Str == null || base64Str.isEmpty() || imagePath == null || imagePath.isEmpty()) {
            System.out.println("Base64字符串或图片路径不能为空");
            return false;
        }

        try {
            // 1. 处理带前缀的情况（如 data:image/png;base64,）
            String pureBase64 = base64Str;
            if (base64Str.contains(",")) {
                pureBase64 = base64Str.split(",")[1]; // 截取逗号后的纯Base64部分
            }

            // 2. 清洗Base64字符串（移除无效字符+补全填充符）
            String cleanedBase64 = cleanBase64String(pureBase64);
            if (cleanedBase64 == null || cleanedBase64.isEmpty()) {
                System.out.println("清洗后Base64字符串为空");
                return false;
            }

            // 3. 解码并写入文件
            byte[] imageBytes = Base64.getDecoder().decode(cleanedBase64);
            try (OutputStream outputStream = new FileOutputStream(imagePath)) { // try-with-resources自动关闭流
                outputStream.write(imageBytes);
                System.out.println("图片转换成功，保存路径：" + imagePath);
                return true;
            }

        } catch (IllegalArgumentException e) {
            // 捕获Base64格式错误（如仍有无效字符）
            System.out.println("Base64格式错误：" + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("图片转换失败：" + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 清洗Base64字符串，移除无效字符并补全填充符
     */
    private static String cleanBase64String(String base64Str) {
        if (base64Str == null) {
            return null;
        }
        // 移除所有非Base64标准字符（只保留 A-Za-z0-9+/=）
        String cleaned = base64Str.replaceAll("[^A-Za-z0-9+/=]", "");

        // 补全填充符（Base64长度必须是4的倍数）
        int length = cleaned.length();
        if (length % 4 != 0) {
            int padding = 4 - (length % 4);
            // 拼接填充符 =（Java 11以下可用循环拼接）
            for (int i = 0; i < padding; i++) {
                cleaned += "=";
            }
        }
        return cleaned;
    }
    // 测试示例
    public static void main(String[] args) {
        // 示例：Base64字符串（实际使用时替换为你的Base64编码）
        // 注意：需去除前缀"data:image/png;base64,"
        String base64Str = FileUtil.readString("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/base64/医疗票据详情图片-250901.txt", StandardCharsets.UTF_8)    ;

        // 保存路径（确保目录存在，否则会抛异常）
        String imagePath = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/base64/test_image.png";

        // 执行转换
        convert(base64Str, imagePath);
    }
}
