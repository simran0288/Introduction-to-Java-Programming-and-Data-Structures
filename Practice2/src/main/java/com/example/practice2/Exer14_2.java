package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exer14_2 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(20);
        pane.setVgap(20);
        pane.setPadding(new Insets(20,20,20,20));
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                int num = (int) (Math.random()*3);
                if (num == 0){
                    pane.add(new ImageView("o.gif"),j , i);
                }
                if (num == 1){
                    pane.add(new ImageView("x.gif"),j , i);
                }
            }
        }
        Scene scene = new Scene(pane, 400, 400);
        stage.setScene(scene);
        stage.setTitle("Exer14_2");
        stage.show();
    }
}
