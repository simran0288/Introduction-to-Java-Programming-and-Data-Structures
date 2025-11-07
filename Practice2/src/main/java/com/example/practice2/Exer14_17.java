package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class Exer14_17 extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new MyHangMan(), 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_17");
        stage.show();
    }
}
class MyHangMan extends Pane{
    private void paint(){
        double width = getWidth();
        double height = getHeight();
        getChildren().clear();
        Arc arc = new Arc(90, width-50, 50, 20, 0, 180 );
        arc.setType(ArcType.OPEN);
        arc.setStroke(Color.BLACK);
        Polyline polygon = new Polyline(90, width - 70, 90, 20, 90 + width/2.5, 20, 90 + width/2.5, 20 + height/8);
        Circle circle = new Circle(90 + width/2.5, 20 + height/8 + height/10, height/10);
        circle.setFill(null);
        circle.setStroke(Color.BLACK);
        Polyline polygon2 = new Polyline(90 + width/2.5, 20 + height/8 + height/5, 90 + width/2.5, 20 + height/2,
                90 + width/2.5 - width/8, 20 + height/1.5);
        Line l1 = new Line(90 + width/2.5, 20 + height/2 , 90 + width/2.5 + width/8, 20 + height/1.5);
        arc.setFill(null);
        Line l2 = new Line(90 + width/2.5 - (height/10 * Math.sin(Math.PI/4)), 20 + height/8 + height/10 + (height/10 * Math.cos(Math.PI/4))
                , 90 + width/2.5 - width/4.5, 20 + height/2);
        Line l3 = new Line(90 + width/2.5 + (height/10 * Math.sin(Math.PI/4)), 20 + height/8 + height/10 + (height/10 * Math.cos(Math.PI/4))
                , 90 + width/2.5 + width/4.5, 20 + height/2);

        getChildren().addAll(arc, polygon, circle,polygon2,l1, l2, l3);
    }
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
}
