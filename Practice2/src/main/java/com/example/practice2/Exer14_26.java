package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_26 extends Application {
    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();
        double hour1 = 4;
        double hour2 = 22;
        double min1 = 20;
        double min2 = 46;
        double sec1 = 45;
        double sec2 = 15;

        double centreXc1 = 110;
        double centreYc1 = 200;
        double centreXc2 = 350;
        double radius = 100;
        double padding = 10;
        Circle c1 = new Circle(centreXc1, centreYc1, radius);
        c1.setFill(null);
        c1.setStroke(Color.BLACK);
        Circle c2 = new Circle(centreXc2, centreYc1, radius);
        c2.setStroke(Color.BLACK);
        c2.setFill(null);
        Text text1 = new Text(centreXc1, centreYc1 - radius +padding, "12");
        Text text2 = new Text(centreXc2, centreYc1 - radius +padding, "12");
        Text text3 = new Text(centreXc1 + radius - padding, centreYc1, "3");
        Text text4 = new Text(centreXc2 + radius - padding, centreYc1 , "3");
        Text text5 = new Text(centreXc1, centreYc1 + radius - padding, "6");
        Text text6 = new Text(centreXc2, centreYc1 + radius - padding, "6");
        Text text7 = new Text(centreXc1 - radius + padding, centreYc1, "9");
        Text text8 = new Text(centreXc2 - radius + padding, centreYc1, "9");
        double hourLength = radius - 10;
        double minuteLength = radius - 25;
        double secondLength = radius - 30;
        double hourAngle = Math.PI/6;
        double minAndSecAngle = Math.PI/30;
        double Xh1 = (hour1 % 12 - 3) * hourAngle;
        double XM1 = (min1 - 15) * minAndSecAngle;
        double XS1 = (sec1 - 15) * minAndSecAngle;
        Line hourC1 = new Line(centreXc1, centreYc1, centreXc1 + hourLength * Math.cos(Xh1 + (Math.PI/6 * min1)/60),
                centreYc1 + hourLength * Math.sin(Xh1 + (Math.PI/6 * min1)/60));
        Line minC1 = new Line(centreXc1, centreYc1, centreXc1 + minuteLength * Math.cos(XM1),
                centreYc1 +  minuteLength * Math.sin(XM1));
        Line secC1 = new Line(centreXc1, centreYc1, centreXc1 +(secondLength * Math.cos(XS1)),
                centreYc1 + (secondLength * Math.sin(XS1)));
        double Xh2 = (hour2 % 12 - 3) * hourAngle;
        double XM2 = (min2- 15) * minAndSecAngle;
        double XS2 = (sec2 - 15) * minAndSecAngle;
        Line hourC2 = new Line(centreXc2, centreYc1,centreXc2 + hourLength * Math.cos(Xh2 + (Math.PI/6 * min2)/60),
                centreYc1 + hourLength * Math.sin(Xh2 + (Math.PI/6 * min2)/60));
        Line minC2 = new Line(centreXc2, centreYc1, centreXc2 + minuteLength * Math.cos(XM2),
                centreYc1 + minuteLength * Math.sin(XM2));
        Line secC2 = new Line(centreXc2, centreYc1, centreXc2 + secondLength * Math.cos(XS2),
                centreYc1 + secondLength * Math.sin(XS2));
//, hourC2, minC1, minC2, secC2, secC1
        pane.getChildren().addAll(c1, c2, text1, text2, text3, text4, text5, text6, text7, text8, hourC1, minC1, secC1
        ,hourC2, minC2, secC2);
        stage.setScene(new Scene(pane, 500, 500));
        stage.setTitle("Exer14_26");
        stage.show();
    }
}
