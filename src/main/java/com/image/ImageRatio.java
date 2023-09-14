package com.image;

import cn.hutool.core.img.ImgUtil;
import javafx.util.Pair;

import java.io.File;

public class ImageRatio {
    public static void main(String[] args) {

        ImgUtil.scale(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\img_25.png"),
                new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\image\\img_252.png"),0.5f);




    }
}
