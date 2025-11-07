package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Exer15_7 extends Application {
    @Override
    public void start(Stage stage){
        Circle circle = new Circle(60);
        circle.setStroke(Color.BLACK);
        circle.setFill(null);
        StackPane pane = new StackPane(circle);
        Scene scene = new Scene(pane, 200, 200);

        scene.setOnMousePressed(e ->
                circle.setFill(Color.BLACK));
        scene.setOnMouseReleased(e -> circle.setFill(null));
        stage.setTitle("Exer15_7");
        stage.setScene(scene);
        stage.show();
    }
}
