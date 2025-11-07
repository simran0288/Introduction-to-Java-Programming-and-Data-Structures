package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_15 extends Application {
    public void start(Stage stage){
        StackPane pane = new StackPane();
        double width = 80, startY = 40;
        double startX = 40;
        double x = width * Math.cos(Math.PI/4);
        double y = width * Math.sin(Math.PI/4);
        Polygon polygon = new Polygon(startX, startY , startX + width, startY, startX + width + x, startY + y,
                startX + width + x, startY + width + y, startX + width, startY + width + 2 * y, startX, startY + width + 2 * y,
                startX - x , startY + width + y,
                startX - x, startY +  y);
        polygon.setFill(Color.RED);
        Text text = new Text("STOP");
        text.setFont(Font.font("Times New Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 58));
        text.setFill(Color.WHITE);
        pane.getChildren().addAll(polygon, text);
        stage.setScene(new Scene(pane, 800, 400));
        stage.setTitle("Exer14_15");
        stage.show();
    }
}
