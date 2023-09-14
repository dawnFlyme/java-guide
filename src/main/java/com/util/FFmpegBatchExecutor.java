package com.util;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class FFmpegBatchExecutor {
   static String ffmpegPath = "C:\\SoftWare\\ffmpeg\\ffmpeg\\bin\\ffmpeg.exe";
    static String inputDir = "D:\\BaiduNetdiskDownload\\cancer_video";
    static String outputDir = "D:\\BaiduNetdiskDownload\\cancer_video\\transresult";

    public static void main(String[] args) {

        try {
            final List<File> files = FileUtil.loopFiles(inputDir);

            files.parallelStream().forEach(x -> {
                try {
                    executeFFmpegCommand(x.getName());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });



        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void executeFFmpegCommand(String inputFile) throws IOException {

        String inputFilePath = inputDir + "\\" + inputFile;
        String outputSubdir = outputDir + "\\" + inputFile.substring(0, inputFile.lastIndexOf("."));

        ProcessBuilder processBuilder = new ProcessBuilder(
                ffmpegPath,
                "-i", inputFilePath,
                "-vf", "scale=1280:-2",
                "-c:v", "h264",
                "-c:a", "copy",
                "-f", "segment",
                "-segment_time", "5",
                "-segment_list", outputSubdir + "\\" + inputFile.substring(0, inputFile.lastIndexOf(".")) + ".m3u8",
                "-segment_format", "mpegts",
                "-segment_start_number", "1",
                outputSubdir + "\\" + inputFile.substring(0, inputFile.lastIndexOf(".")) + "-%04d.ts"
        );

        processBuilder.inheritIO(); // 将外部进程的输入、输出和错误流连接到Java进程的输入、输出和错误流

        Process process = processBuilder.start();

        try {
            int exitCode = process.waitFor();
            if (exitCode == 0) {
                System.out.println("FFmpeg command executed successfully for " + inputFile);
            } else {
                System.err.println("FFmpeg command failed for " + inputFile);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
