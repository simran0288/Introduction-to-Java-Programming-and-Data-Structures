package com.example.practice2;

import javafx.animation.PathTransition;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Exer15_25 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        double width = 200;
        double height = 200;
        Polyline polyline = new Polyline();
        polyline.setStroke(Color.RED);
        ObservableList<Double> list = polyline.getPoints();
        double scaleFactor = 50;
        for (int x = -170; x <= 170; x++) {
            double num = width + x;
            list.add(num);
            list.add((height - (scaleFactor * Math.sin((x / 100.0) * 2 * Math.PI))));
        }

        Text text3 = new Text(width , height + 13, "0");
        Text text4 = new Text(width - scaleFactor , height + 13, "-\u03c0");
        Text text5 = new Text(width - 2 * scaleFactor, height + 13, "-2π");
        Text text6 = new Text(scaleFactor + width, height + 13, "π");
        Text text7 = new Text(width + 2 * scaleFactor, height + 13, "2π");

        Line l1 = new Line(10, height, 2 * width - 10, height);
        Line l2 = new Line(width, 0, width, 2 * height);

        Polyline poly1 = new Polyline(2 * width  - 20, height - 10,
                2 * width  - 10,height, 2 * width  - 20, height  + 10);

        Text text1 = new Text(width + 15, 10, "Y");
        Text text2 = new Text(2 * width  - 10, height - 15, "X");

        Circle circle = new Circle( 10);
        circle.setFill(Color.GREEN);
        pane.getChildren().addAll(polyline, l1, l2, poly1, text2, text1, text4, text3, text5, text6, text7, circle);


        PathTransition pt = new PathTransition();
        pt.setDuration(Duration.millis(5000));
        pt.setPath(polyline);
        pt.setNode(circle);
        pt.setAutoReverse(false);
        pt.setCycleCount(PathTransition.INDEFINITE);
        pt.play();

        pane.setOnMousePressed(e -> {
            if (e.isSecondaryButtonDown())
                pt.pause();
            if (e.isPrimaryButtonDown())
                pt.play();
        });

        stage.setScene(new Scene(pane, 400, 400));
        stage.setTitle("Exer15_25");
        stage.show();
    }
}
