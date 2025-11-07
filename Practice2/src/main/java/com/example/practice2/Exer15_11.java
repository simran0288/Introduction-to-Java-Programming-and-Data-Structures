package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class Exer15_11 extends Application {
    MyCirclePane circle = new MyCirclePane();

    @Override
    public void start(Stage stage) {

       circle.setOnKeyPressed(e -> {
           if (e.getCode() == KeyCode.DOWN)
               circle.moveDown();
           else if (e.getCode() == KeyCode.UP)
               circle.moveUp();
           else if (e.getCode() == KeyCode.LEFT)
               circle.moveLeft();
           else if (e.getCode() == KeyCode.RIGHT)
               circle.moveRight();
       });


        Scene scene = new Scene(circle, 400, 400);
        stage.setTitle("Exer15_3");
        stage.setScene(scene);
        stage.show();
        circle.requestFocus();
    }
}
