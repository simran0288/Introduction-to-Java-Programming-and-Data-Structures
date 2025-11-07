package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;

public class Exer14_20 extends Application {
    @Override
    public void start(Stage stage){
        Pane pane = new Pane();
        drawArrowLine(100, 200, 150, 140, pane);
        Scene scene = new Scene(pane, 400, 400);
        stage.setScene(scene);
        stage.setTitle("Exer14_20");
        stage.show();
    }

    public static void drawArrowLine(double startX, double startY, double endX, double endY, Pane pane){
        Line l1 = new Line(startX, startY, endX, endY);
        pane.getChildren().add(l1);
        double deltaX = endX - startX;
        double deltaY = endY - startY;

        double angle = Math.atan2(deltaY, deltaX);  // Use Math.atan2 to calculate the angle
        double arrowWidth = 10;

        Polyline poly = new Polyline(endX - (arrowWidth * Math.cos(angle - Math.PI/6)), endY - (arrowWidth * Math.sin(angle - Math.PI/6)),endX, endY,
                endX - (arrowWidth * Math.cos(angle + Math.PI/6)), endY - (arrowWidth * Math.sin(angle + Math.PI/6)));
        pane.getChildren().add(poly);

    }
}
