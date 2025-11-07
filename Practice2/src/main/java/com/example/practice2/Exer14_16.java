package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Exer14_16 extends Application {
    @Override
    public void start(Stage stage){
        stage.setScene(new Scene(new MyGrid(), 400, 400));
        stage.setTitle("Exer14_16");
        stage.show();
    }
}
class MyGrid extends Pane{
    private void paint(){
        double width = getWidth();
        double height = getHeight();
        double widthGrid = getWidth()/3;
        double heightGrid = getHeight()/3;
        Line l1 = new Line(widthGrid, 0, widthGrid, height);
        Line l2 = new Line(widthGrid * 2, 0, widthGrid * 2, height);
        Line l3 = new Line(0 , heightGrid, width, heightGrid);
        Line l4 = new Line(0, 2 * heightGrid, width, 2 * heightGrid);
        l1.setStroke(Color.RED);
        l2.setStroke(Color.RED);
        l3.setStroke(Color.BLUE);
        l4.setStroke(Color.BLUE);

        getChildren().clear();
        getChildren().addAll(l1,l2, l3, l4);
    }
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
}
