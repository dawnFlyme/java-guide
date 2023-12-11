package com.productname.test.log;

import java.io.*;

public class LogTruncatorOriginal {
    public static void truncateLogFile(String filePath, String keyword) {
        try {
            // 读取原始日志文件
            File file = new File(filePath);
            BufferedReader reader = new BufferedReader(new FileReader(file));

            // 创建一个新的截取后的日志文件

            String line;
            boolean foundKeyword = false;

            // 逐行读取原始日志文件
            while ((line = reader.readLine()) != null) {
                // 如果找到关键字，则设置标志为true，并开始截取日志
                String substring = line.substring(346);

                int i = substring.indexOf(";");

                String substring1 = substring.substring(0, i).replaceAll("\\|","").replaceAll(" ","");

                System.out.println(substring1);

            }

            reader.close();
            System.out.println("日志截取完成！");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String filePath = "C:\\Users\\Beetech\\Desktop\\signbad\\signbad.231026-2.log";
        String keyword = "IAD0VlPemmGjn7Q5";
        truncateLogFile(filePath, keyword);
    }
}
