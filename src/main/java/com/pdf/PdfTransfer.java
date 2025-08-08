//package com.pdf;
//
//
//import org.apache.pdfbox.Loader;
//import org.apache.pdfbox.cos.COSName;
//import org.apache.pdfbox.cos.COSObject;
//import org.apache.pdfbox.pdmodel.DefaultResourceCache;
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPage;
//import org.apache.pdfbox.pdmodel.PDResources;
//import org.apache.pdfbox.pdmodel.font.PDFont;
//import org.apache.pdfbox.pdmodel.graphics.PDXObject;
//import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
//import org.apache.pdfbox.rendering.PDFRenderer;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.EOFException;
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.Serializable;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.Iterator;
//import java.util.List;
//import java.util.concurrent.*;
//
///**
// * 参数1：路径
// * 参数2：指定页数
// *
// * @author qu.zh
// * @date 2019/12/11 17:24
// */
//public class PdfTransfer {
//
//    private static String FILE_NAME = "";
//
//    /**
//     * 文件输出路径
//     */
//    private static String FILE_OUTPUT_PATH = "d:/pdf/output/";
//
//    /**
//     * 队列
//     */
//    private volatile static ArrayBlockingQueue<DataEntity> queue = new ArrayBlockingQueue<DataEntity>(500);
//
//    /**
//     * CPU核心线程数
//     */
//    private static final int CPU_CORE = 20;
//
//    /**
//     * 默认DPI，可以用参数进行扩展
//     */
//    private static final int DEFAULT_DPI = 100;
//
//
//
//    public static void main(String[] args) {
//
//
//
//        String name = "C:\\Users\\Administrator\\Desktop\\doc047.pdf";
//
//
//        List<Integer> needTransferList = new ArrayList<>();
//
//
//        FILE_NAME = name;
//
//        if (FILE_NAME == null || "".equals(FILE_NAME)) {
//            System.err.println("pdf名称不能为空");
//            return;
//        }
//
//
//        ThreadPoolExecutor executor = new ThreadPoolExecutor(CPU_CORE, CPU_CORE,
//                1200, TimeUnit.SECONDS, new SynchronousQueue<>(), new ThreadPoolExecutor.CallerRunsPolicy());
//        // i7+16G+8核的机器
//        // 20进程 62秒
//        // 14进程 46秒
//        // 10进程 44秒
//        // 8进程  40秒
//        // 6进程  42秒
//        // 4线程  49秒
//        // 趋近核数最快
//        for (int i = 0; i < CPU_CORE; i++) {
//            executor.submit(new MyTask(queue));
//        }
//
//        File file = new File(FILE_NAME);
//        int end = file.getName().lastIndexOf(".");
//        String folderName = file.getName().substring(0, end);
//        File fileParent = new File(file.getParent());
//        if (!fileParent.exists()) {
//            file.mkdirs();
//        }
//
//        FILE_OUTPUT_PATH = FILE_OUTPUT_PATH + File.separator + folderName + File.separator;
//        File output = new File(FILE_OUTPUT_PATH);
//        if (!output.exists()) {
//            output.mkdirs();
//        }
//
//
//        PDDocument pdDocument = null;
//        try {
//            Date startDate = new Date();
//            System.out.println();
//            pdDocument = Loader.loadPDF(new File(FILE_NAME));
//            pdDocument.setResourceCache(new MyResourceCache());
//            int pageCount = pdDocument.getPages().getCount();
//
//            PDFRenderer renderer = new PDFRenderer(pdDocument);
//            CountDownLatch countDownLatch = new CountDownLatch(pageCount);
//
//            for (int j = 0; j < pageCount; j++) {
//                DataEntity dataEntity = new DataEntity();
//                dataEntity.setPageNum(j);
//                dataEntity.setPdfRenderer(renderer);
//                dataEntity.setCountDownLatch(countDownLatch);
//                dataEntity.setPageCount(pageCount);
//                queue.put(dataEntity);
//            }
//
//
//            countDownLatch.await(200, TimeUnit.SECONDS);
//            System.out.println("执行完毕！！！！！！！！！");
//            System.out.println("页数:" + pageCount);
//            Date endDate = new Date();
//            System.out.println("用时：" + (endDate.getTime() - startDate.getTime()) / 1000 + "秒");
//
//        } catch (IOException e) {
//            e.printStackTrace();
//            System.err.println("IOException");
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//            System.err.println("InterruptedException");
//        } catch (Throwable throwable) {
//            throwable.printStackTrace();
//        } finally {
//            try {
//                if (pdDocument != null) {
//                    pdDocument.close();
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//                System.err.println("IOException");
//            }
//        }
//        System.out.println("按ctrl+c结束");
//    }
//
//    /**
//     * 缓存优化，官网说这个指定为空会禁止使用缓存
//     */
//    private static class MyResourceCache extends DefaultResourceCache {
//        @Override
//        public void put(COSObject indirect, PDXObject xobject) throws IOException {
//            // super .put（indirect，xobject）;
//        }
//    }
//
//    /**
//     * 任务
//     */
//    public static class MyTask implements Runnable {
//
//        private ArrayBlockingQueue<DataEntity> queue;
//
//        public MyTask(ArrayBlockingQueue queue) {
//            this.queue = queue;
//        }
//
//        @Override
//        public void run() {
//            while (true) {
//                DataEntity dataEntity = null;
//                BufferedImage image = null;
//                try {
//                    // 取出任务
//                    dataEntity = queue.take();
//                    PDFRenderer renderer = dataEntity.getPdfRenderer();
//                    int pageNum = dataEntity.getPageNum();
//                    String imageFileName = FILE_OUTPUT_PATH + "第" + (pageNum + 1) + "页.png";
//                    // 进行转图片
//                    System.out.println("============第" + (pageNum + 1) + "页转换中============");
//
//                    // renderer是不安全的，所以得加锁，虽然会影响性能
//                    synchronized (renderer) {
//                        image = renderer.renderImageWithDPI(pageNum, DEFAULT_DPI);
//                    }
//
//                    ImageIO.write(image, "png", new File(imageFileName));
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                    System.err.println("InterruptedException==========");
//                } catch (IOException e) {
//                    if (e instanceof EOFException) {
//                        System.err.println("EOFException========");
//                    } else {
//                        System.err.println("IOException========");
//                        e.printStackTrace();
//                    }
//
//
//                } catch (Exception throwable) {
//                    System.out.println("=================Throwable==========================");
//                    throwable.printStackTrace();
//                } finally {
//                    if (image != null) {
//                        image.flush();
//                    }
//
//                    if (dataEntity != null) {
//                        CountDownLatch countDownLatch = dataEntity.getCountDownLatch();
//                        countDownLatch.countDown();
//                    }
//                }
//            }
//        }
//    }
//
//    /**
//     * 任务实体
//     */
//    private static class DataEntity implements Serializable {
//        public static final long serialVersionUID = -1;
//        private PDFRenderer pdfRenderer;
//
//        private int pageNum;
//
//        private CountDownLatch countDownLatch;
//
//        private int pageCount;
//
//        public int getPageCount() {
//            return pageCount;
//        }
//
//        public void setPageCount(int pageCount) {
//            this.pageCount = pageCount;
//        }
//
//        public PDFRenderer getPdfRenderer() {
//            return pdfRenderer;
//        }
//
//        public CountDownLatch getCountDownLatch() {
//            return countDownLatch;
//        }
//
//        public void setCountDownLatch(CountDownLatch countDownLatch) {
//            this.countDownLatch = countDownLatch;
//        }
//
//        public void setPdfRenderer(PDFRenderer pdfRenderer) {
//            this.pdfRenderer = pdfRenderer;
//        }
//
//        public int getPageNum() {
//            return pageNum;
//        }
//
//        public void setPageNum(int pageNum) {
//            this.pageNum = pageNum;
//        }
//    }
//}
//
//
//
