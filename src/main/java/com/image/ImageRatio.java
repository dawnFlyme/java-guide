package com.image;

import cn.hutool.core.img.ImgUtil;

import java.io.File;

public class ImageRatio {
    public static void main(String[] args) {

        ImgUtil.scale(new File("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/image/lasheng.png"),
                new File("/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/image/lasheng-new.png"),0.5f);




    }
}
