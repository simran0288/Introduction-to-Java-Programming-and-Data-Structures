package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import javax.swing.text.Position;

public class Exer15_4 extends Application {
    @Override
    public void start(Stage stage) {
        Button add = new Button("Add");
        Button subtract = new Button("Subtract");
        Button multiply = new Button("Multiply");
        Button divide = new Button("Divide");
        HBox hbox = new HBox(add, subtract, multiply, divide);
        hbox.setSpacing(5);
        hbox.setAlignment(Pos.CENTER);

        HBox hBox2 = new HBox();
        hBox2.setSpacing(10);
        Text text1 = new Text("Number 1:");
        TextField tf1 = new TextField();
        Text text2 = new Text("Number 2:");
        TextField tf2 = new TextField();
        Text text3 = new Text("Result:");
        TextField tf3 = new TextField();
        hBox2.getChildren().addAll(text1,tf1,text2,tf2,text3,tf3);

        add.setOnAction(e ->
            tf3.setText(String.valueOf((Double.parseDouble(tf1.getText()) + Double.parseDouble(tf2.getText())))));

        subtract.setOnAction(e ->
                tf3.setText(String.valueOf((Double.parseDouble(tf1.getText()) - Double.parseDouble(tf2.getText())))));
        multiply.setOnAction(e ->
                tf3.setText(String.valueOf((Double.parseDouble(tf1.getText()) * Double.parseDouble(tf2.getText())))));
        divide.setOnAction(e ->
                tf3.setText(String.valueOf((Double.parseDouble(tf1.getText()) / Double.parseDouble(tf2.getText())))));

        BorderPane pane = new BorderPane();

        pane.setCenter(hBox2);
        pane.setBottom(hbox);
        Scene scene = new Scene(pane, 400, 100);
        stage.setTitle("Exer15_4");
        stage.setScene(scene);
        stage.show();

    }
}
