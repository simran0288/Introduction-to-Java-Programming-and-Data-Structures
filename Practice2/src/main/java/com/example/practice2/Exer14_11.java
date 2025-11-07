package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class Exer14_11 extends Application {
    @Override
    public void start(Stage stage)  {
        Pane pane = new Pane();
        Circle circle = new Circle(400, 400, 300);
        circle.setFill(null);
        circle.setStroke(Color.BLACK);
        Ellipse ellipse1 = new Ellipse(250, 300, 60, 40);
        ellipse1.setFill(null);
        ellipse1.setStroke(Color.BLACK);
        Ellipse ellipse2 = new Ellipse(550, 300, 60, 40);
        ellipse2.setFill(null);
        ellipse2.setStroke(Color.BLACK);
        Ellipse ellipse3 = new Ellipse(250, 300, 30, 30);
        Ellipse ellipse4 = new Ellipse(550, 300, 30, 30);
        Line l1 = new Line(400, 315, 360, 550);
        Line l2 = new Line(400, 315, 440, 550);
        Line l3 = new Line(360, 550, 440, 550);
        Arc arc = new Arc(400, 500, 220, 100, -160, 150);
        arc.setType(ArcType.OPEN);
        arc.setFill(null);
        arc.setStroke(Color.BLACK);
        pane.getChildren().addAll(circle, ellipse1, ellipse2, ellipse3, ellipse4, l1, l2, l3, arc);
        Scene scene = new Scene(pane, 800, 800);
        stage.setTitle("Exer14_11");
        stage.setScene(scene);
        stage.show();
    }
}
