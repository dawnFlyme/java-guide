//package com.pdf;
//
//import org.apache.commons.io.FileUtils;
//import org.apache.pdfbox.Loader;
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.rendering.PDFRenderer;
//import org.apache.commons.lang3.ArrayUtils;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.charset.StandardCharsets;
//import java.util.ArrayList;
//import java.util.Base64;
//import java.util.List;
//import java.util.concurrent.*;
//
//public class PdfToBase64Converter {
//
//    private static final int THREAD_POOL_SIZE = 10;
//
//    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
//        byte[] Bytes = FileUtils.readFileToByteArray(new File("E:\\ALearn\\java-guide\\src\\main\\java\\com\\pdf\\test.pdf"));
//        String pdfBase64 = new String(Base64.getEncoder().encode(Bytes), StandardCharsets.UTF_8);
//
//        System.out.println(pdfBase64);
////        // Base64解码
////        byte[] byteArr = Base64.getDecoder().decode(pdfBase64.replaceAll("data:application/pdf;base64,", ""));
////        InputStream inputStream = new ByteArrayInputStream(byteArr);
////
////        PDDocument doc = Loader.loadPDF(inputStream);
////
////        System.out.println( convertToBase64Image(doc));
//    }
//
//    public static List<String> convertToBase64Image(PDDocument document) throws IOException, InterruptedException, ExecutionException {
//        ExecutorService executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
//        PDFRenderer renderer = new PDFRenderer(document);
//        List<Future<BufferedImage>> futures = new ArrayList<>();
//
//        for (int pageIndex = 0; pageIndex < document.getNumberOfPages(); pageIndex++) {
//            int finalPageIndex = pageIndex;
//            Future<BufferedImage> future = executor.submit(() -> {
//                BufferedImage bim = renderer.renderImageWithDPI(finalPageIndex, 150);
//                ByteArrayOutputStream baos = new ByteArrayOutputStream();
//                ImageIO.write(bim, "png", baos);
//                byte[] bytes = baos.toByteArray();
//                return ImageIO.read(new ByteArrayInputStream(bytes));
//            });
//            futures.add(future);
//        }
//
//        executor.shutdown();
//        while (!executor.isTerminated()) {
//            // Wait for all threads to finish processing
//            Thread.sleep(100);
//        }
//
//        byte[] imageData = new byte[0];
//
//        List<String> samples = new ArrayList<>();
//        for (Future<BufferedImage> future : futures) {
//            byte[] pageData = toByteArray(future.get());
//            String base64String = Base64.getEncoder().encodeToString(pageData).trim();
//            String base64StringClean = base64String.replaceAll("\n", "").replaceAll("\r", "");
//            samples.add(base64StringClean);
//        }
//        return samples;
//    }
//
//    private static byte[] toByteArray(BufferedImage image) throws IOException {
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        ImageIO.write(image, "png", baos);
//        return baos.toByteArray();
//    }
//}
