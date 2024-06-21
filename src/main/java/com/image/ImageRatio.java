package com.image;

import cn.hutool.core.img.ImgUtil;
import javafx.util.Pair;

import java.io.File;

public class ImageRatio {
    public static void main(String[] args) {

        ImgUtil.scale(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\1.png"),
                new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\2.png"),0.5f);




    }
}
