package com.ffmepg;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.RuntimeUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class CmdTest {
    public static void main(String[] args) {


        FileUtil.loopFiles("C:\\WorkSpace\\Beetech\\运动与健康logo\\").stream().map(File::getName).forEach(System.out::println);

    }


}
