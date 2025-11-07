package com.example.practice2;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_18 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(new XSquared(), 300, 300);
        stage.setScene(scene);
        stage.setTitle("Exer14_18");
        stage.show();
    }
}
class XSquared extends Pane{
    private void paint(){
        Polyline polyline = new Polyline();
        ObservableList<Double> list = polyline.getPoints();
        double scaleFactor = 0.0125;
        for (int x = -100; x <= 100; x++) {
            list.add(getWidth()/2 + x);
            list.add(getHeight() - (scaleFactor * x * x) - getHeight()/4);
        }
        Line l1 = new Line(10, getHeight() - getHeight()/4, getWidth() - 10, getHeight() - getHeight()/4);
        Line l2 = new Line(getWidth()/2, 0, getWidth()/2, getHeight());
        Polyline poly1 = new Polyline(getWidth() - 20, getHeight() - getHeight()/4 - 10,
                getWidth() - 10, getHeight() - getHeight()/4, getWidth() - 20, getHeight() - getHeight()/4 + 10);
        Polyline poly2 = new Polyline(getWidth()/2 - 10, 10 ,getWidth()/2, 0,getWidth()/2 + 10, 10);
        Text text1 = new Text(getWidth()/2 + 10, 10, "Y");
        Text text2 = new Text(getWidth() - 10, getHeight() - getHeight()/4 , "X");
        getChildren().clear();
        getChildren().addAll(polyline, l1, l2, poly1, poly2, text1, text2);

    }
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
}
