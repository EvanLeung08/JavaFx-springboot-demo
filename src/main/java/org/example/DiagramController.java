package org.example;

import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Component
public class DiagramController {

    private WebView webView;  // Add this class field
    public void initializeUI(Stage primaryStage) {
        webView = new WebView();
        TextArea textArea = new TextArea();
        Button generateBtn = new Button("生成图表");
        Button downloadBtn = new Button("下载图表");

        generateBtn.setOnAction(e -> {
            String mermaidScript = textArea.getText();
            String html = "<html><body><script src='https://cdn.jsdelivr.net/npm/mermaid/dist/mermaid.min.js'></script>" +
                    "<div class='mermaid'>" + mermaidScript + "</div>" +
                    "<script>mermaid.initialize({startOnLoad:true});</script></body></html>";
            webView.getEngine().loadContent(html);
        });

        downloadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("保存图表");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PNG 图片", "*.png"),
                new FileChooser.ExtensionFilter("所有文件", "*.*")
            );
            File file = fileChooser.showSaveDialog(primaryStage);
            if (file != null) {
                try {
                    // 创建WebView截图
                    BufferedImage image = SwingFXUtils.fromFXImage(webView.snapshot(null, null), null);
                    ImageIO.write(image, "png", file);
                    new Alert(Alert.AlertType.INFORMATION, "图表已保存到: " + file.getAbsolutePath()).show();
                } catch (IOException ex) {
                    new Alert(Alert.AlertType.ERROR, "保存失败: " + ex.getMessage()).show();
                }
            }
        });

        VBox root = new VBox(10, textArea, generateBtn, webView, downloadBtn);
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.setTitle("Mermaid图表生成器");
        primaryStage.show();
    }

    public void loadWebViewContent(String html) {
        Platform.runLater(() -> webView.getEngine().loadContent(html));
    }

    public BufferedImage captureWebView() {
        WritableImage snapshot = webView.snapshot(null, null);
        return SwingFXUtils.fromFXImage(snapshot, null);
    }
}