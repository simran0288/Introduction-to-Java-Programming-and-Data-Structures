package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_22 extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new TwoCircles2(), 400, 400);
        stage.setScene(scene);
        stage.setTitle("Exer14_22");
        stage.show();
    }
}
class TwoCircles2 extends Pane{
    private void paint(){
        double radius = 15;
        double x1 = radius + Math.random()*(getWidth() - 30);
        double y1 = radius + Math.random()*(getHeight() - 30);
        double x2 = radius + Math.random()*(getWidth() - 30);
        double y2 = radius + Math.random()*(getHeight() - 30);

        Circle c1 = new Circle(x1, y1 , radius);
        c1.setFill(Color.WHITE);
        c1.setStroke(Color.BLACK);
        Circle c2 = new Circle(x2, y2, radius);
        c2.setFill(Color.WHITE);
        c2.setStroke(Color.BLACK);
        Text text1 = new Text(x1, y1, "1");
        Text text2 = new Text(x2, y2, "2");
        double angle1 = Math.atan2(y2-y1, x2-x1);
        double angle2 = Math.atan2(x2-x1, y2-y1);

        Line l1 = new Line(x1 + radius * Math.sin(angle2), y1 + radius * Math.cos(angle2),
                x2 - radius * Math.cos(angle1), y2 - radius * Math.sin(angle1));


        getChildren().clear();
        getChildren().addAll(c1, c2, l1, text1,text2);
    }

    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
    public void setHeight(double height) {
        super.setHeight(height);
        paint();
    }
}
