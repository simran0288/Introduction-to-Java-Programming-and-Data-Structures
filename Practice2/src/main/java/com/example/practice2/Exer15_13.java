package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_13 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Rectangle rect = new Rectangle(100, 60, 100, 40);
        rect.setStroke(Color.BLACK);
        rect.setFill(Color.WHITE);
        Text text1 = new Text(150, 80,"");
        pane.getChildren().addAll(rect, text1);

        Scene scene = new Scene(pane, 400, 400);

        pane.setOnMouseMoved(e -> {
            text1.setText( "Mouse point is "+ (rect.contains(e.getX(), e.getY()) ?
                    "inside " : "outside ") + "the rectangle");});
        stage.setTitle("Exer15_13");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();

    }
}
