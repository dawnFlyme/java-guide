package com.pdf;

import cn.hutool.core.io.FileUtil;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;

public class PdfTemplateFiller {
    public static void main(String[] args) {
        String src = "/Users/xiaofei.zhang/WorkSpace/java-guide/src/main/java/com/pdf/icbc-axa-authority.pdf";  // 替换为你的 PDF 模板路径

        try {
            PdfReader reader = new PdfReader(Files.newInputStream(new File(src).toPath()));
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            PdfStamper ps = new PdfStamper(reader, bos);
            // 使用中文字体
            BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
            ArrayList<BaseFont> fontList = new ArrayList<>();
            fontList.add(bf);

            //填充模板数据
            AcroFields fields = ps.getAcroFields();
            fields.setSubstitutionFonts(fontList);


            fields.setField("userName", "淘小宝");
            fields.setField("gender", "男");
            fields.setField("provinceCity", "北京市");
            fields.setField("area", "东城区");
            fields.setField("address", "北京市东城区侨福芳草地大厦C802");
            fields.setField("phone", "15201243425");
            fields.setField("idCard", "152222199804019087");
            fields.setField("deviceAddress", "北京市东城区侨福芳草地大厦C802");
            fields.setField("devicePhone", "15201243425");

            fields.setField("nameMd5", "0c034322a36500a3510446e7668180cb");
            fields.setField("idMd5", "0c034322a36500a3510446e7668180cb");
            fields.setField("year", "2025");
            fields.setField("month", "3");
            fields.setField("day", "6");

            for (int i = 1; i <= 5; i++) {
                fields.setField("emergencyName" + i, "京小东");
                fields.setField("emergencyRelation" + i, "朋友");
                fields.setField("emergencyPhone" + i, "15201243425");
                fields.setField("emergencyAddress" + i, "北京市东城区侨福芳草地大厦C802");
            }

            //健康状况 传入 1-5
            fields.setField("health1", "Yes", true);

            //居住情况 传入 1-6
            fields.setField("live2", "Yes", true);

            fields.setField("communityPhone", "010-4059178");
            fields.setField("propertyTelephone", "010-4059178");
            fields.setField("drugAllergyDesc", "阿莫西林，头孢等");
            fields.setField("optimumRoute", "从小区东门进，走到头楼，然后从电梯上到楼");
            fields.setField("appointDate", "2024年7月8日");
            fields.setField("applicantName", "淘小宝");


            //必须要调用这个，否则文档不会生成的
            ps.setFormFlattening(true);
            ps.close();

            InputStream inputStream = new ByteArrayInputStream(bos.toByteArray());
            FileUtil.writeFromStream(inputStream, "E:\\ALearn\\java-guide\\src\\main\\java\\com\\pdf\\home_care_service_template_fill.pdf");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
