package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_10 extends Application {
    @Override
    public void start(Stage stage){
        StackPane pane = new StackPane();

        Text l1 = new Text("Enter any text");
        Scene scene = new Scene(pane, 200, 200);

        StringBuilder text = new StringBuilder();
        scene.setOnKeyPressed(e->{
            if (e.getCode() == KeyCode.ENTER){
                l1.setText(String.valueOf(text));
                text.setLength(0);
            }
            else
                text.append(e.getText());
        });

        pane.getChildren().add(l1);

        stage.setTitle("Exer15_10");
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();
    }
}
