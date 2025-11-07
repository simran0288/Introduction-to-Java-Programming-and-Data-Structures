package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Border;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_12 extends Application {
    @Override
    public void start(Stage stage) {
        Pane pane = new getBar();
        pane.setPadding(new Insets(10, 10, 10, 10));
        Scene scene = new Scene(pane, 400, 200);
        stage.setTitle("Exer14_12");
        stage.setScene(scene);
        stage.show();
    }

}
class getBar extends Pane{
    private void paint(){
        double width = getWidth();
        double height = getHeight();
        double widthEach = (width - 10) / 4;
        double bottomSpace = 10;
        Text text1 = new Text("Project -- 20%");
        Rectangle r1 = new Rectangle(5 ,height - 40 - bottomSpace, widthEach - 5 , 40);
        text1.setX(5);
        text1.setY(height - 50 - bottomSpace);
        r1.setFill(Color.RED);
        Text text2 = new Text("Quiz -- 10%");
        Rectangle r2 = new Rectangle( 5 + widthEach,height - 20 - bottomSpace, widthEach - 5, 20);
        r2.setFill(Color.BLUE);
        text2.setX(5 + widthEach);
        text2.setY(height - 30 - bottomSpace);
        Text text3 = new Text("Midterm -- 30%");
        Rectangle r3 = new Rectangle(5 + 2 * widthEach,height - 60 - bottomSpace, widthEach - 5, 60);
        r3.setFill(Color.GREEN);
        text3.setX(5 + 2 * widthEach);
        text3.setY(height - 70 - bottomSpace);
        Text text4 = new Text("Final -- 40%");
        Rectangle r4 = new Rectangle(5 + 3 * widthEach,height - 80 - bottomSpace, widthEach - 5, 80);
        r4.setFill(Color.YELLOW);
        text4.setX(5 + 3 * widthEach);
        text4.setY(height - 90 - bottomSpace);
        getChildren().clear();
        getChildren().addAll(r1, r2, r3, r4, text1, text2, text3, text4);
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