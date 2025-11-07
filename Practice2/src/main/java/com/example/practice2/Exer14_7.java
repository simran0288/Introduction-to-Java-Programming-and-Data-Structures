package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Exer14_7 extends Application {
    @Override
    public void start(Stage stage){
        GridPane pane = new GridPane(10, 10);
        pane.setVgap(0);
        pane.setHgap(0);
        for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j++){
                TextField field = new TextField();
                int num = (int) (Math.random() * 2);
                field.setPrefColumnCount(1);
                field.setText(Integer.toString(num));
                pane.add(field, j ,i);
                field.setAlignment(Pos.CENTER);
            }
        }
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setTitle("Exer14_7");
        stage.show();
    }
}
