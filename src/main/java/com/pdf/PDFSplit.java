//package com.pdf;
//
//import cn.hutool.core.date.StopWatch;
//import com.google.common.base.Throwables;
//import org.apache.commons.io.FileUtils;
//import org.apache.pdfbox.Loader;
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPageTree;
//import org.apache.pdfbox.rendering.PDFRenderer;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.charset.StandardCharsets;
//import java.util.Base64;
//import java.util.concurrent.CompletableFuture;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//import java.util.stream.IntStream;
//
//public class PDFSplit {
//
//    private static final Logger log = LoggerFactory.getLogger(PDFSplit.class);
//
//    public static void main(String[] args) throws IOException {
//
//        ExecutorService executor = Executors.newFixedThreadPool(10);
//
//        StopWatch stopWatch = new StopWatch();
//
//        stopWatch.start();
//
//        byte[] Bytes = FileUtils.readFileToByteArray(new File("C:\\Users\\Administrator\\Desktop\\doc047.pdf"));
//        String pdfBase64 = new String(Base64.getEncoder().encode(Bytes), StandardCharsets.UTF_8);
//        // Base64解码
//        byte[] byteArr = Base64.getDecoder().decode(pdfBase64.replaceAll("data:application/pdf;base64,", ""));
//        InputStream inputStream = new ByteArrayInputStream(byteArr);
//
//        PDDocument doc = null;
//        doc = Loader.loadPDF(inputStream);
//        PDFRenderer pdfRenderer = new PDFRenderer(doc);
//        try {
//            PDPageTree pages = doc.getPages();
//            int pageCount = pages.getCount();
//            IntStream.range(0, pageCount)
//                    .forEach(i -> {
//                        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
//
//                            BufferedImage bim = pdfRenderer.renderImageWithDPI(i, 40);
//
//
//                            ImageIO.write(bim, "jpg", os);
//
//
//                            StopWatch  stopWatch2 = new StopWatch();
//                            stopWatch2.start();
//
//                            byte[] bytes = os.toByteArray();
//                            String base64String = Base64.getEncoder().encodeToString(bytes).trim();
//                            String base64StringClean = base64String.replaceAll("\n", "").replaceAll("\r", "");
//
//                            stopWatch2.stop();
//
//                            System.out.println(stopWatch2.getTotalTimeSeconds());
//
//                        } catch (Exception e) {
//                            System.err.println("dealPdfUploadFile pdf page convert to jpg error is {}" + Throwables.getStackTraceAsString(e));
//                        }
//                    });
//        } catch (Exception e) {
//            System.err.println("dealPdfUploadFile error" + e);
//        } finally {
//            doc.close();
//        }
//
//        stopWatch.stop();
//        System.out.println(stopWatch.getTotalTimeSeconds());
//
//    }
//
//}
