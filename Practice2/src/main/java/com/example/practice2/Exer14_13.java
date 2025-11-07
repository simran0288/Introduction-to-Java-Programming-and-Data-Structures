package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_13 extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new getChart(), 200, 200);
        stage.setTitle("Exer14_13");
        stage.setScene(scene);
        stage.show();
    }
}
class getChart extends Pane {
    private void paint() {
        double centreX = getWidth() / 2;
        double centreY = getHeight() / 2;
        double radius = (getWidth() - 50) / 2;

        Arc arc1 = new Arc(centreX, centreY, radius, radius, 0, 20 * 3.6 );
        arc1.setFill(Color.RED);
        arc1.setType(ArcType.ROUND);
        Text text1 = new Text("Project -- 20%");
        text1.setX(centreX + 10);
        text1.setY(centreY - 10);


        Arc arc2 = new Arc(centreX, centreY, radius, radius, 20 * 3.6, 10 * 3.6);
        arc2.setFill(Color.BLUE);
        arc2.setType(ArcType.ROUND);
        Text text2 = new Text("Quiz -- 10%");
        text2.setX(centreX - 10);
        text2.setY(centreY - radius);



        Arc arc3 = new Arc(centreX, centreY, radius, radius, 30 * 3.6, 30 * 3.6 );
        arc3.setFill(Color.GREEN);
        arc3.setType(ArcType.ROUND);
        Text text3 = new Text("Midterm -- 30%");
        text3.setX(centreX - radius - 20);
        text3.setY(centreY);


        Arc arc4 = new Arc(centreX, centreY, radius, radius, 60 * 3.6, 40 * 3.6 );
        arc4.setFill(Color.YELLOW);
        arc4.setType(ArcType.ROUND);
        Text text4 = new Text("Final -- 40%");
        text4.setX(centreX - 10);
        text4.setY(centreY + 50);


        getChildren().clear();
        getChildren().addAll( arc1, arc2, arc3, arc4, text1, text2, text3, text4);
    }

    public void setWidth(double width) {
        super.setWidth(width);
        paint();
    }

    public void setHeight(double height) {
        super.setHeight(height);
        paint();
    }
}
