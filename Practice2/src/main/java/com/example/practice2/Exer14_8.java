package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Exer14_8 extends Application {
    @Override
    public void start(Stage stage) {
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(10,10,10,10));
        pane.setHgap(5);
        pane.setVgap(5);
        pane.setPadding(new Insets(20));
        pane.setAlignment(Pos.CENTER);
        ArrayList<Integer> array = getCards();
        int index = 0;
        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 9; j++){
                ImageView image = new ImageView(array.get(index)+".png");
                pane.add(image, j, i);
                index++;
            }
        }
        Scene scene = new Scene(pane, 700, 700);
        stage.setTitle("Exer14_3");
        stage.setScene(scene);
        stage.show();
    }

    private ArrayList<Integer> getCards() {
        ArrayList<Integer> cards = new ArrayList<>();
        for (int i = 0; i < 54; i++) {
            cards.add(i + 1);
        }
        java.util.Collections.shuffle(cards);
        return cards;
    }
}
