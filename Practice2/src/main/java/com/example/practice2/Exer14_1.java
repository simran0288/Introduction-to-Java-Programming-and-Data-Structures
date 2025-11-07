package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exer14_1 extends Application {
    @Override
    public void start(Stage stage){
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(10,10,10,10));
        pane.setVgap(10);
        pane.setHgap(10);
        ImageView image1 = new ImageView("us.gif");
        ImageView image2 = new ImageView("uk.gif");
        ImageView image3 = new ImageView("ca.gif");
        ImageView image4 = new ImageView("china.gif");
        pane.add(image1, 0, 0);
        pane.add(image2, 1, 0);
        pane.add(image3, 0, 1);
        pane.add(image4, 1, 1);
        Scene scene = new Scene(pane, 400, 400);
        stage.setTitle("Exer14_1");
        stage.setScene(scene);
        stage.show();
    }
}

