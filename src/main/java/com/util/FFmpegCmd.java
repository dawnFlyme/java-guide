package com.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FFmpegCmd {
    public static void main(String[] args) {




        String videoPath = "D:\\BaiduNetdiskDownload\\cancer_video\\";
        String transresultPath = "D:\\BaiduNetdiskDownload\\cancer_video\\transresult\\";

        final List<File> files = FileUtil.loopFiles(videoPath);

        for (File file : files) {
            final String name = file.getName();

            if (name.endsWith("mp4")){
                final String[] split = name.split("\\.");





                String trans = "java -jar file-transform-1.0.0.jar -secret NDk0ZTRiN2UtOGIw -input \"D:\\BaiduNetdiskDownload\\cancer_video\\transresult\\"+split[0]+"\\"+split[0]+".m3u8\" -output \"D:\\BaiduNetdiskDownload\\cancer_video\\transresult\\"+split[0]+"\\"+split[0]+".m3u8\" -preUrl /static-oss/oss/region/za/object/location/yxz-rehab-video/ts/science/cancer/aijia/"+split[0]+"/";


                System.out.println(trans);
            }



        }




    }
}
