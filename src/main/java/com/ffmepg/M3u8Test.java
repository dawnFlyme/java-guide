package com.ffmepg;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class M3u8Test {


    public static void main(String[] args) {





        String transVideoPath = "E:\\BaiduNetdiskDownload\\videotransresult\\";

        List<File> videoFiles = FileUtil.loopFiles(transVideoPath);


        List<String> filePath = new ArrayList<>();

        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < videoFiles.size(); i++) {
            File file = videoFiles.get(i);
            String name = file.getName();
            if (!name.endsWith("m3u8")){
                continue;
            }


            stringBuilder.append("java -jar file-transform-1.0.0.jar -secret NDk0ZTRiN2UtOGIw -input ")
                    .append(file.getAbsolutePath())
                    .append(" -output ")
                    .append("E:\\BaiduNetdiskDownload\\videotransresult\\").append(name)
                    .append(" -preUrl /static-oss/oss/region/za/object/location/yxz-rehab-video/ts/science/sports/huiyi")
                    .append("/").append(name.replaceAll(".m3u8","")).append("/")
                    .append("\n");

//             "D:\work\gitlab\basic\beetech-sdk\tools\file-transfrom\video1Result.m3u8"
//             -output "D:\\work\\gitlab\\basic\\beetech-sdk\\tools\\file-transfrom\\video1Result.dest.m3u8"

            filePath.add("/oss/region/za/object/location/yxz-rehab-video/ts/science/sports/huiyi/"+name.replaceAll(".m3u8","")+"/"+name);
        }

        System.out.println(stringBuilder);



        filePath.forEach(System.out::println);

    }

}
