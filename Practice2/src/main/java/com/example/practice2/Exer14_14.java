package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_14 extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new getRectanguloid(), 200, 200);
        stage.setTitle("Exer14_14");
        stage.setScene(scene);
        stage.show();
    }
}
class getRectanguloid extends Pane {
    private void paint() {
        double height = (getHeight() - 10) / 2  ;
        double width = (getWidth() - 50) / 2;
        double length = getWidth()/2;
        double startBuffer = 5;
        Rectangle rec1 = new Rectangle(width, startBuffer , length, height);
        rec1.setFill(null);
        rec1.setStroke(Color.BLACK);

        Rectangle rec2 = new Rectangle(startBuffer, startBuffer + width , length, height);
        rec2.setFill(null);
        rec2.setStroke(Color.BLACK);

        Line l1 = new Line(startBuffer, startBuffer+ width, width, startBuffer);
        Line l2 = new Line(startBuffer, startBuffer+ width + height, width, startBuffer + height);
        Line l3 = new Line(width + length, startBuffer, startBuffer + length, startBuffer+width);
        Line l4 = new Line(width + length, startBuffer + height,startBuffer + length, startBuffer +width+ height);

        getChildren().clear();
        getChildren().addAll(rec1, rec2, l1, l2, l3, l4);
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

