package com.example.practice2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Exer14_23 extends Application {
    @Override
    public void start(Stage stage) {
        String[] args = getParameters().getRaw().toArray(new String[0]);

        if (args.length < 8) {
            System.out.println("Invalid arguments");
            System.exit(0);
        }

        double centreX1 = Double.parseDouble(args[0]);
        double centreY1 = Double.parseDouble(args[1]);
        double width1 = Double.parseDouble(args[2]);
        double height1 = Double.parseDouble(args[3]);
        double centreX2 = Double.parseDouble(args[4]);
        double centreY2 = Double.parseDouble(args[5]);
        double width2 = Double.parseDouble(args[6]);
        double height2 = Double.parseDouble(args[7]);

        // Create rectangles based on parsed arguments
        MyRectangle2D rec1 = new MyRectangle2D(centreX1, centreY1, width1, height1);
        MyRectangle2D rec2 = new MyRectangle2D(centreX2, centreY2, width2, height2);

        Rectangle r1 = new Rectangle(centreX1 - width1 / 2, centreY1 - height1 / 2, width1, height1);
        r1.setStroke(Color.BLACK);
        r1.setFill(Color.WHITE);
        Rectangle r2 = new Rectangle(centreX2 - width2 / 2, centreY2 - height2 / 2, width2, height2);
        r2.setStroke(Color.BLACK);
        r2.setFill(Color.WHITE);

        // Add rectangles to the pane
        Pane pane = new Pane();
        Text text = new Text();
        pane.getChildren().addAll(r1, r2, text);

        if (rec1.contains(rec2) || rec2.contains(rec1)) {
            text.setText( "One rectangle is contained in another");
        } else if (rec1.overlaps(rec2)) {
            text.setText( "The rectangles overlap");
        } else {
            text.setText( "The rectangles do not overlap");
        }
        text.setX(100);
        text.setY(400);
        Scene scene = new Scene(pane, 500, 500);
        stage.setScene(scene);
        stage.setTitle("Exer14_23");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
class MyRectangle2D{
    private double x;
    private double y;
    private double width;
    private double height;

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    MyRectangle2D(double x1, double y1, double w1, double h1){
        x = x1;
        y = y1;
        width = w1;
        height = h1;
    }
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    boolean contains(MyRectangle2D rect){
        double rightMostX = this.x + width/2.0;
        double leftMostX = this.x - width/2.0;
        double topMostY = this.y + height/2.0;
        double bottomMostY = this.y - height/2.0;
        double innerX = rect.getX();
        double innerY = rect.getY();
        double innerWidth = rect.getWidth()/2.0;
        double innerHeight = rect.getHeight()/2.0;
        double innerRightMostX = innerX + innerWidth;
        double innerLeftMostX = innerX - innerWidth;
        double innerTopMostY = innerY + innerHeight;
        double innerBottomMostY = innerY - innerHeight;
        return (innerRightMostX < rightMostX && innerLeftMostX > leftMostX && innerTopMostY < topMostY && innerBottomMostY > bottomMostY);
    }

    boolean overlaps(MyRectangle2D rect) {
        double rightMostX = this.x + width / 2.0;
        double leftMostX = this.x - width / 2.0;
        double topMostY = this.y + height / 2.0;
        double bottomMostY = this.y - height / 2.0;

        double innerX = rect.getX();
        double innerY = rect.getY();
        double innerWidth = rect.getWidth() / 2.0;
        double innerHeight = rect.getHeight() / 2.0;

        double innerRightMostX = innerX + innerWidth;
        double innerLeftMostX = innerX - innerWidth;
        double innerTopMostY = innerY + innerHeight;
        double innerBottomMostY = innerY - innerHeight;

        // Check if the rectangles overlap (they must intersect in both the X and Y axis)
        return !(innerRightMostX <= leftMostX || innerLeftMostX >= rightMostX ||
                innerTopMostY <= bottomMostY || innerBottomMostY >= topMostY);
    }

}
