package org.example.grafika;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        int startX = 20;
        int startY = 15;

        Logic.coords[startX][startY] = 1;
        Logic.coords[startX - 1][startY] = 1;
        Logic.coords[startX][startY - 1] = 1;
        Logic.coords[startX][startY + 1] = 1;
        Logic.coords[startX + 1][startY - 1] = 1;

        StackPane root = new StackPane(canvas);
        stage.setScene(new Scene(root));
        stage.show();

        new javafx.animation.AnimationTimer() {
            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (now - lastUpdate >= 200_000_000) {
                    Logic.Draw(gc);
                    lastUpdate = now;
                }
            }
        }.start();
    }


    public static void main(String[] args) {
        launch(args);
    }
}