package com.example.practice2;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


public class Exer15_15 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        pane.setOnMousePressed(e -> {
            if (e.isPrimaryButtonDown()) {
                Circle circle = new Circle(e.getX(), e.getY(), 5);
                circle.setFill(Color.WHITE);
                circle.setStroke(Color.BLACK);
                pane.getChildren().add(circle);
            } else if (e.isSecondaryButtonDown()) {
                ObservableList<Node> nodes = pane.getChildren();
                for (int i = 0; i <nodes.size(); i++) {
                    if (nodes.get(i).contains(e.getX(), e.getY())) {
                        nodes.remove(i);
                        return;
                    }
                }
            }
        });
        Scene scene = new Scene(pane);
        stage.setTitle("Exer15_15");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }
}
