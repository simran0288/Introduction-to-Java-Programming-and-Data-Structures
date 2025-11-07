package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.GregorianCalendar;

public class Exer14_28 extends Application {
    @Override
    public void start(Stage stage)  {
        MyClockPane pane = new MyClockPane();
        pane.setSecondHandVisible(false);
        pane.setHour(10);
        pane.setMin(13);
        pane.setSec(0);
        stage.setScene(new Scene(pane, 500, 500));
        stage.setTitle("Exer14_28");
        stage.show();
    }
}
class MyClockPane extends Pane {
    private boolean hourHandVisible = true;
    private boolean minuteHandVisible = true;
    private boolean secondHandVisible = true;
    GregorianCalendar cal = new GregorianCalendar();
    private int hour1 = cal.get(GregorianCalendar.HOUR_OF_DAY);
    private int min1 = cal.get(GregorianCalendar.MINUTE);
    private int sec1 = cal.get(GregorianCalendar.SECOND);

    public void paint(){
        double centreXc1 = getWidth() / 2;
        double centreYc1 = getHeight() / 2;
        double radius = 100;
        double padding = 25;
        double secondPadding = 5;
        Circle c1 = new Circle(centreXc1, centreYc1, radius);
        c1.setFill(null);
        c1.setStroke(Color.BLACK);
        Text text = new Text(getWidth()/2 - 2 * padding, getHeight()-secondPadding, hour1+":"+min1+":"+sec1);
        text.setFont(Font.font("Times New Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 24));


        Text text1 = new Text(centreXc1 - secondPadding, centreYc1 - radius + padding, "12");
        Text text3 = new Text(centreXc1 + radius - padding, centreYc1 + secondPadding, "3");
        Text text5 = new Text(centreXc1 - secondPadding, centreYc1 + radius - padding/ 2, "6");
        Text text7 = new Text(centreXc1 - radius + padding/ 2, centreYc1 + secondPadding, "9");
        double hourLength = radius - 40;
        double minuteLength = radius - 25;
        double secondLength = radius - 30;
        double hourAngle = Math.PI/6;
        double minAndSecAngle = Math.PI/30;
        double Xh1 = (hour1 % 12 - 3) * hourAngle;
        double XM1 = (min1 - 15) * minAndSecAngle;
        double XS1 = (sec1 - 15) * minAndSecAngle;

        Line hourC1 = new Line(centreXc1 , centreYc1, centreXc1 + hourLength * Math.cos(Xh1 + (Math.PI/6 * min1)/60),
                centreYc1 + hourLength * Math.sin(Xh1 + (Math.PI/6 * min1)/60));
        hourC1.setStrokeWidth(3);
        hourC1.setStroke(Color.RED);

        Line minC1 = new Line(centreXc1, centreYc1, centreXc1 + minuteLength * Math.cos(XM1),
                centreYc1 +  minuteLength * Math.sin(XM1));
        minC1.setStroke(Color.GREEN);
        hourC1.setStrokeWidth(2);

        Line secC1 = new Line(centreXc1, centreYc1, centreXc1 +(secondLength * Math.cos(XS1)),
                centreYc1 + (secondLength * Math.sin(XS1)));
        secC1.setStroke(Color.BLUE);

        getChildren().clear();

        for (int i = 0; i < 60; i++){
            double lineLength = radius - 4;
            if (i % 5 == 0){
                lineLength -= 6;
            }
            Line l = new Line(centreXc1 +(lineLength * Math.cos(i * minAndSecAngle)), centreYc1 + (lineLength * Math.sin(i * minAndSecAngle)),
                    centreXc1 +(radius * Math.cos(i * minAndSecAngle)), centreYc1 + (radius * Math.sin(i * minAndSecAngle)));
            getChildren().add(l);
        }
        getChildren().addAll(c1,  text1,  text3,  text5,  text7, text);
        if (hourHandVisible){
            getChildren().add(hourC1);
        }
        if (minuteHandVisible){
            getChildren().add(minC1);
        }
        if (secondHandVisible){
            getChildren().add(secC1);
        }
    }
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }
    public void setHeight(double height){
        super.setHeight(height);
        paint();
    }

    public boolean isHourHandVisible() {
        return hourHandVisible;
    }

    public void setHourHandVisible(boolean hourHandVisible) {
        this.hourHandVisible = hourHandVisible;
    }

    public boolean isSecondHandVisible() {
        return secondHandVisible;
    }

    public void setSecondHandVisible(boolean secondHandVisible) {
        this.secondHandVisible = secondHandVisible;
    }

    public boolean isMinuteHandVisible() {
        return minuteHandVisible;
    }

    public void setMinuteHandVisible(boolean minuteHandVisible) {
        this.minuteHandVisible = minuteHandVisible;
    }

    public void setHour(int hour){
        hour1 = hour;
    }
    public void setMin(int min){
        min1 = min;
    }
    public void setSec(int sec){
        sec1 = sec;
    }
}
