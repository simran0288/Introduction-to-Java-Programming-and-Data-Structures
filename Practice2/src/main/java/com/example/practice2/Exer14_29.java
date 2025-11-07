package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;

public class Exer14_29 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(new BeanMachine(), 500, 500));
        stage.setTitle("Exer14_29");
        stage.show();
    }
}
class BeanMachine extends Pane{
    private void paint(){
        double padding = getWidth()/10;
        double verticalPadding = 10;
        double lengthLine = getHeight()/5;
        double radius = lengthLine/8;
        double verticalBallSpacing = (getHeight() - 2 * verticalPadding - lengthLine - lengthLine/2) / 7;

        getChildren().clear();

        Polyline poly = new Polyline(padding * 5 - padding/2 , verticalPadding, padding * 5 - padding/2,
                lengthLine/2 + verticalPadding, padding, getHeight()-lengthLine-verticalPadding, padding, getHeight() - verticalPadding,
                padding * 9, getHeight() - verticalPadding, padding * 9, getHeight()-lengthLine-verticalPadding,
                padding * 5 + padding/2, lengthLine/2 + verticalPadding,  padding * 5 + padding/2, verticalPadding);
        for (int i = 2; i < 9; i++){
            Line l = new Line(i * padding, getHeight()-lengthLine-verticalPadding, i * padding, getHeight()-verticalPadding);
            getChildren().addAll(l);
        }
        for (int i = 1; i < 8; i++){
            for (int j = 1; j <= i; j ++){
                Circle c = new Circle(( (10 - i + 1) /2.0) * padding + (j-1)*padding, ((i - 1) * verticalBallSpacing)+lengthLine/2+5 * verticalPadding , radius);
                c.setFill(Color.GREEN);
                getChildren().addAll(c);
            }
        }

        getChildren().addAll(poly);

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
