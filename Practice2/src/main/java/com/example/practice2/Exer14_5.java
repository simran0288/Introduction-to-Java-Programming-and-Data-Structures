package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.text.Text;

public class Exer14_5 extends Application {
    @Override
    public void start(Stage stage){
        Scene scene = new Scene(new MyCircle(), 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_5");
        stage.show();
    }
}
class MyCircle extends Pane{
    private void paint() {
        double radius = (getWidth() - 200) / 2.0;
       // System.out.println(getHeight() / 2);
        char[] array = {'W','E','L','C','O','M','E',' ','T','O',' ','J','A','V','A'};
        Circle circle = new Circle((getWidth() - 2) / 2.0, (getHeight() -2) / 2.0, (getWidth() - 200) / 2.0);
        circle.setStroke(Color.BLACK);
        circle.setFill(null);
        double startX = (getWidth() - 2) / 2.0;
        double startY = (getHeight() - 2) / 2.0;
        getChildren().clear();
      //getChildren().add(circle);
        for (int i = 0; i < 15; i++) {
            double x = radius * Math.cos((2*Math.PI / 16) * i);
            //System.out.println("i = "+i+" x = "+x );
            double y = radius * Math.sin((2*Math.PI / 16)  * i);
            String chr = Character.toString(array[i]);
            Text text = new Text((startX + x), (startY + y) , chr);
            text.setRotate(90 + i * 22.5);
            text.setFont(Font.font("Times Roman", FontWeight.BOLD, FontPosture.REGULAR, 48));
            getChildren().add(text);
        }
    }
    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        paint();
    }
    @Override
    public void setHeight(double height) {
        super.setHeight(height);
        paint();
    }
}
