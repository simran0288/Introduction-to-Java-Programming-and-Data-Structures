package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_6 extends Application {
    @Override
    public void start(Stage stage) {
        Text text1 = new Text("Java is fun");

        StackPane pane = new StackPane(text1);
        Scene scene = new Scene(pane, 400, 200);


        scene.setOnMouseClicked(e -> {
            if (text1.getText().equals("Java is fun")) {
                text1.setText("Java is powerful");
            } else {
                text1.setText("Java is fun");
            }
        });
        stage.setTitle("Exer15_6");
        stage.setScene(scene);
        stage.show();

    }
}
