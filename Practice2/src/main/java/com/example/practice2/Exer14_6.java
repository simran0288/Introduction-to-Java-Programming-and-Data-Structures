package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.shape.Rectangle;

public class Exer14_6 extends Application {
    @Override
    public void start(Stage stage) {
        GridPane pane = new GridPane(8, 8);
        pane.setVgap(0);
        pane.setHgap(0);
        for (int i = 0; i < 8; i++){
            for (int j = 1; j < 9; j++){
                Rectangle rect = new Rectangle(30,30);
                rect.setStroke(Color.BLACK);
                if ((i + j) % 2 != 0){
                    rect.setFill(Color.WHITE);
                }
                else
                    rect.setFill(Color.BLACK);
                pane.add(rect, j, i);
            }
        }
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setTitle("Exer14_6");
        stage.show();
    }
}
