package com.example.practice2;

import javafx.animation.PathTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Exer15_27 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();

        Text text = new Text("Programming is fun");
        text.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 28));
        pane.getChildren().add(text);

        PathTransition pt = new PathTransition(Duration.millis(3000),
                new Line(-130, 200, 530, 200), text);
        pt.setCycleCount(PathTransition.INDEFINITE);
        pt.play();

        pane.setOnMousePressed(e -> pt.pause());
        pane.setOnMouseReleased(e -> pt.play());

        stage.setScene(new Scene(pane, 400, 400));
        stage.setTitle("Exer15_27");
        stage.show();
    }
}
