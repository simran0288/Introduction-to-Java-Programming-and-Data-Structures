package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer15_5 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Button calculate = new Button("Calculate");
        GridPane pane = new GridPane();
        pane.setVgap(10);
        pane.setPadding(new Insets(10));
        pane.add(new Text("Investment Amount:"), 0, 0);
        TextField tf1 = new TextField();
        pane.add(tf1, 1, 0);
        pane.add(new Text("Number of Years:"), 0, 1);
        TextField tf2 = new TextField();
        pane.add(tf2, 1, 1);
        pane.add(new Text("Annual Interest Rate:"), 0, 2);
        TextField tf3 = new TextField();
        pane.add(tf3, 1, 2);
        pane.add(new Text("Future Value:"), 0, 3);
        TextField tf4 = new TextField();
        pane.add(tf4, 1, 3);
        pane.add(calculate, 1, 4);
        GridPane.setHalignment(calculate, HPos.RIGHT);
        calculate.setOnAction(e ->
                tf4.setText(String.format("$%.2f", (Double.parseDouble(tf1.getText()) *
                        Math.pow((1 + (Double.parseDouble(tf3.getText())/1200.0)), 12 * Integer.parseInt(tf2.getText()))))));

        Scene scene = new Scene(pane, 400, 200);
        stage.setTitle("Exer15_5");
        stage.setScene(scene);
        stage.show();
    }
}
