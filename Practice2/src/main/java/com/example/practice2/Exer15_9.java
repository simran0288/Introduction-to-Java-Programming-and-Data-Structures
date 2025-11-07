package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;

public class Exer15_9 extends Application {
    @Override
    public void start(Stage stage){

        StackPane pane = new StackPane();

        Polyline l1 = new Polyline(100, 100);
        Scene scene = new Scene(pane, 200, 200);



        pane.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.DOWN){
                l1.getPoints().addAll(l1.getPoints().get(l1.getPoints().size()-2), l1.getPoints().getLast() + 10);
            }
            else if (e.getCode() == KeyCode.UP){
                l1.getPoints().addAll(l1.getPoints().get(l1.getPoints().size()-2), l1.getPoints().getLast() - 10);
            }
            else if (e.getCode() == KeyCode.LEFT){
                l1.getPoints().addAll(l1.getPoints().get(l1.getPoints().size()-2) - 10, l1.getPoints().getLast());
            }
            else if (e.getCode() == KeyCode.RIGHT){
                l1.getPoints().addAll(l1.getPoints().get(l1.getPoints().size()-2) + 10, l1.getPoints().getLast());
            }
        });

        pane.getChildren().add(l1);

        stage.setTitle("Exer15_9");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }
}
