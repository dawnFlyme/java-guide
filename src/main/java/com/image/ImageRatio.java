package com.image;

import cn.hutool.core.img.ImgUtil;

import java.io.File;

public class ImageRatio {
    public static void main(String[] args) {


        ImgUtil.scale(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\home_title_icon.png"),
                new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\home_title_icon2.png"),0.5f);

    }
}
