package com.pdf;


import cn.hutool.core.io.FileUtil;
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


    public static String address = "http://localhost:9090";
    public static String userName = "minioadmin";
    public static String password = "minioadmin";
    public static String bucket = "flyme";

    public static MinioClient minioClient = null;

    static {
//        minioClient = MinioClient.builder()
//                .endpoint(address)
//                .credentials(userName, password)
//                .build();
    }


    public static void main(String[] args) throws Exception {
        export();
        System.out.println("生成完成");
    }


    public static void export() {
        try {
            // pdf模板所在路径，就是网站制作好后下载的pdf模板路径
            String fileName = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/pdf/authorize_template.pdf";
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
//            BucketExistsArgs bucketExistsArgs = BucketExistsArgs.builder().bucket(bucket).build();
//            boolean isExist = minioClient.bucketExists(bucketExistsArgs);
//
//
//            System.out.println("isExist is ：" + isExist);

            InputStream inputStream = new ByteArrayInputStream(bos.toByteArray());
            String fileName2 = makeUploadFileName(IdUtil.fastUUID(), "pdf");

            FileUtil.writeFromStream(inputStream, "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/pdf/test2221.pdf");

//            PutObjectArgs putObjectArgs = PutObjectArgs.builder()
//                    .bucket(bucket)
//                    .stream(inputStream, inputStream.available(), -1)
//                    .object(fileName2).build();
//            try {
//                minioClient.putObject(putObjectArgs);
//                System.out.println(makeFileUrl(bucket, fileName2));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }finally {
//                inputStream.close();
//                bos.close();
//            }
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
        data.put("authorContent", "本人理解并同意：贵司为订立和履行保险合同、提供相关服务及提升保险服务质量，需要对本人提供的个人信息进行收集、使用，并可能会与第三方机构、组织或个人（以下统称为第三方）开展合作，此类合作亦可能需要收集、使用或提供本人提供的个人信息。本人同意并授权贵司进行以下行为：\n" +
                "\n" +
                "个人信息的收集\n" +
                "收集本人向贵司申请办理投保、保全、理赔等业务时提供的全部个人信息，包括但不限于投保人/被保险人/受益人的个人身份基本信息（包括：姓名、性别、国籍、出生日期、职业、工作单位、联系地址、联系电话、证件类型、证件号码、证件有效期等）、个人生物信息（包括：声音/声纹、人脸图像、面部特征等）、个人财产信息、个人健康信息、个人医疗信息等；\n" +
                "在法律允许的范围内从第三方机构查阅、收集与本人申请的业务有关的个人信息。第三方机构包括但不限于相关医疗机构、体检机构、其他保险公司、各地行业协会、司法机关、公安部门、司法鉴定中心、保险公估公司、再保公司、与保险事故相关单位及人士等。本人同意并授权上述各机构可向贵司提供个人信息。");
        data.put("userName", "c1d2787240cff34e70c1f0185138043c");
        data.put("idCard", "39b8a87123728fb47b01e4315bc378d8");
        data.put("authorDate", "2023/11/29");
        return data;
    }
}

