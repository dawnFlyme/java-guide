package com.pdf;

import org.apache.commons.io.IOUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.ExecutionException;

public class PdfToBase64 {

    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
        byte[] bytes = readFileToByteArray(new File("test.pdf"));
        String pdfBase64 = new String(Base64.getEncoder().encode(bytes), StandardCharsets.UTF_8);
        System.out.println(pdfBase64);
    }

    public static byte[] readFileToByteArray(File file) throws IOException {
        InputStream inputStream = new FileInputStream(file);
        Throwable var2 = null;
        byte[] var5;
        try {
            long fileLength = file.length();
            var5 = fileLength > 0L ? IOUtils.toByteArray(inputStream, fileLength) : IOUtils.toByteArray(inputStream);
        } catch (Throwable var14) {
            var2 = var14;
            throw var14;
        } finally {
            if (var2 != null) {
                try {
                    inputStream.close();
                } catch (Throwable var13) {
                    var2.addSuppressed(var13);
                }
            } else {
                inputStream.close();
            }
        }
        return var5;
    }

}
