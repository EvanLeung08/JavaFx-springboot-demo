package org.example.service;

import org.example.DiagramController;
import org.springframework.stereotype.Service;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.FileCopyUtils;

@Service
public class DiagramService {
    
    @Autowired
    private DiagramController diagramController;

    public byte[] generateDiagramImage(String mermaidScript) {
        try {
            // 1. 生成HTML内容
            String html = "<html><body><script src='https://cdn.jsdelivr.net/npm/mermaid/dist/mermaid.min.js'></script>" +
                    "<div class='mermaid'>" + mermaidScript + "</div>" +
                    "<script>mermaid.initialize({startOnLoad:true});</script></body></html>";
            
            // 2. 加载HTML到WebView并等待渲染完成
            diagramController.loadWebViewContent(html);
            
            // 3. 获取WebView截图
            BufferedImage image = diagramController.captureWebView();
            
            // 4. 将图像转换为字节数组
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            return baos.toByteArray();
            
        } catch (IOException e) {
            throw new RuntimeException("生成图表失败", e);
        }
    }
}