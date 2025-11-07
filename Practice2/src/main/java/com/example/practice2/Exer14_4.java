package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_4 extends Application {
    @Override
    public void start(Stage stage) {
        HBox pane = new HBox();
        pane.setSpacing(20);
        pane.setPadding(new Insets(20));
        for (int i = 0; i < 5; i++){
            Text text = new Text("Java");
            text.setFill(Color.color(Math.random(), Math.random(), Math.random()));
            text.setOpacity(Math.random());
            text.setFont(Font.font("Times Roman", FontWeight.BOLD, FontPosture.ITALIC, 22));
            text.setRotate(90);
            pane.getChildren().add(text);
        }
        Scene scene = new Scene(pane, 500, 500);
        stage.setTitle("Exer14_4");
        stage.setScene(scene);
        stage.show();
    }
}
