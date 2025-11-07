package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_23 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(new ResizableStopSize(), 400, 400));
        stage.setTitle("Exer15_23");
        stage.show();
    }
}
class ResizableStopSize extends StackPane {
    private void paint(){
        double width = getWidth() / 3.0, startY = 40;
        double startX = 40;
        double x = width * Math.cos(Math.PI/4);
        double y = width * Math.sin(Math.PI/4);
        getChildren().clear();
        Polygon polygon = new Polygon(startX, startY , startX + width, startY, startX + width + x, startY + y,
                startX + width + x, startY + width + y, startX + width, startY + width + 2 * y, startX, startY + width + 2 * y,
                startX - x , startY + width + y,
                startX - x, startY +  y);

        polygon.setFill(Color.RED);
        Text text = new Text("STOP");
        text.setFont(Font.font("Times New Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, getWidth()/4.0));
        text.setFill(Color.WHITE);
        getChildren().addAll(polygon, text);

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
