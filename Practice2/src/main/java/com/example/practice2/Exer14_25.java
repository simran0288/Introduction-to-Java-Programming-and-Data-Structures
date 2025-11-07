package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;

public class Exer14_25 extends Application {
    @Override
    public void start(Stage stage) {

        stage.setScene(new Scene(new PolygonOnCircle(), 300, 300));
        stage.setTitle("Exer14_25");
        stage.show();
    }
}
class PolygonOnCircle extends Pane{
    private void paint(){
        double r = 40;
        double centreX = getWidth()/2;
        double centreY = getHeight()/ 2;
        ArrayList<Double> array = new ArrayList<>();
        double angle = Math.random() * 2 * Math.PI;
        double angle2 = Math.random() * 2 * Math.PI;
        double angle3 = Math.random() * 2 * Math.PI;
        double angle4 = Math.random() * 2 * Math.PI;
        double angle5 = Math.random() * 2 * Math.PI;
        array.add(angle);
        array.add(angle2);
        array.add(angle3);
        array.add(angle4);
        array.add(angle5);
        Collections.sort(array);
        double x = r * Math.cos(array.get(0));
        double y = r * Math.sin(array.get(0));
        double x2 = r * Math.cos(array.get(1));
        double y2 = r * Math.sin(array.get(1));
        double x3 = r * Math.cos(array.get(2));
        double y3 = r * Math.sin(array.get(2));
        double x4 = r * Math.cos(array.get(3));
        double y4 = r * Math.sin(array.get(3));
        double x5 = r * Math.cos(array.get(4));
        double y5 = r * Math.sin(array.get(4));
        Circle c1 = new Circle(centreX, centreY, r);
        c1.setStroke(Color.BLACK);
        c1.setFill(null);
        Polygon poly = new Polygon(centreX + x, centreY + y,centreX + x2,centreY +  y2, centreX + x3, centreY + y3, centreX + x4,
                centreY + y4, centreX + x5, centreY + y5);
        poly.setStroke(Color.BLACK);
        poly.setFill(null);
        getChildren().clear();
        getChildren().addAll(c1,poly);
    }

    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
    public void setHeight(double height){
        super.setHeight(height);
        paint();
    }
}
