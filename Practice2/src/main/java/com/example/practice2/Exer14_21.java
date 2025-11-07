package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_21 extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new TwoCircles(), 400, 400);
        stage.setScene(scene);
        stage.setTitle("Exer14_21");
        stage.show();
    }
}
class TwoCircles extends Pane{
    private void paint(){
        double radius = 15;
        double x1 = radius + Math.random()*(getWidth() - 30);
        double y1 = radius + Math.random()*(getHeight() - 30);
        double x2 = radius + Math.random()*(getWidth() - 30);
        double y2 = radius + Math.random()*(getHeight() - 30);

        Circle c1 = new Circle(x1, y1 , radius);
        Circle c2 = new Circle(x2, y2, radius);

        Line l1 = new Line(x1, y1, x2, y2);
        double distance = Math.sqrt((x2-x1)*(x2-x1) + ((y2 - y1)*(y2-y1)));
        Text text = new Text((x1 + x2) / 2, (y1 + y2) / 2, Double.toString(distance));

        getChildren().clear();
        getChildren().addAll(c1, c2, l1, text);
    }

    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
    public void setHeight(double height) {
        super.setHeight(height);
        paint();  // Repaint when the height changes
    }
}
