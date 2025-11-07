package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Arrays;

public class Exer15_20 extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        Pane pane = new Pane();

        double radius = 10;


        Circle c1 = new Circle(40, 40, radius);


        Circle c2 = new Circle(120, 150, radius);


        Circle c3 = new Circle(70, 60, radius);

        Polygon polygon = getTriangle(c1, c2, c3);

        pane.getChildren().addAll(polygon, c1, c2, c3);

        getAngles(c1, c2, c3, pane);

        pane.setOnMouseDragged(e -> {

            if (c1.contains(e.getX(), e.getY())) {

                c1.setCenterX(e.getX());
                c1.setCenterY(e.getY());

                pane.getChildren().clear();
                pane.getChildren().addAll(getTriangle(c1, c2, c3), c1, c2, c3);
                getAngles(c1,c2, c3, pane);

            }

            else if (c2.contains(e.getX(), e.getY())) {

                c2.setCenterX(e.getX());
                c2.setCenterY(e.getY());

                pane.getChildren().clear();
                pane.getChildren().addAll(getTriangle(c1, c2, c3), c1, c2, c3);
                getAngles(c1,c2, c3, pane);

            }

            if (c3.contains(e.getX(), e.getY())) {

                c3.setCenterX(e.getX());
                c3.setCenterY(e.getY());

                pane.getChildren().clear();
                pane.getChildren().addAll( getTriangle(c1, c2, c3), c1, c2, c3);
                getAngles(c1, c2, c3, pane);

            }
        });

        Scene scene = new Scene(pane, 400, 400);
        stage.setTitle("Exer15_20");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }

    public static Polygon getTriangle(Circle c1, Circle c2, Circle c3){
        Polygon poly =  new Polygon(c1.getCenterX(), c1.getCenterY(),
                c2.getCenterX(), c2.getCenterY(), c3.getCenterX(), c3.getCenterY());
        poly.setFill(Color.WHITE);
        poly.setStroke(Color.BLACK);
        return poly;
    }

    public static void getAngles(Circle c1, Circle c2, Circle c3, Pane pane){

        double x1 = c1.getCenterX();
        double y1 = c1.getCenterY();
        double x2 = c2.getCenterX();
        double y2 = c2.getCenterY();
        double x3 = c3.getCenterX();
        double y3 = c3.getCenterY();

        double a = Math.sqrt((x2 - x3) * (x2 - x3) + (y2 - y3) * (y2 - y3));
        double b = Math.sqrt((x1 - x3) * (x1 - x3) + (y1 - y3) * (y1 - y3));
        double c = Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
        // Compute three angles
        Text A = new Text(c1.getCenterX() - c1.getRadius(), c1.getCenterY() - c1.getRadius(),
                String.format("%.2f", Math.toDegrees(Math.acos((a * a - b * b - c * c) / (-2 * b * c)))));
        Text B = new Text(c2.getCenterX() - c2.getRadius(), c2.getCenterY() - c2.getRadius(),
                String.format("%.2f", Math.toDegrees(Math.acos((b * b - a * a - c * c) / (-2 * a * c)))));
        Text C = new Text(c3.getCenterX() - c3.getRadius(), c3.getCenterY() - c3.getRadius(),
                String.format("%.2f", Math.toDegrees(Math.acos((c * c - b * b - a * a) / (-2 * a * b)))));

        pane.getChildren().addAll(A, B, C);

    }
}
