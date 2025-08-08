//package com.pdf;
//
//import cn.hutool.core.date.StopWatch;
//import org.apache.pdfbox.Loader;
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPageTree;
//import org.apache.pdfbox.rendering.PDFRenderer;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.ByteArrayOutputStream;
//import java.io.InputStream;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.util.ArrayList;
//import java.util.Base64;
//import java.util.List;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//import java.util.concurrent.Future;
//import java.util.concurrent.locks.ReentrantReadWriteLock;
//
//public class PDFSplitv3 {
//
//    private static final int THREAD_COUNT = 20;  // 可根据实际情况调整线程数量
//
//    private static final ReentrantReadWriteLock rendererLock = new ReentrantReadWriteLock();
//
//    public static void convertPdfToImages(InputStream inputStream, String outputDir, String format) throws Exception {
//        ExecutorService executorService = Executors.newFixedThreadPool(THREAD_COUNT);
//
//        StopWatch stopWatch = new StopWatch();
//
//        stopWatch.start();
//
//        try (PDDocument doc = Loader.loadPDF(inputStream)) {
//            PDPageTree pages = doc.getPages();
//            int pageCount = pages.getCount();
//            PDFRenderer pdfRenderer = new PDFRenderer(doc);
//
//            List<Future<String>> futures = new ArrayList<>();
//            for (int pageNum = 0; pageNum < pageCount; pageNum++) {
//                final int currentPageNum = pageNum;
//                Future<String> future = executorService.submit(() -> {
//                    try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
//                        try {
//                            rendererLock.readLock().lock();
//                            BufferedImage bim = pdfRenderer.renderImageWithDPI(currentPageNum, 100);
//                            ImageIO.write(bim, format, os);
//                            byte[] bytes = os.toByteArray();
//                            String base64String = Base64.getEncoder().encodeToString(bytes).trim();
//                            return base64String.replaceAll("\n", "").replaceAll("\r", "");
//                        } finally {
//                            rendererLock.readLock().unlock();
//                        }
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        System.err.printf("Error converting page %d: %s%n", currentPageNum + 1, e.getMessage());
//                        return null;
//                    }
//                });
//                futures.add(future);
//            }
//
//            // Wait for all tasks to complete and collect the results
//            List<String> resultPaths = new ArrayList<>();
//            for (Future<String> future : futures) {
//                String resultPath = future.get();
//                if (resultPath != null) {
//                    resultPaths.add(resultPath);
//                    System.out.println("Converted page saved as ");
//                }
//            }
//
//            System.out.println("Conversion completed. Total converted pages: " + resultPaths.size());
//        } finally {
//            executorService.shutdown();
//        }
//        stopWatch.stop();
//        System.out.println(stopWatch.getTotalTimeSeconds());
//    }
//
//    public static void main(String[] args) {
//        String inputFilePath = "C:\\Users\\Administrator\\Desktop\\doc047.pdf";
//        String outputDirectory = "C:\\Users\\Administrator\\Desktop\\images";
//        String imageFormat = "jpg";
//
//        try (InputStream inputStream = Files.newInputStream(Paths.get(inputFilePath))) {
//            convertPdfToImages(inputStream, outputDirectory, imageFormat);
//        } catch (Exception e) {
//            System.err.println("An error occurred while reading the input file: " + e.getMessage());
//        }
//    }
//}
