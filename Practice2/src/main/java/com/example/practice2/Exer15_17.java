package com.example.practice2;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_17 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();

        Text text = new Text(0, 0,"\nINSTRUCTION\nAdd: Left Click\nRemove: Right Click");
        pane.getChildren().add(text);

        pane.setOnMousePressed(e -> {

            if (e.isPrimaryButtonDown()) {
                Circle circle = new Circle(e.getX(), e.getY(), 5);
                circle.setFill(Color.WHITE);
                circle.setStroke(Color.BLACK);
                pane.getChildren().add(circle);

            } else if (e.isSecondaryButtonDown()) {
                ObservableList<Node> nodes1 = pane.getChildren();
                for (int i = 0; i <nodes1.size(); i++) {
                    if (nodes1.get(i).contains(e.getX(), e.getY())) {
                        nodes1.remove(i);
                        return;
                    }
                }
            }
            ObservableList<Node> nodes = pane.getChildren();

            for (Node node: nodes){
                if (node instanceof Rectangle){
                    nodes.remove(node);
                }
            }
        });
        pane.setOnMouseReleased(e ->{

            pane.getChildren().add(getRectangle(pane));

        });


        Scene scene = new Scene(pane, 300, 300);
        stage.setTitle("Exer15_17");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }

    public static Rectangle getRectangle(Pane pane) {
        ObservableList<Node> nodes = pane.getChildren();
        if (!nodes.isEmpty()) {
            double startX = pane.getWidth();
            double startY  = pane.getHeight();
            double endX = 0;
            double endY = 0 ;
            double radius  = 10;
            for (Node node : nodes) {
                if (node instanceof Circle circle) {
                    radius = circle.getRadius();
                    if (circle.getCenterX() < startX)
                        startX = circle.getCenterX();
                    if (circle.getCenterY() < startY)
                        startY = circle.getCenterY();
                    if (circle.getCenterX() > endX)
                        endX = circle.getCenterX();
                    if (circle.getCenterY() > endY)
                        endY = circle.getCenterY();
                }
            }
            double finalStartX = startX - radius;
            double finalStartY = startY - radius;
            double width = endX - startX + 2 * radius;
            double height = endY - startY + 2 * radius;
            Rectangle rect = new Rectangle(finalStartX, finalStartY, width, height);
            rect.setStroke(Color.BLACK);
            rect.setFill(null);
            return rect;
        }
        return null;
    }
}
