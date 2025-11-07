package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_16 extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        double radius = 10;


        Circle c1 = new Circle(40, 40, radius);
        c1.setStroke(Color.BLACK);
        c1.setFill(Color.WHITE);


        Circle c2 = new Circle(120, 150, radius);
        c2.setStroke(Color.BLACK);
        c2.setFill(Color.WHITE);

        double x1 = c1.getCenterX();
        double x2 = c2.getCenterX();
        double y1 = c1.getCenterY();
        double y2 = c2.getCenterY();

        Line line = new Line(c1.getCenterX(), c1.getCenterY(),
                c2.getCenterX(), c2.getCenterY());

        Text text = new Text((x2 + x1 ) / 2.0, (y2 + y1) / 2.0, Double.toString(Math.sqrt((x2-x1)*(x2-x1) + ((y2 - y1)*(y2-y1)))));
        System.out.println((y2 - y1) / 2.0);

        Pane pane = new Pane(line, c1, c2, text);

        pane.setOnMouseDragged(e -> {

            if (c1.contains(e.getX(), e.getY())){
                double newX1 = e.getX();
                double newY1 = e.getY();
                double newX2 = c2.getCenterX();
                double newY2 = c2.getCenterY();

                c1.setCenterX(newX1);
                c1.setCenterY(newY1);
                line.setStartX(newX1);
                line.setStartY(newY1);
                line.setEndX(newX2);
                line.setEndY(newY2);
                text.setText(Double.toString(Math.sqrt((newX2 - newX1)*(newX2 - newX1) + ((newY2 - newY1)*(newY2 - newY1)))));
                text.setX((newX2 + newX1) / 2.0);
                text.setY( (newY2 + newY1) / 2.0);}

            else if (c2.contains(e.getX(), e.getY())) {
                double newX2 = e.getX();
                double newY2 = e.getY();
                double newX1 = c1.getCenterX();
                double newY1 = c1.getCenterY();

                c2.setCenterX(newX2);
                c2.setCenterY(newY2);
                line.setStartX(newX1);
                line.setStartY(newY1);
                line.setEndX(newX2);
                line.setEndY(newY2);

                text.setText(Double.toString(Math.sqrt((newX2 - newX1)*(newX2 - newX1) + ((newY2 - newY1) * (newY2 - newY1)))));
                text.setX((newX1 + newX2) / 2.0);
                text.setY( (newY1 +  newY2) / 2.0);
            }
        });

        Scene scene = new Scene(pane, 400, 400);
        stage.setTitle("Exer15_16");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }
}
