package com.example.practice2;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.util.ArrayList;

import javafx.scene.control.Button;

public class Exer15_1 extends Application{
    ArrayList<Integer> array = getCards();
    int num1 = array.get(0);
    int num2 = array.get(1);
    int num3 = array.get(2);
    int num4 = array.get(3);
    ImageView image1 = new ImageView(num1+".png");
    ImageView image2 = new ImageView(num2+".png");
    ImageView image3 = new ImageView(num3+".png");
    ImageView image4 = new ImageView(num4+".png");
        @Override
        public void start(Stage stage) {
            HBox pane = new HBox();
            pane.setPadding(new Insets(20));
            pane.setAlignment(Pos.CENTER);
            pane.setSpacing(20);

            Button refresh = new Button("Refresh");
            StackPane pane1 = new StackPane(refresh);
            refresh.setOnAction(e->{
                java.util.Collections.shuffle(array);
                image1.setImage(new Image(array.get(0)+".png"));
                image2.setImage(new Image(array.get(1)+".png"));
                image3.setImage( new Image(array.get(2)+".png"));
                image4.setImage(new Image(array.get(3)+".png"));
            }
            );

            pane.getChildren().addAll(image1, image2, image3, image4);

            BorderPane borderPane = new BorderPane();
            borderPane.setCenter(pane);
            borderPane.setBottom(pane1);
            Scene scene = new Scene(borderPane, 400, 400);
            stage.setTitle("Exer15_1");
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
