package com.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class VideoDeal {
    public static void main(String[] args) {

        final String readUtf8String = FileUtil.readUtf8String("E:\\ALearn\\java-guide\\src\\main\\java\\com\\util\\cancer-video.json");

        final List<VideoBean> videoBeans = JacksonUtil.parseList(readUtf8String, VideoBean.class);

        System.out.println(videoBeans);


        String videoPath = "D:\\BaiduNetdiskDownload\\cancer_video";

        final List<File> files = FileUtil.loopFiles(videoPath);


        for (int i = 0; i <= 100; i++) {
            System.out.println(IdUtil.fastSimpleUUID());
        }


//        final List<FileBean> collect = files.stream().map(x -> {
//                    final String[] split = x.getName().split("-");
//                    String index = split[0];
//                    return new FileBean(Integer.parseInt(index), x.getName().replaceAll(".mp4", ""), x);
//                }).sorted(Comparator.comparing(FileBean::getIndex))
//                .collect(Collectors.toList());
//
//        System.out.println(collect);
//
//
//        for (int i = 0; i < videoBeans.size(); i++) {
//            final VideoBean videoBean = videoBeans.get(i);
//            final Integer start = videoBean.getStart();
//            final Integer end = videoBean.getEnd();
//
//            final List<FileBean> categoryVideo = collect.stream().filter(x -> x.getIndex() >= start && x.getIndex() <= end).collect(Collectors.toList());
//
//            final String type = videoBean.getType();
//
//
//            for (int k = 0; k < categoryVideo.size(); k++) {
//                final FileBean fileBean = categoryVideo.get(k);
//                final String newName = type + String.format("%02d", (k + 1));
//                FileUtil.rename(fileBean.getFile(),newName,true);
//                System.out.println(videoBean.getType() + "-------------------------------------------------"+fileBean.getName()+"-------------------------------------------------"+ newName);
//            }
//
//        }
    }


    @Data
    @ToString
    @AllArgsConstructor
    public static class FileBean{
        private Integer index;
        private String name;
        private File file;
    }

    @Data
    @ToString
    public static class VideoBean{

        @JsonProperty("type")
        private String type;
        @JsonProperty("start")
        private Integer start;
        @JsonProperty("end")
        private Integer end;
        @JsonProperty("labelCn")
        private String labelCn;
        @JsonProperty("labelEn")
        private String labelEn;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Integer getStart() {
            return start;
        }

        public void setStart(Integer start) {
            this.start = start;
        }

        public Integer getEnd() {
            return end;
        }

        public void setEnd(Integer end) {
            this.end = end;
        }

        public String getLabelCn() {
            return labelCn;
        }

        public void setLabelCn(String labelCn) {
            this.labelCn = labelCn;
        }

        public String getLabelEn() {
            return labelEn;
        }

        public void setLabelEn(String labelEn) {
            this.labelEn = labelEn;
        }
    }
}
