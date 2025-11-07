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

public class Exer14_27 extends Application {
    @Override
    public void start(Stage stage) {

        stage.setScene(new Scene(new MyClock(), 500, 500));
        stage.setTitle("Exer14_27");
        stage.show();
    }
}
class MyClock extends Pane{
    private void paint(){
        GregorianCalendar cal = new GregorianCalendar();
        int hour1 = cal.get(GregorianCalendar.HOUR_OF_DAY);
        System.out.println(hour1);
        int min1 = cal.get(GregorianCalendar.MINUTE);
        int sec1 = cal.get(GregorianCalendar.SECOND);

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

        getChildren().addAll(c1,  text1,  text3,  text5,  text7,  hourC1, minC1, secC1, text);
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