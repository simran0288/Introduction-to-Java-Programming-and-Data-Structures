package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Exer15_18 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        double width = 60;
        double height = 40;
        Rectangle rect = new Rectangle(40, 40, width, height);
        Pane pane = new Pane(rect);

        pane.setOnMouseDragged(e -> {
            if (rect.contains(e.getX(), e.getY())){
                rect.setX(e.getX() - width / 2.0);
                rect.setY(e.getY() - height / 2.0);
            }
        });
        Scene scene = new Scene(pane, 300, 300);
        stage.setTitle("Exer15_18");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }
}
