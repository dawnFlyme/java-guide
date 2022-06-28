package com.pdf;


import cn.hutool.core.util.IdUtil;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import io.minio.BucketExistsArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class PDFTest {


    public static String address = "http://192.168.20.40:9090";
    public static String userName = "minioadmin";
    public static String password = "minioadmin";
    public static String bucket = "flyme";

    public static MinioClient minioClient = null;

    static {
        minioClient = MinioClient.builder()
                .endpoint(address)
                .credentials(userName, password)
                .build();
    }


    public static void main(String[] args) throws Exception {
        export();
        System.out.println("生成完成");
    }


    public static void export() {
        try {
            // pdf模板所在路径，就是网站制作好后下载的pdf模板路径
            String fileName = "E:\\ALearn\\java-guide\\src\\main\\java\\com\\pdf\\test.pdf";
            PdfReader reader = new PdfReader(fileName);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            PdfStamper ps = new PdfStamper(reader, bos);

            // 使用中文字体
            BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);

            ArrayList<BaseFont> fontList = new ArrayList<>();
            fontList.add(bf);


            AcroFields fields = ps.getAcroFields();
            fields.setSubstitutionFonts(fontList);
            fillData(fields, data());

            //必须要调用这个，否则文档不会生成的
            ps.setFormFlattening(true);
            ps.close();


            /**
             *
             */
            BucketExistsArgs bucketExistsArgs = BucketExistsArgs.builder().bucket(bucket).build();
            boolean isExist = minioClient.bucketExists(bucketExistsArgs);


            System.out.println("isExist is ：" + isExist);

            InputStream inputStream = new ByteArrayInputStream(bos.toByteArray());
            String fileName2 = makeUploadFileName(IdUtil.fastUUID(), "pdf");

            PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                    .bucket(bucket)
                    .stream(inputStream, inputStream.available(), -1)
                    .object(fileName2).build();
            try {
                minioClient.putObject(putObjectArgs);
                System.out.println(makeFileUrl(bucket, fileName2));
            } catch (Exception e) {
                e.printStackTrace();
            }finally {
                inputStream.close();
                bos.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String makeFileUrl(String bucket, String fileName) {
        return "/" + bucket + "/" + LocalDate.now().toString() + "/" + fileName;
    }


    public static String makeUploadFileName(String uuid, String suffix) {
        String suf = suffix.replace("/", "").replace(".", "");
        if (StringUtils.isBlank(suf)) {
            suf = "unknown";
        }

        return suf + "/" + LocalDate.now() + "/" + uuid + "." + suffix;
    }

    /**
     * 填充模板中的数据
     */
    public static void fillData(AcroFields fields, Map<String, String> data) {
        try {
            for (String key : data.keySet()) {
                String value = data.get(key);
                // 为字段赋值,注意字段名称是区分大小写的
                fields.setField(key, value);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 填充数据源
     * 其中data存放的key值与pdf模板中的文本域值相对应
     */
    public static Map<String, String> data() {
        Map<String, String> data = new HashMap<String, String>();
        data.put("authorContent", "本人授权贵公司就保险事宜，可以向相关单位、组织和个人调查、索取、检阅与我本人有关的全部信息(包括但不限于投保、承保、理赔、医疗、财务信息等);\n贵公司及与其具有必要合作关系的机构可对上述信息进行合理的使用。\n为确保信息安全，保险公司及其合作机构应采取有效措施并承担保密义务。");
        data.put("userName", "淘小宝");
        data.put("idCard", "413026198706100123");
        data.put("authorDate", "2022/06/16");
        return data;
    }
}

