package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Collections;

public class Exer15_21 extends Application {
    static double smallRadius = 5;
    static Circle c1 = new Circle(smallRadius);
    static Circle c2 = new Circle(smallRadius);
    static Circle c3 = new Circle(smallRadius);

    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();

        Circle c4 = new Circle(250, 250, 150);
        c4.setFill(null);
        c4.setStroke(Color.BLACK);
        c4.setStrokeWidth(5);
        getTriangle2(c4, pane);

        Exer15_20.getAngles(c1, c2, c3, pane);

        pane.getChildren().add(c4);

        pane.setOnMouseDragged(e -> {
            if (c4.contains(e.getX(), e.getY())) {

                if (c1.contains(e.getX(), e.getY())) {

                    c1.setCenterX(e.getX());
                    c1.setCenterY(e.getY());

                    pane.getChildren().clear();
                    pane.getChildren().addAll(Exer15_20.getTriangle(c1, c2, c3), c1, c2, c3, c4);
                    Exer15_20.getAngles(c1, c2, c3, pane);

                } else if (c2.contains(e.getX(), e.getY())) {

                    c2.setCenterX(e.getX());
                    c2.setCenterY(e.getY());

                    pane.getChildren().clear();
                    pane.getChildren().addAll(Exer15_20.getTriangle(c1, c2, c3), c1, c2, c3, c4);
                    Exer15_20.getAngles(c1, c2, c3, pane);

                }

                if (c3.contains(e.getX(), e.getY())) {

                    c3.setCenterX(e.getX());
                    c3.setCenterY(e.getY());

                    pane.getChildren().clear();
                    pane.getChildren().addAll(Exer15_20.getTriangle(c1, c2, c3), c1, c2, c3, c4);
                    Exer15_20.getAngles(c1, c2, c3, pane);

                }
            }
        });

        Scene scene = new Scene(pane, 500, 500);
        stage.setTitle("Exer15_21");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();



    }
    public static void getTriangle2(Circle c4, Pane pane){
        double r = c4.getRadius();
        double centreX = c4.getCenterX();
        double centreY = c4.getCenterY();
        ArrayList<Double> array = new ArrayList<>();
        double angle = Math.random() * 2 * Math.PI;
        double angle2 = Math.random() * 2 * Math.PI;
        double angle3 = Math.random() * 2 * Math.PI;
        array.add(angle);
        array.add(angle2);
        array.add(angle3);

        Collections.sort(array);
        double x = r * Math.cos(array.get(0));
        double y = r * Math.sin(array.get(0));
        double x2 = r * Math.cos(array.get(1));
        double y2 = r * Math.sin(array.get(1));
        double x3 = r * Math.cos(array.get(2));
        double y3 = r * Math.sin(array.get(2));

        c4.setStroke(Color.BLACK);
        c4.setFill(null);
        Polygon poly = new Polygon(centreX + x, centreY + y,centreX + x2,centreY +  y2, centreX + x3, centreY + y3);

        c1.setCenterX(centreX + x);
        c1.setCenterY(centreY + y);

        c2.setCenterX(centreX + x2);
        c2.setCenterY(centreY +  y2);

        c3.setCenterX(centreX + x3);
        c3.setCenterY(centreY + y3);

        poly.setStroke(Color.BLACK);
        poly.setFill(Color.WHITE);
        pane.getChildren().clear();
        pane.getChildren().addAll( poly, c1, c2, c3);
    }
}
