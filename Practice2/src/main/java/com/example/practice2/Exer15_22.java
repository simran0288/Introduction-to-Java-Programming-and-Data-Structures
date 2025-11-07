package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.stage.Stage;


public class Exer15_22 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(new CylinderResize(), 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer15_22");
        stage.show();
    }
}
class CylinderResize extends Pane{
    private void paint(){
        double startX = getWidth()/2.0;
        getChildren().clear();
        double startY = getHeight() / 3.0;
        double ellipseRadiusX = getWidth() / 4.0;
        double ellipseRadiusY = getHeight() / 10.0;
        double cylinderHeight = getHeight() / 2.0;
        Ellipse ellipse1 = new Ellipse(startX, startY, ellipseRadiusX, ellipseRadiusY);
        ellipse1.setFill(null);
        ellipse1.setStroke(Color.BLACK);
        Ellipse ellipse2 = new Ellipse(startX, startY + cylinderHeight, ellipseRadiusX, ellipseRadiusY);
        ellipse2.setStroke(Color.BLACK);
        ellipse2.setFill(null);
        Line l1 = new Line(startX - ellipseRadiusX, startY, startX - ellipseRadiusX, startY + cylinderHeight);
        Line l2 = new Line(startX + ellipseRadiusX, startY, startX + ellipseRadiusX, startY + cylinderHeight);
        getChildren().addAll(ellipse1, l1, ellipse2, l2);
    }

    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
    public void setHeight(double height){
        super.setHeight(height);
        paint();
    }
}

