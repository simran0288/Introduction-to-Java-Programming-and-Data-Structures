package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.shape.Rectangle;

public class Exer15_2 extends Application {
    @Override
    public void start(Stage stage){
        StackPane pane = new StackPane();
        Rectangle r1 = new Rectangle(90, 50);
        r1.setFill(null);
        r1.setStroke(Color.BLACK);
        pane.getChildren().add(r1);
        Button rotate = new Button("Rotate");
        rotate.setOnMouseClicked(e -> {
            r1.setRotate(r1.getRotate() - 15);
        });

        StackPane p2 = new StackPane(rotate);

        BorderPane bPane = new BorderPane();
        bPane.setCenter(pane);
        bPane.setBottom(p2);
        Scene scene = new Scene(bPane, 400, 400);
        stage.setTitle("Exer15_2");
        stage.setScene(scene);
        stage.show();
    }

}
