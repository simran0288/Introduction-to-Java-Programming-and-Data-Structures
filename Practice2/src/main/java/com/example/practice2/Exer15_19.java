package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_19 extends Application {
    int clickCount = 0;
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Circle circle = getCircle(pane);
        pane.getChildren().add(circle);

        long seconds = System.currentTimeMillis();

        pane.setOnMouseClicked(e -> {
            if (pane.getChildren().getFirst() instanceof Circle circle1 && circle1.contains(e.getX(), e.getY())) {
                pane.getChildren().remove(circle1);
                clickCount++;
                if (clickCount >= 20) {
                    long second2 = System.currentTimeMillis() - seconds;
                    Text text = new Text(10, 20,"Time spent is " + second2 + " milliseconds");
                    pane.getChildren().add(text);
                } else {
                    Circle circle2 = getCircle(pane);
                    pane.getChildren().add(circle2);
                }
            }
        });

        Scene scene = new Scene(pane, 500, 500);
        stage.setTitle("Exer15_19");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }

    public static Circle getCircle(Pane pane){
        double width = pane.getWidth();
        double height = pane.getHeight();
        double radius = 10;

        Circle circle = new Circle(10 + (Math.random() * (width - 10)), 10 + (Math.random() * (height - 10)), radius);
        circle.setFill(Color.color(Math.random(), Math.random(), Math.random()));

        return circle;
    }
}
