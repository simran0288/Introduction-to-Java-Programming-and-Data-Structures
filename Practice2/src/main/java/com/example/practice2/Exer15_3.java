package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Exer15_3 extends Application {
    MyCirclePane circle = new MyCirclePane();

    @Override
    public void start(Stage stage) {
        Button up = new Button("Up");
        Button down = new Button("Down");
        Button left = new Button("Left");
        Button right = new Button("Right");
        HBox hbox = new HBox(left, right, up, down);
        hbox.setSpacing(5);
        hbox.setAlignment(Pos.CENTER);

        up.setOnAction(e -> circle.moveUp());
        down.setOnAction(e -> circle.moveDown());
        left.setOnAction(e -> circle.moveLeft());
        right.setOnAction(e -> circle.moveRight());

        BorderPane pane = new BorderPane();

        pane.setCenter(circle);
        pane.setBottom(hbox);
        Scene scene = new Scene(pane, 400, 400);
        stage.setTitle("Exer15_3");
        stage.setScene(scene);
        stage.show();
    }
}

    class MyCirclePane extends Pane {

        private Circle circle = new Circle(100, 100,50);


        public MyCirclePane() {
            circle.setFill(null);
            circle.setStroke(Color.BLACK);
            getChildren().add(circle);
        }

        public void moveLeft() {
            circle.setCenterX(circle.getCenterX() > 5 ? circle.getCenterX() - 5 : circle.getCenterX());
        }

        public void moveRight() {
            circle.setCenterX(circle.getCenterX() < getWidth() - 5 ? circle.getCenterX() + 5 : circle.getCenterX());
        }

        public void moveUp() {
            circle.setCenterY(circle.getCenterY() > 5 ? circle.getCenterY() - 5 : circle.getCenterY());
        }

        public void moveDown() {
            circle.setCenterY(circle.getCenterY() < getHeight() - 5 ? circle.getCenterY() + 5 : circle.getCenterY());
        }
    }

