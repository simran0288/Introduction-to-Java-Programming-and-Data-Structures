package com.example.practice2;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_19 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(new SinCos(), 500, 400);
        stage.setScene(scene);
        stage.setTitle("Exer14_19");
        stage.show();
    }
}
class SinCos extends Pane{
    private void paint(){
        Polyline polyline = new Polyline();
        polyline.setStroke(Color.RED);
        ObservableList<Double> list = polyline.getPoints();
        double scaleFactor = 50;
        for (int x = -170; x <= 170; x++) {
            list.add(x + getWidth()/2);
            list.add((getHeight()/2 - (scaleFactor * Math.sin((x / 100.0) * 2 * Math.PI))));
        }

        Polyline polyline2 = new Polyline();
        polyline2.setStroke(Color.BLUE);
        ObservableList<Double> list2 = polyline2.getPoints();
        for (int x = -170; x <= 170; x++) {
            list2.add(x + getWidth()/2);
            list2.add((getHeight()/2 - (scaleFactor * Math.cos((x / 100.0) * 2 * Math.PI))));
        }
        Text text3 = new Text(getWidth()/2 , getHeight() / 2 + 13, "0");
        Text text4 = new Text(getWidth()/2 - scaleFactor , getHeight() / 2 + 13, "-\u03c0");
        Text text5 = new Text(getWidth()/2 - 2 * scaleFactor, getHeight() / 2 + 13, "-2π");
        Text text6 = new Text(scaleFactor + getWidth()/2, getHeight() / 2 + 13, "π");
        Text text7 = new Text(getWidth()/2 + 2 * scaleFactor, getHeight() / 2 + 13, "2π");

        Line l1 = new Line(10, getHeight()/2, getWidth() - 10, getHeight()/2);
        Line l2 = new Line(getWidth()/2, 0, getWidth()/2, getHeight());
        Polyline poly1 = new Polyline(getWidth() - 20, getHeight()/2 - 10,
                getWidth() - 10, getHeight()/2, getWidth() - 20, getHeight()/2  + 10);
        Polyline poly2 = new Polyline(getWidth()/2 - 10, 10 ,getWidth()/2, 0,getWidth()/2 + 10, 10);
        Text text1 = new Text(getWidth()/2 + 15, 10, "Y");
        Text text2 = new Text(getWidth() - 10, getHeight() /2 - 15, "X");
        getChildren().clear();
        getChildren().addAll(polyline, l1, l2, polyline2, poly2, poly1, text2, text1, text4, text3, text5, text6, text7);

    }
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
}
