package com.opencv;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

import java.io.File;

public class OpenCvTest {

    private final static String DATA_PATH = "C:\\WorkSpace\\Mine\\Tesseract-OCR\\tessdata";
    private final static String DEFAULT_LANG = "chi_sim";

    /**
     * 根据图片文件进行识别
     *
     * @param imageFile 图片文件
     * @param lang      指定语言库
     * @return 识别文本信息
     */
    public static String doOCRFromFile(File imageFile) throws Exception {
        ITesseract instance = new Tesseract();
        instance.setDatapath(DATA_PATH); //指定语言库目录
        instance.setLanguage(DEFAULT_LANG);
        String result = instance.doOCR(imageFile);
        return result;
    }

    /**
     * main method
     */
    public static void main(String[] args) {
        //SpringApplication.run(OxOcrApp.class, args); //测试不用启用springboot
        System.out.println("OxOcrApp 已启动");
        try {
            long startTime = System.currentTimeMillis();

            String ocrText = doOCRFromFile(new File("C:\\Users\\Administrator\\Desktop\\1683886012650.png")); //指定要识别的图片文件
            System.out.println("识别文本信息：" + ocrText); //OCR识别结果：图像转文本

            // 输出识别结果
            System.out.println("耗时：" + (System.currentTimeMillis() - startTime) + "ms");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

