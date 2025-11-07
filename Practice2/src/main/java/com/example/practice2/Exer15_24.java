package com.example.practice2;

import javafx.animation.PathTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Exer15_24 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Arc arc = new Arc(200, 150, 150, 60, -30, -120);
        arc.setFill(Color.WHITE);
        arc.setStroke(Color.BLACK);
        arc.setType(ArcType.OPEN);
        Circle circle = new Circle(200, 210, 10);
        circle.setFill(Color.YELLOW);
        pane.getChildren().addAll(arc, circle);

        PathTransition pt = new PathTransition();
        pt.setDuration(Duration.millis(2000));
        pt.setPath(arc);
        pt.setNode(circle);
        pt.setAutoReverse(true);
        pt.setCycleCount(PathTransition.INDEFINITE);
        pt.play();

        pane.setOnMousePressed(e -> pt.pause());
        pane.setOnMouseReleased(e -> pt.play());

        stage.setScene(new Scene(pane, 400, 400));
        stage.setTitle("Exer15_24");
        stage.show();
    }
}
