package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_14 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Polygon poly = new Polygon(40, 20, 70 , 40, 60, 80, 45, 45, 20, 60);
        poly.setStroke(Color.BLACK);
        poly.setFill(Color.WHITE);
        Text text1 = new Text(150, 80,"");
        pane.getChildren().addAll(poly, text1);

        Scene scene = new Scene(pane, 400, 400);

        pane.setOnMouseMoved(e -> {
                    if (poly.contains(e.getX(), e.getY())) {
                        text1.setText("Mouse point is inside the polygon");
                    } else
                        text1.setText("Mouse point is outside the polygon");
                });
        stage.setTitle("Exer15_14");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();

    }
}
