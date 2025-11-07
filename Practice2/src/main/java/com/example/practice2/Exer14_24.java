package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class Exer14_24 extends Application {
    @Override
    public void start(Stage stage) {
        String[] args = getParameters().getRaw().toArray(new String[0]);

        if (args.length < 10) {
            System.out.println("Invalid arguments");
            System.exit(0);
        }

        double x1 = Double.parseDouble(args[0]);
        double y1 = Double.parseDouble(args[1]);
        double x2 = Double.parseDouble(args[2]);
        double y2 = Double.parseDouble(args[3]);
        double x3 = Double.parseDouble(args[4]);
        double y3 = Double.parseDouble(args[5]);
        double x4 = Double.parseDouble(args[6]);
        double y4 = Double.parseDouble(args[7]);
        double pointX = Double.parseDouble(args[8]);
        double pointY = Double.parseDouble(args[9]);
        Pane pane = new Pane();
        Text text = new Text();
        Circle c1 = new Circle(pointX, pointY, 5);
        Polygon poly = new Polygon(x1, y1, x2, y2, x3, y3, x4, y4);
        poly.setFill(Color.WHITE);
        poly.setStroke(Color.BLACK);
        pane.getChildren().addAll(poly, c1);
        if (poly.contains(pointX, pointY)){
            text.setText("The point is inside the polygon");
        }
        else {
            text.setText("The point is not inside the polygon");
        }

        pane.getChildren().add(text);
        text.setX(100);
        text.setY(400);
        Scene scene = new Scene(pane, 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_24");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

