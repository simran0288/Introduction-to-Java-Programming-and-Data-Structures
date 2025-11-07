package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Exer14_9 extends Application {
    @Override
    public void start(Stage stage) {
        // Create the main GridPane (used for layout)
        GridPane grid = new GridPane();
        grid.setHgap(10); // Horizontal gap between panes
        grid.setVgap(10); // Vertical gap between panes

        // Create the four MyFan panes
        Pane pane1 = new MyFan();
        Pane pane2 = new MyFan();
        Pane pane3 = new MyFan();
        Pane pane4 = new MyFan();
        pane1.setPrefSize(300, 300);
        pane2.setPrefSize(300, 300);
        pane3.setPrefSize(300, 300);
        pane4.setPrefSize(300, 300);
        grid.add(pane1, 0, 0); // First fan at (0, 0)
        grid.add(pane2, 1, 0); // Second fan at (1, 0)
        grid.add(pane3, 0, 1); // Third fan at (0, 1)
        grid.add(pane4, 1, 1); // Fourth fan at (1, 1)

        // Create the scene and set it on the stage
        Scene scene = new Scene(grid, 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_9");
        stage.show();
    }
}
class MyFan extends Pane{
    private void paint() {
        double centreX = getWidth() / 2;
        double centreY = getHeight() / 2;
        double radius = (getWidth() - 70) / 2.0;
        Circle circle = new Circle(centreX, centreY, radius );
        circle.setStroke(Color.BLACK);
        circle.setFill(null);
        getChildren().clear();
        getChildren().add(circle);
        for (int i = 0; i < 4; i++) {
            Arc arc = new Arc(centreX, centreY, 80, 80, 30 + (i * 90), 35);
            arc.setFill(Color.RED);
            arc.setType(ArcType.ROUND);
            getChildren().add(arc);
        }
    }
    @Override
    public void setWidth(double width){
        super.setWidth(width);
        paint();
    }

    @Override
    public void setHeight(double height){
        super.setHeight(height);
        paint();
    }
}
