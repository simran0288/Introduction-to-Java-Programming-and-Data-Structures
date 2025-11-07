package Chapter_4;
import java.util.Scanner;

public class Exer4_6 {
    public static void main(String[] args) {
        double r = 40;
        double random1 = Math.random() * 2 * Math.PI;
        double random2 = Math.random() * 2 * Math.PI;
        double random3 = Math.random() * 2 * Math.PI;
        double angle = random1;
        double x = r * Math.cos(angle);
        double y = r * Math.sin(angle);
        double angle2 = random2;
        double angle3 = random3;
        double x2 = r * Math.cos(angle2);
        double y2 = r * Math.sin(angle2);
        double x3 = r * Math.cos(angle3);
        double y3 = r * Math.sin(angle3);
        double side1 = Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2)); // Distance between point 1 and point 2
        double side2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2)); // Distance between point 2 and point 3
        double side3 = Math.sqrt(Math.pow(x - x3, 2) + Math.pow(y - y3, 2)); // Distance between point 3 and point 1
// Law of Cosines to find angles
        double showAngle11 = Math.acos((Math.pow(side2, 2) + Math.pow(side3, 2) - Math.pow(side1, 2)) / (2 * side2 * side3));
        double showAngle22 = Math.acos((Math.pow(side1, 2) + Math.pow(side3, 2) - Math.pow(side2, 2)) / (2 * side1 * side3));
        double showAngle33 = Math.acos((Math.pow(side1, 2) + Math.pow(side2, 2) - Math.pow(side3, 2)) / (2 * side1 * side2));
        angle = Math.toDegrees(showAngle11);
        angle2 = Math.toDegrees(showAngle22);
        angle3 = Math.toDegrees(showAngle33);


        System.out.printf("Three points on circle are: (%.2f, %.2f), (%.2f, %.2f) and (%.2f, %.2f)%n", x, y, x2, y2, x3, y3);
        System.out.println("Three angles in a triangle formed by these three points are: " +
                String.format("%.2f, %.2f, %.2f", angle , angle2, angle3));
    }
}
