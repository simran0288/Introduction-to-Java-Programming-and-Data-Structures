package com.example.practice2;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.shape.Line;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.scene.layout.BorderPane;

import java.sql.Time;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Clock extends Application{
    public void start(Stage stage){
        Scene scene = new Scene(new getClock(), 400, 400);
        stage.setTitle("Clock");
        stage.setScene(scene);
        stage.show();
    }
}
class getClock extends Pane {
    double radius;
    double centreX;
    double centreY;
    int hour;
    int minute;
    int second;

    public void paint(){
        centreX = (getWidth())/2 ;
        centreY = (getHeight()) /2;
        radius = (getHeight() - 50 )/ 2 ;
        getChildren().clear();
        Circle circle = new Circle(centreX , centreY , radius);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.WHITE);
        GregorianCalendar cal = new GregorianCalendar();
        hour = cal.get(GregorianCalendar.HOUR_OF_DAY) % 12;
        minute = cal.get(GregorianCalendar.MINUTE) % 60;
        second = cal.get(GregorianCalendar.SECOND) % 60;
        System.out.println("hour = "+hour);
        System.out.println(minute);
        System.out.println(second);
        getChildren().add(circle);
        getChildren().add(new Text(centreX, centreY-radius + 10, "12"));
        getChildren().add(new Text(centreX + radius - 10, centreY, "3"));
        getChildren().add(new Text(centreX, centreY+radius, "6"));
        getChildren().add(new Text(centreX-radius, centreY, "9"));
        double minuteAngle = minute * 6;
        double secondAngle = second * 6;
        double hourAngle = (hour * 30) + (minute / 2.0);
        Arc hourArc = new Arc(centreX, centreY, radius-2, radius -2, 90, hourAngle);
        hourArc.setType(ArcType.ROUND);
        hourArc.setStroke(Color.RED);

        hourArc.setFill(null);
        Arc minArc = new Arc(centreX, centreY, radius-2, radius -2, 90, minuteAngle);
        minArc.setStroke(Color.BLACK);
        minArc.setType(ArcType.ROUND);
        minArc.setFill(null);
        Arc secArc = new Arc(centreX, centreY, radius-2, radius -2, 90, secondAngle);
        secArc.setStroke(Color.YELLOW);
        secArc.setType(ArcType.ROUND);
        secArc.setFill(null);
        getChildren().add(hourArc);
        //getChildren().add(minArc);
        //getChildren().add(secArc);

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
