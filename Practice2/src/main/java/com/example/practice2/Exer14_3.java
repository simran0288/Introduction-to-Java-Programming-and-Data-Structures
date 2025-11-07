package com.example.practice2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Exer14_3 extends Application {
    @Override
    public void start(Stage stage) {
        HBox pane = new HBox();
        pane.setPadding(new Insets(20));
        pane.setAlignment(Pos.CENTER);
        pane.setSpacing(40);
        ArrayList<Integer> array = getCards();
        int num1 = array.get(0);
        int num2 = array.get(1);
        int num3 = array.get(2);
        ImageView image1 = new ImageView(num1+".png");
        ImageView image2 = new ImageView(num2+".png");
        ImageView image3 = new ImageView(num3+".png");

        pane.getChildren().addAll(image1, image2, image3);
        Scene scene = new Scene(pane, 400, 400);
        stage.setTitle("Exer14_3");
        stage.setScene(scene);
        stage.show();
    }
    private ArrayList<Integer> getCards() {
        ArrayList<Integer> cards = new ArrayList<>();
        for (int i = 0; i < 52; i++) {
            cards.add(i + 1);
        }
        java.util.Collections.shuffle(cards);
        return cards;
    }
}
