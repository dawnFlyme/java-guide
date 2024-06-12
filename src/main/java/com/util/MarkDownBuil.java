package com.util;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.xhtmlrenderer.swing.Java2DRenderer;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MarkDownBuil {
    public static void main(String[] args) {

        List<ApiFailedInfo> apiFailedInfos = new ArrayList<>();

        apiFailedInfos.add(new ApiFailedInfo("保司A", "异常信息A", 10));
        apiFailedInfos.add(new ApiFailedInfo("保司B", "异常信息B", 5));
        apiFailedInfos.add(new ApiFailedInfo("保司C", "异常信息C", 2));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("## 保司TKE接口调用异常提醒\n");
        stringBuilder.append("| 保司名称 | 异常信息 | 异常条数 |\n");
        stringBuilder.append("| ---- | ---- | ---- |\n");
        for (ApiFailedInfo apiFailedInfo : apiFailedInfos) {
            stringBuilder.append("|")
                    .append(apiFailedInfo.getCompanyName()).append("|")
                    .append(apiFailedInfo.getFailedMsg()).append("|")
                    .append(apiFailedInfo.getAlarmNum()).append("|").append("\n");
        }
        System.out.println(stringBuilder);

        // 创建 Markdown 解析器和 HTML 渲染器
        Parser parser = Parser.builder().build();
        HtmlRenderer renderer = HtmlRenderer.builder().build();

        // 解析 Markdown 并渲染为 HTML
        Node document = parser.parse(stringBuilder.toString());
        String html = renderer.render(document);

        System.out.println(html); // 输出 HTML

        // 使用 Flying Saucer 将 HTML 渲染为图片
        try {
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = image.createGraphics();
            g2d.dispose();

            // 创建 Flying Saucer 渲染器
            Java2DRenderer java2dRenderer = new Java2DRenderer(html, 400, 200);
            BufferedImage bufferedImage = java2dRenderer.getImage();

            // 保存图片
            File output = new File("table.png");
            ImageIO.write(bufferedImage, "png", output);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
