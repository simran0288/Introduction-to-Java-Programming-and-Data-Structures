package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_8 extends Application {
    @Override
    public void start(Stage stage) {
        Text text = new Text("Click");

        StackPane pane = new StackPane();

        pane.getChildren().add(text);

        pane.setOnMousePressed(e -> text.setText("("+e.getX()+", "+e.getY()+")"));
        pane.setOnMouseReleased(e -> text.setText(" "));
       // pane.setOnMouseClicked(e -> text.setText("("+e.getX()+", "+e.getY()+")"));




        Scene scene = new Scene(pane, 200, 200);
        stage.setTitle("Exer15_8");
        stage.setScene(scene);
        stage.show();
    }
}
