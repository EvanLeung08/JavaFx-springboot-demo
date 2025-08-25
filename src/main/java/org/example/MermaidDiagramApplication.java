package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import javafx.application.Application;
import javafx.stage.Stage;

@SpringBootApplication
public class MermaidDiagramApplication extends Application {
    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        DiagramController controller = new DiagramController();
        controller.initializeUI(primaryStage);
    }
}