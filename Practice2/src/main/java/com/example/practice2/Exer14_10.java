package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Exer14_10 extends Application {
    @Override
    public void start(Stage stage){
        double startX = 100;
        double startY = 100;
        double ellipseRadiusX = 100;
        double ellipseRadiusY = 30;
        double cylinderHeight = 100;
        Pane pane = new Pane();
        Ellipse ellipse1 = new Ellipse(startX, startY, ellipseRadiusX, ellipseRadiusY);
        ellipse1.setFill(null);
        ellipse1.setStroke(Color.BLACK);
        pane.getChildren().add(ellipse1);
        Ellipse ellipse2 = new Ellipse(startX, startY + cylinderHeight, ellipseRadiusX, ellipseRadiusY);
        ellipse2.setStroke(Color.BLACK);
        ellipse2.setFill(null);
        Line l1 = new Line(startX - ellipseRadiusX, startY, startX - ellipseRadiusX, startY + cylinderHeight);
        Line l2 = new Line(startX + ellipseRadiusX, startY, startX + ellipseRadiusX, startY + cylinderHeight);
        pane.getChildren().addAll(l1, ellipse2, l2);
        Scene scene = new Scene(pane, 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_10");
        stage.show();
    }
}
